package martsinovich.java.tasks;

import java.util.Scanner;

public class TaskTwo {

    public static void execute(Scanner scanner) {
        String a = inputString("Введите строку A", scanner);
        String b = inputString("Введите строку B", scanner);

        if (a.equals(b)) {
            System.out.println("Строки идентичны");
        } else {
            System.out.println("Строки неидентичны");
        }
    }

    private static String inputString(String prompt, Scanner scanner) {
        String value;
        while (true) {
            System.out.print(prompt + ": ");
            value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                break;
            } else {
                System.out.println("Ошибка! Строка не может быть пустой.");
            }
        }
        return value;
    }
}
