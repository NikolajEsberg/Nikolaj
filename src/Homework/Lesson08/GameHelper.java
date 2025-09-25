package Homework.Lesson08;

import java.util.Scanner;

public class GameHelper {
    private Scanner scanner = new Scanner(System.in);

    public String getUserInput(String prompt) {
        System.out.print(prompt + " ");
        return scanner.nextLine();
    }
}
