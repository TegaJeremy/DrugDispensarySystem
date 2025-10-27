package com.drugdispensary.models;

public class Pharmacist extends User {
    public Pharmacist(String firstName, String lastName, String email, String phoneNumber, String address, String hashedPassword) {
        super(Role.PHARMACIST, firstName, lastName, email, phoneNumber, address, hashedPassword);
    }
}
