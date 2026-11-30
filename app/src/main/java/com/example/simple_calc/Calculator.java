package com.example.simple_calc;

/**
 * Calculator utility class with the methods for basic arithmetic operations.
 */
public class Calculator {

    // Enumeration for the operators
    public enum Operator {
        ADD, SUB, DIV, MUL
    }

    /**
     * Addition operation
     */
    public double add(double firstOperand, double secondOperand) {
        return firstOperand + secondOperand;
    }

    /**
     * Subtraction operation
     */
    public double sub(double firstOperand, double secondOperand) {
        return firstOperand - secondOperand;
    }

    /**
     * Division operation
     */
    public double div(double firstOperand, double secondOperand) {
        return firstOperand / secondOperand;
    }

    /**
     * Multiplication operation
     */
    public double mul(double firstOperand, double secondOperand) {
        return firstOperand * secondOperand;
    }
}
