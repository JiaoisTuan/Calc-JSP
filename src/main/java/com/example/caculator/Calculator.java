package com.example.caculator;

public class Calculator {
    public static double calculate(double firstOperand, double secondOperand, String operator) throws ArithmeticException {
        switch (operator) {
            case "+":
                return firstOperand + secondOperand;
            case "-":
                return firstOperand - secondOperand;
            case "*":
                return firstOperand * secondOperand;
            case "/":
                if (secondOperand == 0) {
                    throw new ArithmeticException("Lỗi: Không thể chia cho số 0!");
                }
                return firstOperand / secondOperand;
            default:
                throw new RuntimeException("Toán tử không hợp lệ!");
        }
    }
}

