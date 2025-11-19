package org.example;

public class Fraction {
    int Numerator;
    int Denominator;

    public Fraction(final int numerator, final int denominator) {
        if (denominator == 0) {
            throw new NullDenominatorException("Ошибка деление на 0 запрещено!");
        }
        Numerator = numerator;
        Denominator = denominator;
        System.out.println("Создана дробь: " + Numerator + "/" + Denominator);
    }

    public int getNumerator() {
        return Numerator;
    }

    public int GetDenominator() {
        return Denominator;
    }
}
