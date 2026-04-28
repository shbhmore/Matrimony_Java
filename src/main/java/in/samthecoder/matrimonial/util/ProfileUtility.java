package in.samthecoder.matrimonial.util;

import java.time.LocalDate;
import java.time.Period;

public class ProfileUtility {

    public static int calculateAge(LocalDate dob) {
        if (dob == null) return 0;
        return Period.between(dob, LocalDate.now()).getYears();
    }

    public static boolean isEligible(LocalDate dob) {
        return calculateAge(dob) >= 18;
    }

    public static String formatHeight(Double heightCm) {
        if (heightCm == null) return "N/A";
        double inches = heightCm / 2.54;
        int feet = (int) (inches / 12);
        int remainingInches = (int) Math.round(inches % 12);
        return feet + "'" + remainingInches + "\"";
    }
}