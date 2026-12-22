package com.lifelink.allocation;
import com.lifelink.model.*; import org.junit.jupiter.api.Test; import java.time.LocalDate; import static org.junit.jupiter.api.Assertions.*;
class BloodAllocatorCanaryTest {
 @Test void rejectsNullReturningAllocator(){BloodAllocator a=new BrokenAllocator(); HospitalStaff h=new HospitalStaff("H","Staff","s@test.in","demo","Hospital"); BloodRequest r=new BloodRequest(new RequestId("R"),h,BloodGroup.O_NEGATIVE,1,true); assertThrows(AssertionError.class,()->assertNotNull(a.allocate(r)));}
 @Test void rejectsNonIdempotentRelease(){BloodAllocator a=new BrokenAllocator(); var unit=new WholeBloodUnit(new BloodUnitId("B"),BloodGroup.O_NEGATIVE,1,LocalDate.of(2026,12,1)); var fake=new BloodReservation(unit,1); assertThrows(AssertionError.class,()->{assertDoesNotThrow(()->a.release(fake)); assertDoesNotThrow(()->a.release(fake));});}
}
