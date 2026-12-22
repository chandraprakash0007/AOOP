package com.lifelink.model;

public final class Approved implements RequestState {
    @Override public String name() { return "APPROVED"; }
    @Override public RequestState approve() { throw new IllegalStateException("Request is already approved"); }
    @Override public RequestState issue() { return new Issued(); }
    @Override public RequestState reject() { throw new IllegalStateException("Approved request cannot be rejected in this workflow"); }
}
