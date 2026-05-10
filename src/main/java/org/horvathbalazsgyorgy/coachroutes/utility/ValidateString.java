package org.horvathbalazsgyorgy.coachroutes.utility;

/**
 * Helper utility osztály annak ellenőrzésére, hogy egy String valóban String-e, vagy Integer.
 */
public class ValidateString {
    /**
     * Az osztály privát konstruktora, vagyis nem lehet példányosítani az osztályt.
     */
    private ValidateString() {
    }

    /**
     * Ellenőrzni, hogy a megadott String megfeleltethető-e egy Integer-nek.
     *
     * @param str A String, amit ellenőrizni szeretnénk.
     * @return A megadott String egy szám-e. Csak és csak is akkor szám, ha a megadott String
     * minden karaktere egy szám.
     */
    public static boolean isNumber(String str) {
        int sum = 0;
        if (str.charAt(0) == '-') return false;
        for (int i = 0; i < str.length(); i++) {
            if (Character.isDigit(str.charAt(i))) sum++;
        }
        return sum == str.length();
    }

    /**
     * Ellenőrzi, hogy a megadott String valóban String-e.
     *
     * @param str A String, amit ellenőrizni szeretnénk.
     * @return A megadott String valóban String-e. Csak és csak is akkor String, ha egyik
     * karaktere sem szám.
     */
    public static boolean isString(String str) {
        int sum = 0;
        if (str.charAt(0) == '-') return false;
        for (int i = 0; i < str.length(); i++) {
            if (Character.isDigit(str.charAt(i))) sum++;
        }
        return sum == 0;
    }
}
