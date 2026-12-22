package com.lifelink.allocation;
import com.lifelink.model.*; import org.junit.jupiter.api.Test; import java.time.LocalDate; import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
class BloodAllocatorContractTest {
 private static final LocalDate TODAY=LocalDate.of(2026,12,22);
 private BloodInventory inventory(){BloodInventory i=new BloodInventory(); i.addUnit(new WholeBloodUnit(new BloodUnitId("O1"),BloodGroup.O_NEGATIVE,5,TODAY.minusDays(2))); i.addUnit(new WholeBloodUnit(new BloodUnitId("O2"),BloodGroup.O_NEGATIVE,4,TODAY.minusDays(1))); i.addUnit(new WholeBloodUnit(new BloodUnitId("A1"),BloodGroup.A_NEGATIVE,3,TODAY.minusDays(1))); return i;}
 private BloodRequest request(int q,BloodGroup g){HospitalStaff h=new HospitalStaff("H1","Staff","staff@test.in","demo","City Hospital"); return new BloodRequest(new RequestId("R"+q+g),h,g,q,false);}
 private List<BloodAllocator> implementations(){return List.of(new NearestExpiryAllocator(inventory(),TODAY),new StockBalancingAllocator(inventory(),TODAY),new ExactMatchAllocator(inventory(),TODAY));}
 @Test void neverReturnsNull(){for(var a:implementations()) assertNotNull(a.allocate(request(2,BloodGroup.O_NEGATIVE)));}
 @Test void allocatedQuantityIsRemovedFromAvailableStock(){for(var a:implementations()){var r=a.allocate(request(2,BloodGroup.O_NEGATIVE)); assertEquals(2,r.quantity()); assertEquals(3,r.bloodUnit().getQuantity());}}
 @Test void acceptsCompatibleBloodGroup(){for(var a:implementations()) assertDoesNotThrow(()->a.allocate(request(1,BloodGroup.A_POSITIVE)));}
 @Test void throwsWhenNothingFits(){for(var a:implementations()) assertThrows(NoBloodAvailable.class,()->a.allocate(request(100,BloodGroup.O_NEGATIVE)));}
 @Test void releaseIsIdempotent(){for(var a:implementations()){var r=a.allocate(request(2,BloodGroup.O_NEGATIVE)); int left=r.bloodUnit().getQuantity(); a.release(r); a.release(r); assertEquals(left+2,r.bloodUnit().getQuantity());}}
 @Test void expiredUnitsAreNeverAllocated(){BloodInventory i=new BloodInventory(); i.addUnit(new WholeBloodUnit(new BloodUnitId("OLD"),BloodGroup.O_NEGATIVE,10,TODAY.minusDays(40))); var a=new NearestExpiryAllocator(i,TODAY); assertThrows(NoBloodAvailable.class,()->a.allocate(request(1,BloodGroup.O_NEGATIVE)));}
 @Test void exactMatchIsPreferred(){BloodInventory i=new BloodInventory(); i.addUnit(new WholeBloodUnit(new BloodUnitId("O"),BloodGroup.O_NEGATIVE,2,TODAY.minusDays(1))); i.addUnit(new WholeBloodUnit(new BloodUnitId("A"),BloodGroup.A_NEGATIVE,2,TODAY.minusDays(1))); var a=new ExactMatchAllocator(i,TODAY); assertEquals(BloodGroup.A_NEGATIVE,a.allocate(request(1,BloodGroup.A_NEGATIVE)).bloodUnit().getBloodGroup());}
}
