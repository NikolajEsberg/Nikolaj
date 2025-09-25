package Lesson11.ArrayList.Vandpolo;

import java.util.ArrayList;
import java.util.Scanner;

public class VandpoloUdvidet {

    private static ArrayList<Spiller> holdBlå = new ArrayList<>();
    private static ArrayList<Spiller> holdRød = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Velkommen til Vandpolo!");

        boolean kør = true;
        while (kør) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Tilføj spiller til Blå hold");
            System.out.println("2. Tilføj spiller til Rød hold");
            System.out.println("3. Vis topscorer");
            System.out.println("4. Vis stilling");
            System.out.println("5. Fjern spiller");
            System.out.println("6. Søg efter spiller");
            System.out.println("7. Score mål (test)");
            System.out.println("8. Vis alle spillere");
            System.out.println("9. Afslut");

            System.out.print("Vælg: ");
            int valg = scanner.nextInt();
            scanner.nextLine(); // Ryd scanner buffer

            switch (valg) {
                case 1 -> tilføjSpiller(holdBlå, "Blå");
                case 2 -> tilføjSpiller(holdRød, "Rød");
                case 3 -> visTopscorer();
                case 4 -> visStilling();
                case 5 -> fjernSpiller();
                case 6 -> søgSpiller();
                case 7 -> scoreMålTest();
                case 8 -> visAlleSpillere();
                case 9 -> kør = false;
                default -> System.out.println("Ugyldigt valg.");
            }
        }

        System.out.println("Program afsluttet.");
    }

    private static void tilføjSpiller(ArrayList<Spiller> hold, String holdNavn) {
        System.out.print("Indtast spillerens navn: ");
        String navn = scanner.nextLine();
        System.out.print("Indtast spillerens rolle (fx Angriber/Målmand): ");
        String rolle = scanner.nextLine();

        hold.add(new Spiller(navn, rolle));
        System.out.println("Spiller tilføjet til " + holdNavn + " holdet.");
    }

    private static void visTopscorer() {
        Spiller topscorer = null;
        ArrayList<Spiller> alle = new ArrayList<>();
        alle.addAll(holdBlå);
        alle.addAll(holdRød);

        for (Spiller s : alle) {
            if (topscorer == null || s.getMål() > topscorer.getMål()) {
                topscorer = s;
            }
        }

        if (topscorer != null) {
            System.out.println("Topscorer: " + topscorer);
        } else {
            System.out.println("Ingen spillere er registreret endnu.");
        }
    }

    private static void visStilling() {
        int blåMål = 0;
        int rødMål = 0;

        for (Spiller s : holdBlå) {
            blåMål += s.getMål();
        }
        for (Spiller s : holdRød) {
            rødMål += s.getMål();
        }

        System.out.println("Stilling: Blå " + blåMål + " - Rød " + rødMål);
    }

    private static void fjernSpiller() {
        System.out.print("Indtast navnet på spilleren der skal fjernes: ");
        String navn = scanner.nextLine();

        if (fjernFraHold(holdBlå, navn) || fjernFraHold(holdRød, navn)) {
            System.out.println("Spiller fjernet.");
        } else {
            System.out.println("Spiller ikke fundet.");
        }
    }

    private static boolean fjernFraHold(ArrayList<Spiller> hold, String navn) {
        for (int i = 0; i < hold.size(); i++) {
            if (hold.get(i).getNavn().equalsIgnoreCase(navn)) {
                hold.remove(i);
                return true;
            }
        }
        return false;
    }

    private static void søgSpiller() {
        System.out.print("Indtast navnet på spilleren: ");
        String navn = scanner.nextLine();
        Spiller fundet = findSpiller(navn);
        if (fundet != null) {
            System.out.println("Fundet: " + fundet);
        } else {
            System.out.println("Spiller ikke fundet.");
        }
    }

    private static Spiller findSpiller(String navn) {
        for (Spiller s : holdBlå) {
            if (s.getNavn().equalsIgnoreCase(navn)) return s;
        }
        for (Spiller s : holdRød) {
            if (s.getNavn().equalsIgnoreCase(navn)) return s;
        }
        return null;
    }

    private static void scoreMålTest() {
        System.out.print("Indtast navn på spiller der scorer mål: ");
        String navn = scanner.nextLine();
        Spiller spiller = findSpiller(navn);
        if (spiller != null) {
            spiller.scoreMål();
            System.out.println(navn + " har nu scoret " + spiller.getMål() + " mål.");
        } else {
            System.out.println("Spiller ikke fundet.");
        }
    }

    private static void visAlleSpillere() {
        System.out.println("\n--- Blå hold ---");
        for (Spiller s : holdBlå) {
            System.out.println(s);
        }
        System.out.println("--- Rød hold ---");
        for (Spiller s : holdRød) {
            System.out.println(s);
        }
    }
}
