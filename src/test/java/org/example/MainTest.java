package org.example;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class MainTest {
    @Test(expected = NullDenominatorException.class)
    public void testFraction() {
        int a = 15;
        int b = 0;
        Fraction fr = new Fraction(a, b);
    }

    @Test
    public void testGetters() {
        int a = 15;
        int b = 7;
        Fraction fr = new Fraction(a, b);

        assertEquals(a, fr.getNumerator());
        assertEquals(b, fr.GetDenominator());
    }
}