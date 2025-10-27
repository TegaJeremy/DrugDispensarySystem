package com.drugdispensary.utils;

public class CodeGenerator {
    public static String generateCode(String prefix, int lastNumber){
        int nextNumber = lastNumber + 1;
        String numberStr = Integer.toString(nextNumber);
        while(numberStr.length() < 6){
            numberStr = "0" + numberStr;
        }
        return prefix + numberStr;
    }
}
