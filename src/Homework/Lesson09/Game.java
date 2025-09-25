package Homework.Lesson09;

import java.util.Random;

// Denne klasse indeholder selve spillets logik.
// Den holder styr på det hemmelige tal, og hvor mange forsøg spilleren har brugt.
class Game {
    private final int secretNumber;
    private int attempts = 0;

    // Konstruktør: spillet vælger et tilfældigt tal mellem 1 og maxNumber
    public Game(int maxNumber) {
        Random rnd = new Random();
        this.secretNumber = rnd.nextInt(maxNumber) + 1; // hemmeligt tal mellem 1 og maxNumber
    }

    // Tjekker spillerens gæt mod det hemmelige tal
    // Returnerer true hvis gættet er korrekt, ellers false
    public boolean checkGuess(int guess) {
        attempts++;
        if (guess == secretNumber) {
            // Spilleren har gættet rigtigt
            System.out.println("Korrekt! 🎯 Du gættede tallet på " + attempts + " forsøg.");
            return true;
        } else if (guess < secretNumber) {
            System.out.println("For lavt! 🔽");
        } else {
            System.out.println("For højt! 🔼");
        }
        return false;
    }
}