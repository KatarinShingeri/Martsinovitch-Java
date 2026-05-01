package martsinovich.java;

import martsinovich.java.tasks.TaskOne;
import martsinovich.java.tasks.TaskThree;
import martsinovich.java.tasks.TaskTwo;

import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Задание 1");
        TaskOne.execute(scanner);
        System.out.println("Задание 2");
        TaskTwo.execute(scanner);
        System.out.println("Задание 3");
        TaskThree.execute();
    }
}