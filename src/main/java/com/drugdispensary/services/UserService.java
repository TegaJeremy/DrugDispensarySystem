package com.drugdispensary.services;

import com.drugdispensary.models.*;
import com.drugdispensary.utils.CodeGenerator;

import java.util.ArrayList;
import java.util.List;

public class UserService {
    private static final List<User> users = new ArrayList<>();
    private static int doctorCount = 0;
    private static int pharmacistCount = 0;

    public static Doctor createDoctor(String firstName, String lastName, String email, String phoneNumber, String address, String hashedPassword){
        doctorCount++;
        String code = CodeGenerator.generateCode("DOC", doctorCount - 1);
        Doctor doctor = new Doctor(firstName, lastName, email, phoneNumber, address, hashedPassword);
        doctor.setUserCode(code);
        users.add(doctor);
        return doctor;
    }

    public static Pharmacist createPharmacist(String firstName, String lastName, String email, String phoneNumber, String address, String hashedPassword){
        pharmacistCount++;
        String code = CodeGenerator.generateCode("PHARM", pharmacistCount - 1);
        Pharmacist pharmacist = new Pharmacist(firstName, lastName, email, phoneNumber, address, hashedPassword);
        pharmacist.setUserCode(code);
        users.add(pharmacist);
        return pharmacist;
    }
    public static List<User> getAllUsers(){
        return users;
    }
    public static User findUserByCode(String code){
        for(User user : users){
            if (user.getUserCode() != null && user.getUserCode().equals(code)){
                return user;
            }
        }
        return null;
    }
}
