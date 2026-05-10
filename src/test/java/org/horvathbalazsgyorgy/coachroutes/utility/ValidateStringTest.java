package org.horvathbalazsgyorgy.coachroutes.utility;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * A ValidateString osztály függvényeinek tesztelése.
 */
class ValidateStringTest {
    /**
     * Az isString() függvény tesztelése különböző bemenetekkel.
     */
    @Test
    void testIsString(){
        String string = "Ez egy String";
        String notString = "Ez is egy Str1ng?";
        String hyphenString = "-Ez vajon String?";
        assertTrue(ValidateString.isString(string));
        assertFalse(ValidateString.isString(notString));
        assertFalse(ValidateString.isString(hyphenString));
    }

    /**
     * Az isNumber() függvény tesztelése különböző bemenetekkel.
     */
    @Test
    void testIsNumber(){
        String number = "20241123";
        String notNumber = "123A5678a";
        String minusNumber = "-10";
        assertTrue(ValidateString.isNumber(number));
        assertFalse(ValidateString.isNumber(notNumber));
        assertFalse(ValidateString.isNumber(minusNumber));
    }
}