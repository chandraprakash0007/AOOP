package com.lifelink.model;

public final class Rejected implements RequestState {
    @Override public String name() { return "REJECTED"; }
    @Override public RequestState approve() { throw new IllegalStateException("Rejected request is final"); }
    @Override public RequestState issue() { throw new IllegalStateException("Rejected request cannot be issued"); }
    @Override public RequestState reject() { throw new IllegalStateException("Request is already rejected"); }
}
