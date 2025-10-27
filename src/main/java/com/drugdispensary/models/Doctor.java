package com.drugdispensary.models;

public class Doctor extends User {
    public Doctor(String firstName, String lastName, String email, String phoneNumber, String address, String hashedPassword) {
        super(Role.DOCTOR, firstName, lastName, email, phoneNumber, address, hashedPassword);
    }
}
