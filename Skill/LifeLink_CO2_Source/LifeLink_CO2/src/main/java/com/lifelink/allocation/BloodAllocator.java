package com.lifelink.allocation;
import com.lifelink.model.BloodRequest;
/**
 * CONTRACT — applies to every implementation.
 *
 * allocate(request)
 * PRE  : request is non-null and requests a positive quantity and a blood group.
 * POST : returns a non-null reservation for exactly the requested quantity, from a
 *        compatible, unexpired unit; stock decreases by that quantity. If none exists,
 *        throws NoBloodAvailable and stock remains unchanged.
 * INV  : stock never becomes negative; incompatible/expired units are never reserved.
 *
 * Timing       : synchronous; the stock change is complete before return.
 * Side effects : successful allocation decreases inventory; release restores it.
 * Idempotency  : releasing the same reservation repeatedly restores stock only once.
 * Threading    : implementations serialize their own allocate/release operations;
 *                stock decrement itself is atomic on the selected blood unit.
 * Ordering     : policy chooses only among compatible, unexpired units with enough stock;
 *                ties are resolved deterministically.
 *
 * release(reservation)
 * PRE  : reservation is non-null and was created by this allocator.
 * POST : first call restores reserved quantity; later calls do nothing.
 * INV  : release cannot make stock exceed the pre-allocation quantity.
 */
public interface BloodAllocator {
 BloodReservation allocate(BloodRequest request) throws NoBloodAvailable;
 void release(BloodReservation reservation);
}
