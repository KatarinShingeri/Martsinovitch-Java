package martsinovich.java.tasks;

import java.util.Scanner;

public class TaskOne {

    public static void execute(Scanner scanner) {
        int a = inputNumber("Введите число A", scanner);
        int b = inputNumber("Введите число B", scanner);
        System.out.println("A = " + a + ", B = " + b);

        if (a == b) {
            System.out.println("A = B = " + a);
        } else if (a < b) {
            System.out.println("A < B (" + a + " < " + b + ")");
        } else {
            System.out.println("A > B (" + a + " > " + b + ")");
        }

        System.out.println("A + B (" + a + " + " + b + ") = " + (a + b));
        System.out.println("A - B (" + a + " - " + b + ") = " + (a - b));
        System.out.println("B - A (" + b + " - " + a + ") = " + (b - a));
        System.out.println("A * B (" + a + " * " + b + ") = " + a * b);
        System.out.println("A / B (" + a + " / " + b + ") = " + (double) a / (double) b);
        System.out.println("B / A (" + b + " / " + a + ") = " + (double) b / (double) a);
    }

    private static int inputNumber(String prompt, Scanner scanner) {
        int number;
        while (true) {
            System.out.print(prompt + ": ");
            if (scanner.hasNextInt()) {
                number = scanner.nextInt();
                scanner.nextLine();
                break;
            } else {
                System.out.println("Ошибка! Введите целое число.");
                scanner.nextLine();
            }
        }
        return number;
    }
}
