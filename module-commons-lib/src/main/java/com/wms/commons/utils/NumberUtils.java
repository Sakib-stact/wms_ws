package com.wms.commons.utils;


import java.math.BigDecimal;
import java.util.Random;
public class NumberUtils {

    public static String getRandomNumberString() {
        Random rnd = new Random();
        int number = rnd.nextInt(999999);
        return String.format("%06d", number);
    }

    public static Long parseLong(String longStr) {
        try{
            return Long.parseLong(longStr);
        } catch (Exception e) {
            //log.error("parseLong", e);
            return 0L;
        }
    }

    public static Integer parseInt(String intStr) {
        try{
            return Integer.parseInt(intStr);
        } catch (Exception e) {
            //log.error("parseInt", e);
            return 0;
        }
    }

    public static boolean isIntegerNullOrZero(Integer number){
        return number == null || number == 0;
    }

    public static boolean isDoubleNullOrZero(Double number){
        return number == null || number == 0;
    }

    public static boolean isBigDecimalNullOrZero(BigDecimal number){
        return number == null || number.compareTo(BigDecimal.ZERO) == 0;
    }

    public static boolean isLongNullOrZero(Long number){
        return number == null || number == 0;
    }
}
