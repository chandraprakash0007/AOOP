import java.time.Instant;
import java.util.*;

public class BankDemo {

    // ---------- Exceptions ----------
    static class AccountStateException extends RuntimeException {
        AccountStateException(String m) { super(m); }
    }
    static class InsufficientFundsException extends RuntimeException {
        InsufficientFundsException() { super("Overdraft limit exceeded"); }
    }

    // ---------- Enums ----------
    enum Currency { INR, USD, EUR }
    enum AccountStatus { ACTIVE, FROZEN, CLOSED }
    enum EntryType { CREDIT, DEBIT }
    enum TransferStatus { INITIATED, COMPLETED, FAILED }

    // ---------- Value objects ----------
    static final class AccountNumber {
        private final String value;
        AccountNumber(String value) {
            if (value == null || !value.matches("\\d{10,16}"))
                throw new IllegalArgumentException("Account number must be 10-16 digits");
            this.value = value;
        }
        String value() { return value; }
        @Override public boolean equals(Object o) { return o instanceof AccountNumber a && a.value.equals(value); }
        @Override public int hashCode() { return value.hashCode(); }
        @Override public String toString() { return value; }
    }

    static final class Money implements Comparable<Money> {
        private final long minor; // paise
        private final Currency currency;
        private Money(long minor, Currency c) { this.minor = minor; this.currency = Objects.requireNonNull(c); }
        static Money ofMinor(long minor, Currency c) { return new Money(minor, c); }
        static Money rupees(long r) { return new Money(Math.multiplyExact(r, 100L), Currency.INR); }
        static Money zero(Currency c) { return new Money(0, c); }
        Money plus(Money o)  { requireSame(o); return new Money(Math.addExact(minor, o.minor), currency); }
        Money minus(Money o) { requireSame(o); return new Money(Math.subtractExact(minor, o.minor), currency); }
        boolean isPositive() { return minor > 0; }
        boolean isZero()     { return minor == 0; }
        boolean isNegative() { return minor < 0; }
        private void requireSame(Money o) {
            if (currency != o.currency) throw new IllegalArgumentException("Currency mismatch");
        }
        @Override public int compareTo(Money o) { requireSame(o); return Long.compare(minor, o.minor); }
        @Override public boolean equals(Object o) { return o instanceof Money m && m.minor == minor && m.currency == currency; }
        @Override public int hashCode() { return Objects.hash(minor, currency); }
        @Override public String toString() {
            return (minor < 0 ? "-" : "") + currency + " " + Math.abs(minor) / 100 + "." + String.format("%02d", Math.abs(minor) % 100);
        }
    }

    static final class OverdraftLimit {
        private final Money limit;
        OverdraftLimit(Money limit) {
            if (limit.isNegative()) throw new IllegalArgumentException("Overdraft limit cannot be negative");
            this.limit = limit;
        }
        boolean permits(Money resultingBalance) { return !resultingBalance.plus(limit).isNegative(); }
        @Override public String toString() { return limit.toString(); }
    }

    // ---------- Ledger entry (immutable) ----------
    static final class LedgerEntry {
        private final UUID id = UUID.randomUUID();
        private final AccountNumber account;
        private final EntryType type;
        private final Money amount, balanceAfter;
        private final Instant timestamp = Instant.now();
        private final String reference;
        LedgerEntry(AccountNumber a, EntryType t, Money amt, Money after, String ref) {
            account = a; type = t; amount = amt; balanceAfter = after; reference = ref;
        }
        @Override public String toString() {
            return String.format("%-6s %-14s balanceAfter=%-16s ref=%s", type, amount, balanceAfter, reference);
        }
    }

    // ---------- Account entity ----------
    static final class Account {
        private final AccountNumber number;
        private final OverdraftLimit overdraftLimit;
        private final List<LedgerEntry> ledger = new ArrayList<>();
        private Money balance;
        private AccountStatus status = AccountStatus.ACTIVE;

        private Account(AccountNumber n, OverdraftLimit l, Currency c) {
            number = Objects.requireNonNull(n); overdraftLimit = Objects.requireNonNull(l); balance = Money.zero(c);
        }
        static Account open(AccountNumber n, OverdraftLimit l, Currency c) { return new Account(n, l, c); }

        LedgerEntry deposit(Money amount, String ref) {
            requirePositive(amount);
            if (status == AccountStatus.CLOSED) throw new AccountStateException("Account is closed");
            return post(EntryType.CREDIT, amount, balance.plus(amount), ref);
        }
        LedgerEntry withdraw(Money amount, String ref) {
            requirePositive(amount);
            if (status != AccountStatus.ACTIVE)
                throw new AccountStateException("Withdrawal not allowed, account is " + status);
            Money after = balance.minus(amount);
            if (!overdraftLimit.permits(after)) throw new InsufficientFundsException();
            return post(EntryType.DEBIT, amount, after, ref);
        }
        void freeze() {
            if (status != AccountStatus.ACTIVE) throw new AccountStateException("Only an active account can be frozen");
            status = AccountStatus.FROZEN;
        }
        void unfreeze() {
            if (status != AccountStatus.FROZEN) throw new AccountStateException("Account is not frozen");
            status = AccountStatus.ACTIVE;
        }
        void close() {
            if (status == AccountStatus.CLOSED) throw new AccountStateException("Already closed");
            if (!balance.isZero()) throw new AccountStateException("Balance must be zero to close");
            status = AccountStatus.CLOSED;
        }
        private void requirePositive(Money m) {
            if (m == null || !m.isPositive()) throw new IllegalArgumentException("Amount must be greater than zero");
        }
        private LedgerEntry post(EntryType t, Money amt, Money newBal, String ref) {
            LedgerEntry e = new LedgerEntry(number, t, amt, newBal, ref);
            ledger.add(e);
            balance = newBal;
            return e;
        }
        AccountNumber number() { return number; }
        Money balance() { return balance; }
        AccountStatus status() { return status; }
        List<LedgerEntry> ledger() { return List.copyOf(ledger); }
    }

    // ---------- Transfer (in-memory demo version) ----------
    // Real system: one DB transaction. Here: debit, credit, and compensate on failure.
    static final class TransferService {
        private final Map<String, TransferStatus> done = new HashMap<>();

        TransferStatus transfer(String id, Account from, Account to, Money amount) {
            if (from.number().equals(to.number()))
                throw new IllegalArgumentException("Source and destination must differ");
            if (done.containsKey(id)) return done.get(id); // idempotent retry
            from.withdraw(amount, id);
            try {
                to.deposit(amount, id);
            } catch (RuntimeException ex) {
                from.deposit(amount, "REVERSAL-" + id); // compensation, new ledger entry
                done.put(id, TransferStatus.FAILED);
                throw ex;
            }
            done.put(id, TransferStatus.COMPLETED);
            return TransferStatus.COMPLETED;
        }
    }

    // ---------- Demo ----------
    static void attempt(String title, Runnable r) {
        try { r.run(); System.out.println("OK      : " + title); }
        catch (RuntimeException e) { System.out.println("REJECTED: " + title + "  ->  " + e.getMessage()); }
    }

    public static void main(String[] args) {
        Account a = Account.open(new AccountNumber("1000000001"), new OverdraftLimit(Money.rupees(2000)), Currency.INR);
        Account b = Account.open(new AccountNumber("1000000002"), new OverdraftLimit(Money.rupees(0)), Currency.INR);
        TransferService ts = new TransferService();

        System.out.println("=== 1. Invalid amounts ===");
        attempt("deposit 0", () -> a.deposit(Money.rupees(0), "t1"));
        attempt("deposit -500", () -> a.deposit(Money.ofMinor(-50000, Currency.INR), "t2"));

        System.out.println("\n=== 2. Normal deposit + overdraft ===");
        attempt("deposit 10000", () -> a.deposit(Money.rupees(10000), "DEP-1"));
        attempt("withdraw 11000 (within overdraft 2000)", () -> a.withdraw(Money.rupees(11000), "WD-1"));
        attempt("withdraw 2000 more (exceeds overdraft)", () -> a.withdraw(Money.rupees(2000), "WD-2"));
        System.out.println("Balance A = " + a.balance());
        a.deposit(Money.rupees(5000), "DEP-2");

        System.out.println("\n=== 3. Currency mismatch ===");
        attempt("deposit USD into INR account", () -> a.deposit(Money.ofMinor(1000, Currency.USD), "USD-1"));

        System.out.println("\n=== 4. Transfer 5000 A -> B ===");
        attempt("transfer TX-1", () -> ts.transfer("TX-1", a, b, Money.rupees(5000)));
        System.out.println("A = " + a.balance() + " | B = " + b.balance());

        System.out.println("\n=== 5. Failure during transfer (B is closed) ===");
        Account c = Account.open(new AccountNumber("1000000003"), new OverdraftLimit(Money.rupees(0)), Currency.INR);
        c.close();
        Money before = a.balance();
        attempt("transfer TX-2 to closed account", () -> ts.transfer("TX-2", a, c, Money.rupees(1000)));
        System.out.println("A before = " + before + " | A after = " + a.balance() + "  (money not lost)");

        System.out.println("\n=== 6. Frozen account ===");
        a.freeze();
        attempt("withdraw from frozen A", () -> a.withdraw(Money.rupees(100), "WD-3"));
        a.unfreeze();
        attempt("withdraw after unfreeze", () -> a.withdraw(Money.rupees(100), "WD-4"));

        System.out.println("\n=== 7. Close rules ===");
        attempt("close A with non-zero balance", a::close);

        System.out.println("\n=== 8. Ledger of A ===");
        a.ledger().forEach(System.out::println);
        Money sum = Money.zero(Currency.INR);
        for (LedgerEntry e : a.ledger()) {
            sum = (e.type == EntryType.CREDIT) ? sum.plus(e.amount) : sum.minus(e.amount);
        }
        System.out.println("Sum of ledger = " + sum + " | Balance = " + a.balance() + " | match = " + sum.equals(a.balance()));
    }
}