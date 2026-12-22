package com.lifelink.model;

public sealed interface RequestState permits Pending, Approved, Issued, Rejected {
    String name();
    RequestState approve();
    RequestState issue();
    RequestState reject();
}
