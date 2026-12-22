package com.lifelink.domain.ports;

/** Publishes domain events without exposing a particular messaging technology. */
@FunctionalInterface
public interface DomainEvents {
    void publish(Object event);
}
