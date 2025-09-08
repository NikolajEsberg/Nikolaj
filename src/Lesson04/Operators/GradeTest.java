package Lesson04.Operators;

import java.util.Scanner;

public class GradeTest {
    public static void main(String[] args) {
        test();
    }
    public static void test()
    {
        Scanner input = new Scanner(System.in);

        System.out.print("Skriv din karakter (100-0): ");
        int score = input.nextInt();

        Grade grade = new Grade(score);

        System.out.println("Din score: " + grade.getScore());
        System.out.print("Din karakter: " + grade.getGrade());

        input.close();
    }
}

