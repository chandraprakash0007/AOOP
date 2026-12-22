package com.lifelink.model;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@FunctionalInterface
public interface AllocationStrategy {
    Optional<BloodUnit> pick(BloodGroup requestedGroup, List<BloodUnit> units, LocalDate date);
}
