package Homework.Lesson09;

import java.util.Scanner;

// Denne klasse repræsenterer en spiller i spillet.
// Spilleren har et navn og kan afgive et gæt (input fra tastatur).
class Player {
    private final String name;
    private final Scanner scanner;

    // Konstruktør til at oprette en spiller med navn og scanner
    public Player(String name, Scanner scanner) {
        this.name = name;
        this.scanner = scanner;
    }

    // Hent spillerens navn
    public String getName() {
        return name;
    }

    // Spilleren laver et gæt
    public int makeGuess() {
        System.out.print(name + " skriv dit gæt: ");
        while (true) {
            try {
                // læs input fra tastatur og konverter til heltal
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                // hvis brugeren skrev noget forkert (fx bogstaver)
                System.out.print("Ugyldigt input. Prøv igen: ");
            }
        }
    }
}