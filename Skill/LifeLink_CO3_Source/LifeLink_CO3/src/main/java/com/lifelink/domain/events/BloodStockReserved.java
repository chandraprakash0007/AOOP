package com.lifelink.domain.events;
import com.lifelink.model.BloodUnitId;
import com.lifelink.model.RequestId;
import java.time.Instant;
public record BloodStockReserved(RequestId requestId, BloodUnitId bloodUnitId,
                                 int quantity, Instant occurredAt) {}
