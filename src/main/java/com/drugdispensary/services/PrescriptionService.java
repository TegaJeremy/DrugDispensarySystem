package com.drugdispensary.services;

import com.drugdispensary.models.*;
import com.drugdispensary.repositories.PrescriptionRepository;
import com.drugdispensary.utils.CodeGenerator;

public class PrescriptionService {
    private static int prescriptionCount = 0;
    public static Prescription createPrescription(Doctor doctor, Patient patient){
        prescriptionCount++;
        String code = CodeGenerator.generateCode("RX", prescriptionCount - 1);
        Prescription prescription = new Prescription(doctor, patient);
        prescription.setPrescriptionId(code);
        PrescriptionRepository.save(prescription);
        return prescription;
    }
    public static void addItemToPrescription(Prescription prescription, Drug drug, int quantity, String dosageInstruction){
        PrescriptionItem item = new PrescriptionItem(drug, quantity, dosageInstruction);
        prescription.addItem(item);
    }
    public static boolean dispensePrescription(Prescription prescription, Pharmacist pharmacist){
        if(prescription.getStatus() == PrescriptionStatus.CREATED) {
            prescription.setStatus(PrescriptionStatus.DISPENSED);
            return true;
        }
        return false;
    }
    public static Prescription findByCode(String code){
        return PrescriptionRepository.findByCode(code);
    }
}
