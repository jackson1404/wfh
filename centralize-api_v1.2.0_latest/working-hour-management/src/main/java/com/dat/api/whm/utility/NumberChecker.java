package com.dat.api.whm.utility;

public final class NumberChecker {

    public static boolean isNumberic(String str){
        if(str == null || str.isBlank()) return false;
        return str.matches("\\d+");
    }
}
