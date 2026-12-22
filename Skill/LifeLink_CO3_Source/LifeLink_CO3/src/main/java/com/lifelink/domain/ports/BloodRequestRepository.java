package com.lifelink.domain.ports;
import com.lifelink.model.BloodRequest;
import com.lifelink.model.RequestId;
import java.util.Optional;

/** Domain-owned persistence port. Infrastructure supplies the implementation. */
public interface BloodRequestRepository {
    void save(BloodRequest request);
    Optional<BloodRequest> byId(RequestId id);
}
