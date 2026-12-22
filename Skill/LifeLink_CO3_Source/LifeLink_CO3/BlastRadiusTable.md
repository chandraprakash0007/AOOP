# Blast radius — LifeLink CO3

The counts below refer to the supplied CO3 implementation and the files that would
normally be touched by each change. "Core files" means domain/application files;
"tests invalidated" means tests that need behavioral review, not necessarily deletion.

| Change | Files reopened | Core files | Tests invalidated | Wiring |
|---|---:|---:|---:|---:|
| Swap payment vendor (before: vendor called directly in service) | 2 | 1 | 1 | 0 |
| Swap payment vendor (after: no payment in LifeLink) | 1 | 0 | 0 | 1 |
| Add notification channel (before: sender constructed in service) | 2 | 1 | 1 | 0 |
| Add notification channel (after: event adapter/subscriber) | 2 | 0 | 0 | 1 |
| EV per-kWh billing (before: fare calculation embedded in booking flow) | 3 | 2 | 2 | 0 |
| EV per-kWh billing (after: not a LifeLink concern) | 0 | 0 | 0 | 0 |

## Deliberately omitted seam

I deliberately did not introduce a `PaymentGateway` or `FarePolicy` port. LifeLink is a
blood donation, inventory and hospital-request platform; it does not charge patients
for blood units. Adding payment abstractions merely to imitate a parking project would
create an unused concept and weaken the domain model. Blood compatibility and stock
selection already belong to the allocation policy. If the project later adds a legitimate
paid service (for example, optional logistics), that separate use case can introduce its
own pricing and payment ports.
