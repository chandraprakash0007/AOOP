package com.lifelink.model;

import java.util.Objects;

public final class BloodRequest {
    private final RequestId id;
    private final HospitalStaff requestedBy;
    private final BloodGroup bloodGroup;
    private final int unitsNeeded;
    private final boolean urgent;
    private RequestState state;

    public BloodRequest(RequestId id, HospitalStaff requestedBy,
                        BloodGroup bloodGroup, int unitsNeeded, boolean urgent) {
        this.id = Objects.requireNonNull(id);
        this.requestedBy = Objects.requireNonNull(requestedBy);
        this.bloodGroup = Objects.requireNonNull(bloodGroup);
        if (unitsNeeded <= 0) throw new IllegalArgumentException("Units needed must be positive");
        this.unitsNeeded = unitsNeeded;
        this.urgent = urgent;
        this.state = new Pending();
    }

    public RequestId getId() { return id; }
    public HospitalStaff getRequestedBy() { return requestedBy; }
    public BloodGroup getBloodGroup() { return bloodGroup; }
    public int getUnitsNeeded() { return unitsNeeded; }
    public boolean isUrgent() { return urgent; }
    public String getStatus() { return state.name(); }
    public boolean isFinal() { return state instanceof Issued || state instanceof Rejected; }

    public void approve() { state = state.approve(); }
    public void markIssued() { state = state.issue(); }
    public void reject() { state = state.reject(); }
}
