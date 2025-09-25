package Lesson12;

import java.util.ArrayList;
import java.util.Scanner;

public class MusicPlayer {

    private static ArrayList<Sang> playlist = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static User currentUser;

    public static void main(String[] args) {
        System.out.println("Velkommen til Spotify!");

        vælgBruger();

        boolean kør = true;
        while (kør) {
            visMenu();
            System.out.print("Vælg: ");
            int valg = scanner.nextInt();
            scanner.nextLine(); // rydder ENTER

            switch (valg) {
                case 1 -> tilføjSang();
                case 2 -> fjernSang();
                case 3 -> visAlleSange();
                case 4 -> søgSang();
                case 5 -> redigerSang();
                case 6 -> afspilSang();
                case 7 -> fjernAlleSange();
                case 8 -> {
                    System.out.println("Farvel, " + currentUser.getUsername() + "!");
                    kør = false;
                }
                default -> System.out.println("Ugyldigt valg. Prøv igen.");
            }
        }

        scanner.close();
    }

    private static void vælgBruger() {
        System.out.print("Indtast dit brugernavn: ");
        String username = scanner.nextLine();

        System.out.print("Er du Premium-bruger? (ja/nej): ");
        String svar = scanner.nextLine().trim().toLowerCase();

        if (svar.equals("ja")) {
            currentUser = new PremiumUser(username);
        } else {
            currentUser = new FreeUser(username);
        }

        System.out.println("Logget ind som: " + currentUser);
    }

    private static void visMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Tilføj ny sang");
        System.out.println("2. Fjern en sang");
        System.out.println("3. Vis alle sange");
        System.out.println("4. Søg efter en sang");
        System.out.println("5. Rediger titel på en sang");
        System.out.println("6. Afspil en sang");
        System.out.println("7. Fjern alle sange fra playlisten");
        System.out.println("8. Afslut");
    }

    private static void tilføjSang() {
        if (!currentUser.canAddSongs()) {
            System.out.println("Kun Premium-brugere kan tilføje sange.");
            return;
        }

        System.out.print("Indtast sangtitel: ");
        String titel = scanner.nextLine();

        System.out.print("Indtast genre (ROCK, POP, JAZZ): ");
        String genreInput = scanner.nextLine().toUpperCase();

        try {
            Genre genre = Genre.valueOf(genreInput);
            Sang nySang = new Sang(titel, genre);
            playlist.add(nySang);
            System.out.println("Sang tilføjet: " + nySang);
        } catch (IllegalArgumentException e) {
            System.out.println("Ugyldig genre. Brug ROCK, POP eller JAZZ.");
        }
    }

    private static void fjernSang() {
        System.out.print("Indtast titlen på sangen der skal fjernes: ");
        String titel = scanner.nextLine();

        for (int i = 0; i < playlist.size(); i++) {
            if (playlist.get(i).getName().equalsIgnoreCase(titel)) {
                System.out.println("Sletning: " + playlist.get(i));
                playlist.remove(i);
                System.out.println("Sangen er fjernet.");
                return;
            }
        }

        System.out.println("Sangen blev ikke fundet.");
    }

    private static void visAlleSange() {
        if (playlist.isEmpty()) {
            System.out.println("Din Playliste er tom");
            return;
        }
        System.out.println("Dine sange: ");
        for (Sang sang : playlist) {
            System.out.println("- " + sang);
        }
    }
    private static void søgSang(){
        System.out.print("Indtast titel på sangen du ønsker at søge frem: ");
        String titel = scanner.nextLine();

        boolean fundet = false;
        for (Sang sang : playlist) {
            if (sang.getName().equalsIgnoreCase(titel)) {
                System.out.println("Din sang er fundet: " + titel);
                fundet = true;
                break;
            }
        }
        if (!fundet) {
            System.out.println("Din sang blev ikke fundet");
        }
    }

    private static void redigerSang() {
        System.out.print("Indtast titlen på den sang du ønsker at redigere: ");
        String gammelTitel = scanner.nextLine();

        for (Sang sang : playlist) {
            if (sang.getName().equalsIgnoreCase(gammelTitel)){
                System.out.print("Indtast den nye titel: ");
                String nyTitel = scanner.nextLine();
                sang.setName(nyTitel);
                System.out.println("Sangen er opdateret: " + sang);
                return;
            }
        }
        System.out.println("Sangen blev ikke fundet");
    }
    private static void afspilSang() {
        if  (playlist.isEmpty()) {
            System.out.println("Der er ingen sange at afspille");
            return;
        }
        System.out.print("Indtast titlen på sangen du ønsker at afspille: ");
        String title = scanner.nextLine();

        for (Sang sang : playlist) {
            if (sang.getName().equalsIgnoreCase(title)){
                if(currentUser.hasAds()) {
                    System.out.println("!REKLAME! Opgrader til premium ofr at undgå");
                }
                System.out.println("Afspiller: " + sang);
                return;
            }
        }

        System.out.println("Sangen blev ikke fundet");
    }

    private static void fjernAlleSange() {
        if (playlist.isEmpty()) {
            System.out.println("Din playliste er tom");
        } else {
            playlist.clear();
            System.out.println("Alle sange fra din playliste er blevet fjernet");
        }
    }

}