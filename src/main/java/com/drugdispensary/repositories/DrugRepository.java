package com.drugdispensary.repositories;

import com.drugdispensary.models.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class DrugRepository {
    private static final List<Drug> drugs = new ArrayList<>();

    static {
        Drug paracetamol = new Drug();
        paracetamol.setId(1);
        paracetamol.setName("Paracetamol");
        paracetamol.setCategory(Category.ANALGESIC);
        paracetamol.setType(Type.TABLET);
        paracetamol.setManufactureDate(LocalDate.of(2025, 8, 19));
        paracetamol.setExpiryDate(LocalDate.of(2028, 8, 20));
        paracetamol.setDateAdded(LocalDateTime.now());
        paracetamol.setQuantity(10);

        drugs.add(paracetamol);
    }

    public static List<Drug> getAllDrugs(){
        return drugs;
    }

    public static Drug findDrugById(int id){
        for (Drug drug : drugs) {
            if (drug.getId() == id) {
                return drug;
            }
        }
        return null;
    }
}
