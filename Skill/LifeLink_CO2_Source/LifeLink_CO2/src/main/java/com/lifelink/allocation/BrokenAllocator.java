package com.lifelink.allocation;
import com.lifelink.model.BloodRequest;
/** Canary: deliberately violates the contract. */
public final class BrokenAllocator implements BloodAllocator {
 public BloodReservation allocate(BloodRequest r){return null;}
 public void release(BloodReservation r){throw new IllegalStateException("Deliberately broken");}
}
