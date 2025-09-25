package Homework.Lesson08;

import java.util.Random;

public class BattleshipGame {
    public static void main(String[] args) {
        int numGuesses = 0;
        boolean isAlive = true;

        // Opret objekter
        Ship ship = new Ship();
        GameHelper helper = new GameHelper();

        // Placer skib på 3 sammenhængende felter (0-6)
        Random rand = new Random();
        int startPos = rand.nextInt(4); // 0, 1, 2, 3 — så vi får max {4,5,6}
        int[] shipLocation = {startPos, startPos + 1, startPos + 2};
        ship.setLocation(shipLocation);

        // System.out.println("DEBUG: Skibet er på " + Arrays.toString(shipLocation));

        System.out.println("Velkommen til Battleship!");
        System.out.println("Der er et fjendtligt skib skjult på havet (position 0–6).");
        System.out.println("Sænk det ved at gætte én position ad gangen.");

        // Spil-loop
        while (!ship.isSunk()) {
            String input = helper.getUserInput("Indtast en position (0–6):");

            int guess;
            try {
                guess = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Ugyldigt input. Skriv et tal mellem 0 og 6.");
                continue;
            }

            if (guess < 0 || guess > 6) {
                System.out.println("Ugyldig position. Brug kun 0–6.");
                continue;
            }

            numGuesses++;

            boolean hit = ship.checkHit(guess);
            if (hit) {
                System.out.println("Hit!");
            } else {
                System.out.println("Miss!");
            }
        }

        System.out.println("Du har sænket fjendens skib!");
        System.out.println("Det tog dig " + numGuesses + " skud.");
    }
}