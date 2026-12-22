package com.lifelink.model;

import java.time.LocalDate;

public class Week1Demo {
    public static void main(String[] args) {
        Donor donor = new Donor(
                "U101", "Rahul", "rahul@example.com", "demo-password",
                new DonorId("D101"), new DonorRegistration("DON-AB1234"),
                BloodGroup.O_NEGATIVE, null
        );

        System.out.println("Donor role: " + donor.getRole());
        System.out.println("Eligible today: " + donor.isEligibleOn(LocalDate.of(2026, 12, 22)));

        BloodInventory inventory = new BloodInventory();
        inventory.addUnit(new WholeBloodUnit(
                new BloodUnitId("BU101"), BloodGroup.O_NEGATIVE, 3,
                LocalDate.of(2026, 12, 1)
        ));

        System.out.println("O-negative units available: "
                + inventory.totalAvailable(BloodGroup.O_NEGATIVE, LocalDate.of(2026, 12, 22)));

        HospitalStaff staff = new HospitalStaff(
                "U201", "Asha", "asha@cityhospital.com", "demo-password", "City Hospital"
        );

        BloodRequest request = new BloodRequest(
                new RequestId("R101"), staff, BloodGroup.O_NEGATIVE, 2, true
        );

        System.out.println("Initial request status: " + request.getStatus());
        request.approve();
        System.out.println("After approval: " + request.getStatus());
        request.markIssued();
        System.out.println("After issue: " + request.getStatus());
    }
}
