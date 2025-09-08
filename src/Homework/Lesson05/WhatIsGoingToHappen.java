package Homework.Lesson05;

public class WhatIsGoingToHappen {
    public static void main(String[] args) {
        Mysteryone();
        Mysterytwo();
        Mysterythree();
    }
    public static void Mysteryone () {
        int x = 10;
        while (x >= 2) {
            System.out.println("Loop 1: " + x);
            x -= 2;
        }
    }
    public static void Mysterytwo () {
        int y = 10;
        while (y > 6) {
            System.out.print("Loop 2: " + y + " ");
            y--;
        }
        System.out.println();
    }
    public static void Mysterythree () {
        int z = 2;
        while (z<10) {
            System.out.print(z + " ");
            z *= 2;
        }
        System.out.println();
    }

}
