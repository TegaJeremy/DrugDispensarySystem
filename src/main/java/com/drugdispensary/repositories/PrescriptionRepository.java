package com.drugdispensary.repositories;

import com.drugdispensary.models.Prescription;

import java.util.ArrayList;
import java.util.List;

public class PrescriptionRepository {
    private static final List<Prescription> prescriptions = new ArrayList<>();
    public static void save(Prescription prescription) {
        prescriptions.add(prescription);
    }

    public static List<Prescription>getAll(){
        return prescriptions;
    }

    public static Prescription findById(int id) {
        for(Prescription prescription : prescriptions){
            if(prescription.getId() == id){
                return prescription;
            }
        }
        return null;
    }
    public static Prescription findByCode(String code) {
        for(Prescription prescription : prescriptions){
            if(prescription.getPrescriptionId() != null && prescription.getPrescriptionId().equals(code)) {
                return prescription;
            }
        }
        return null;
    }
}
