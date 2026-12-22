package com.lifelink.infra.events;
import com.lifelink.domain.ports.DomainEvents;
/** Test/demo adapter simulating a failed SMS/event subscriber. */
public final class FailingDomainEvents implements DomainEvents {
    @Override public void publish(Object event) {
        throw new IllegalStateException("Simulated notification provider outage");
    }
}
