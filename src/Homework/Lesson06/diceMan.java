package Homework.Lesson06;

import java.util.Random;

public class diceMan {
    private int numberOfActivities;


    public diceMan() {
         this.numberOfActivities = numberOfActivities;
    }

    public void roll() {
        Random rand = new Random();
        int roll = 0;
        roll = rand.nextInt(6) + 1;
        if (roll == 1) {
            System.out.println("Dice man you rolled a " + roll + " Eat breakfeast");
        } else if (roll == 2) {
            System.out.println("Dice man you rolled a " + roll + " Study something boring");
        } else if (roll == 3) {
            System.out.println("Dice man you rolled a " + roll + " Go swimming");
        } else if (roll == 4) {
            System.out.println("Dice man you rolled a " + roll + " Go fishing");
        } else if (roll == 5) {
            System.out.println("Dice man you rolled a " + roll + " Call his mom");
        } else if (roll == 6) {
            System.out.println("Dice man you rolled a " + roll + " Go back to bed");
        }
    }
}    
