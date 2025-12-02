package org.example;

public abstract class Calculator {
    public static double add(double a, double b) throws InvalidInputException {
        if (Double.isNaN(a) || Double.isNaN(b) || Double.isInfinite(a) || Double.isInfinite(b)) {
            throw new InvalidInputException("Некортектні вхідні дані для додавання");
        }
        return a + b;
    }

    public static double subtract(double a, double b) throws InvalidInputException {
        if (Double.isNaN(a) || Double.isNaN(b) || Double.isInfinite(a) || Double.isInfinite(b)) {
            throw new InvalidInputException("Некортектні вхідні дані для віднімання");
        }
        return a - b;
    }

    public static double multiply(double a, double b) throws InvalidInputException {
        if (Double.isNaN(a) || Double.isNaN(b) || Double.isInfinite(a) || Double.isInfinite(b)) {
            throw new InvalidInputException("Некортектні вхідні дані для множення");
        }
        return a * b;
    }

    public static double divide(double a, double b) throws InvalidInputException {
        if (Double.isNaN(a) || Double.isNaN(b) || Double.isInfinite(a) || Double.isInfinite(b)) {
            throw new InvalidInputException("Некортектні вхідні дані для ділення");
        }
        if (b == 0) {
            throw new ArithmeticException("На нуль ділити не можна");
        }
        return a / b;
    }
}
