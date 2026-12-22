# LifeLink CO2 – Blood Allocation

CO2 converts the parking allocator assignment into a LifeLink blood-stock allocator.

## Mapping
- SpotAllocator -> BloodAllocator
- Spot -> BloodReservation (blood unit + reserved quantity)
- NearestFirstAllocator -> NearestExpiryAllocator (FEFO)
- LevelBalancingAllocator -> StockBalancingAllocator (largest remaining eligible stock first)
- SizeFitAllocator -> ExactMatchAllocator (exact blood group first, compatible fallback)
- NoSpotAvailable -> NoBloodAvailable

`BloodAllocator.java` contains the PRE, POST, INV and quality clauses. `AbstractBloodAllocator`
enforces common reservation/release behavior. `BrokenAllocator` is the negative canary.
The JUnit 5 tests apply the same assertions to all three valid implementations.

## Compile production sources (JDK 17+)
```powershell
javac -d out src/main/java/com/lifelink/model/*.java src/main/java/com/lifelink/allocation/*.java
```
JUnit tests require JUnit Jupiter 5 on the test classpath.

## Important domain note
The supplied LifeLink presentation describes blood-group compatibility. The included
`BloodGroup.canDonateTo` models red-cell compatibility only. Plasma compatibility differs;
component-specific rules must be added and medically validated before real-world use.
The code is an academic domain-model exercise, not a clinical allocation system.
