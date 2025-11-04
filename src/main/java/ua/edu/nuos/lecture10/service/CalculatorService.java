package ua.edu.nuos.lecture10.service;

import org.springframework.stereotype.Service;

@Service
public class CalculatorService {

    public String calculate(String operation, String left, String right) {
        if ("clear".equals(operation)) {
            return "";
        }

        try {
            double first = Double.parseDouble(left);
            double second = Double.parseDouble(right);

            switch (operation) {
                case "add" -> {
                    return format(first + second);
                }
                case "subtract" -> {
                    return format(first - second);
                }
                case "multiply" -> {
                    return format(first * second);
                }
                case "divide" -> {
                    if (Math.abs(second) < 1e-10) {
                        return "Error: Division by zero";
                    }
                    return format(first / second);
                }
                case "reminder" -> {
                    if (Math.abs(second) < 1e-10) {
                        return "Error: Division by zero";
                    }
                    return format(first % second);
                }
                default -> {
                    return "Error: Unknown operation";
                }

            }
        } catch (NumberFormatException e) {
            return "Error: Invalid number";
        } catch (ArithmeticException e) {
            return "Error: Division by zero";
        }
    }


    private String format(double value) {
        StringBuilder format = new StringBuilder(String.format("%.10f", value));
        while (!format.isEmpty() && format.charAt(format.length() - 1) == '0') {
            format.deleteCharAt(format.length() - 1);
        }
        if (format.isEmpty()) return "0";
        if (format.charAt(format.length() - 1) == ',') {
            format.deleteCharAt(format.length() - 1);
        }
        return format.toString();
    }
}
