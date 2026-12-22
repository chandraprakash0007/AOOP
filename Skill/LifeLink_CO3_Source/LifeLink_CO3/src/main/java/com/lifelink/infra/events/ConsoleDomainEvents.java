package com.lifelink.infra.events;
import com.lifelink.domain.ports.DomainEvents;
public final class ConsoleDomainEvents implements DomainEvents {
    @Override public void publish(Object event) {
        System.out.println("[DOMAIN EVENT] " + event);
    }
}
