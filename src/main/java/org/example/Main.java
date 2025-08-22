package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите выражение(например a + b, a - b, a * b, a / b): ");
        String expression = scanner.nextLine().trim();
        System.out.println(calc(expression));
    }

    public static String calc(String input) {
        int output=0;
        try {
            String[] elements = input.split(" ");
            if (elements.length != 3) {
                throw new IllegalArgumentException("Введено неверное количество элементов выражения");
            }

            int a = Integer.parseInt(elements[0]);
            int b = Integer.parseInt(elements[2]);
            String operator = elements[1];

            if (a < 1 || a > 10 || b < 1 || b > 10) {
                throw new IllegalArgumentException("Необходимо ввести числа от 1 до 10");
            }

            switch (operator) {
                case "+":
                    output = a + b;
                    break;
                case "-":
                    output = a - b;
                    break;
                case "*":
                    output = a * b;
                    break;
                case "/":
                    output = a / b;
                    break;
                default:
                    throw new IllegalArgumentException("Введён недопустимый оператор " + operator);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Integer.toString(output);
    }
}
