# LifeLink CO3 — Dependency Inversion and Clean Architecture

CO3 translates the parking BookingService architecture task into the LifeLink domain:
a hospital staff member places a blood request, compatible stock is reserved, the request
is persisted through a repository port, and domain events are published.

## Main mapping
- `BookingService` -> `BloodRequestService`
- `SpotAllocator` -> existing CO2 `BloodAllocator` port
- `TicketRepository` -> `BloodRequestRepository`
- `DomainEvents` -> `DomainEvents`
- `Clock` -> injected `java.time.Clock`
- SMS/event notification -> event adapter/subscriber
- PaymentGateway / FarePolicy -> intentionally omitted: LifeLink does not charge for blood.

## Architecture
`com.lifelink.domain` depends only on model/allocation abstractions and Java types.
It does not import `com.lifelink.infra` or web/framework packages.
Concrete in-memory repository and event adapters live under `com.lifelink.infra`.
`CompositionRoot` is the wiring point that chooses concrete implementations.

## Compile and run (JDK 17+)
```powershell
javac -d out src/main/java/com/lifelink/model/*.java src/main/java/com/lifelink/allocation/*.java src/main/java/com/lifelink/domain/ports/*.java src/main/java/com/lifelink/domain/events/*.java src/main/java/com/lifelink/domain/*.java src/main/java/com/lifelink/infra/memory/*.java src/main/java/com/lifelink/infra/events/*.java src/main/java/com/lifelink/CompositionRoot.java
java -cp out com.lifelink.CompositionRoot
```
JUnit tests are under `src/test/java` and require JUnit Jupiter 5.

## Important
This is an academic software architecture example, not a clinical blood allocation system.
The current compatibility method models red-cell compatibility; plasma requires separate
component-specific rules validated by qualified medical professionals.
