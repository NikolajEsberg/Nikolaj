package Lesson08.Array;

import java.util.Random;
import java.util.Arrays;

public class AlienHuntGame {
    public static void main(String[] args) {
        int numGuesses = 0;

        AlienBase base = new AlienBase();
        GameHelper gameHelper = new GameHelper();

        Random rand = new Random();
        int startPos = rand.nextInt(7); // max start er 7, så vi undgår 10
        int[] baseLocation = {startPos, startPos + 1, startPos + 2};
        base.setLocation(baseLocation);

        // Debugging
        System.out.println("DEBUG: Base er på: " + Arrays.toString(baseLocation));

        System.out.println("Velkommen til Alienbase!");
        System.out.println("Der er et fjendtligt base skjult i universet (position 0–9).");
        System.out.println("Ødelæg det ved at gætte én position ad gangen.");

        while (!base.isDestroyed()) {
            String input = gameHelper.getUserInput("Indtast en position 0 - 9:");
            int guess;

            try {
                guess = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Ugyldig input, skriv et tal mellem 0 - 9.");
                continue;
            }

            if (guess < 0 || guess > 9) {
                System.out.println("Ugyldig input, skriv et tal mellem 0 - 9.");
                continue;
            }

            numGuesses++;

            boolean hit = base.checkHit(guess);
            if (hit) {
                System.out.println("Truffet!");
            } else {
                System.out.println("Forbi!");
            }
        }

        System.out.println("Du har ødelagt fjendens base!");
        System.out.println("Det tog dig " + numGuesses + " skud.");
    }
}