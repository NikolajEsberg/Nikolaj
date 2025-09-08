package Homework.Lesson05;
import java.util.Scanner;
public class Tivoliride {
    public static void main(String[] args) {
        System.out.print("How tall are you? ");
        Scanner format = new Scanner(System.in);
        int userHeight = format.nextInt();
        if (userHeight <= 150) {
            System.out.println("You are too small for the ride!");
        } else if (userHeight >= 151) {
            System.out.println("You are perfect for the ride!");
        } else if (userHeight >= 200) {
            System.out.println("You are way too big for the ride!");
        }


    }
}

