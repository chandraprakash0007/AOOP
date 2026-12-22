package com.lifelink.model;

public final class Issued implements RequestState {
    @Override public String name() { return "ISSUED"; }
    @Override public RequestState approve() { throw new IllegalStateException("Issued request is final"); }
    @Override public RequestState issue() { throw new IllegalStateException("Request is already issued"); }
    @Override public RequestState reject() { throw new IllegalStateException("Issued request is final"); }
}
