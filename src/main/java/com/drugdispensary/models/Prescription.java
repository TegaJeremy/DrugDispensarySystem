package com.drugdispensary.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Prescription {
    private int id;
    private String prescriptionId;
    private Doctor doctor;
    private Patient patient;
    private LocalDateTime createdAt;
    private PrescriptionStatus status;
    private List<PrescriptionItem> items = new ArrayList<>();

    public Prescription(Doctor doctor, Patient patient) {
        this.doctor = doctor;
        this.patient = patient;
        this.createdAt = LocalDateTime.now();
        this.status = PrescriptionStatus.CREATED;
    }

    public void addItem(PrescriptionItem item){
        items.add(item);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPrescriptionId() {
        return prescriptionId;
    }

    public void setPrescriptionId(String prescriptionId) {
        this.prescriptionId = prescriptionId;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public PrescriptionStatus getStatus() {
        return status;
    }

    public void setStatus(PrescriptionStatus status) {
        this.status = status;
    }

    public List<PrescriptionItem> getItems() {
        return items;
    }
}
