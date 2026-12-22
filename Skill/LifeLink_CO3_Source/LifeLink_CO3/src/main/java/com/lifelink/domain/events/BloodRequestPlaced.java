package com.lifelink.domain.events;
import com.lifelink.model.BloodGroup;
import com.lifelink.model.RequestId;
import java.time.Instant;
public record BloodRequestPlaced(RequestId requestId, BloodGroup bloodGroup,
                                 int unitsNeeded, Instant occurredAt) {}
