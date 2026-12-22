package com.lifelink.model;

import java.time.LocalDate;
import java.util.Objects;

public final class Donor extends User {
    private final DonorId donorId;
    private final DonorRegistration registration;
    private final BloodGroup bloodGroup;
    private LocalDate lastDonationDate;

    public Donor(String id, String name, String email, String password,
                 DonorId donorId, DonorRegistration registration,
                 BloodGroup bloodGroup, LocalDate lastDonationDate) {
        super(id, name, email, password);
        this.donorId = Objects.requireNonNull(donorId);
        this.registration = Objects.requireNonNull(registration);
        this.bloodGroup = Objects.requireNonNull(bloodGroup);
        this.lastDonationDate = lastDonationDate;
    }

    public DonorId getDonorId() { return donorId; }
    public DonorRegistration getRegistration() { return registration; }
    public BloodGroup getBloodGroup() { return bloodGroup; }
    public LocalDate getLastDonationDate() { return lastDonationDate; }

    public boolean isEligibleOn(LocalDate date) {
        Objects.requireNonNull(date, "Date cannot be null");
        return lastDonationDate == null || !date.isBefore(lastDonationDate.plusDays(90));
    }

    public void donate(LocalDate date) {
        Objects.requireNonNull(date, "Donation date cannot be null");
        if (!isEligibleOn(date)) {
            throw new DonorNotEligibleException("Donor must wait 90 days between donations");
        }
        lastDonationDate = date;
    }

    @Override
    public String getRole() { return "DONOR"; }
}
