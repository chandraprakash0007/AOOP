package com.lifelink.model;

public final class Pending implements RequestState {
    @Override public String name() { return "PENDING"; }
    @Override public RequestState approve() { return new Approved(); }
    @Override public RequestState issue() { throw new IllegalStateException("Approve request before issuing"); }
    @Override public RequestState reject() { return new Rejected(); }
}
