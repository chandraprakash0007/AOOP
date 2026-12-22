package com.lifelink.infra.memory;
import com.lifelink.domain.ports.BloodRequestRepository;
import com.lifelink.model.BloodRequest;
import com.lifelink.model.RequestId;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
public final class InMemoryBloodRequestRepository implements BloodRequestRepository {
    private final Map<RequestId, BloodRequest> data = new ConcurrentHashMap<>();
    public void save(BloodRequest request) { data.put(request.getId(), request); }
    public Optional<BloodRequest> byId(RequestId id) { return Optional.ofNullable(data.get(id)); }
}
