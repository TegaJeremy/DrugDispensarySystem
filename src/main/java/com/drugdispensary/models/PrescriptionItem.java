package com.drugdispensary.models;

public class PrescriptionItem {
    private int id;
    private Drug drug;
    private int quantity;
    private String dosageInstruction;

    public PrescriptionItem(Drug drug, int quantity, String dosageInstruction) {
        this.drug = drug;
        this.quantity = quantity;
        this.dosageInstruction = dosageInstruction;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Drug getDrug() {
        return drug;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getDosageInstruction() {
        return dosageInstruction;
    }
}
