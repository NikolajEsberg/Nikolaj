package Lesson11.ArrayList.Vandpolo;

import java.util.ArrayList;

public class VandpoloArrayList {
    public static void main(String[] args) {
        ArrayList<Spiller> hold = new ArrayList<>();

        hold.add(new Spiller("Anna", "Angriber"));
        hold.add(new Spiller("Emil", "Målmand"));
        hold.add(new Spiller("Sofia", "Forsvar"));

        hold.get(0).scoreMål();
        hold.get(2).scoreMål();
        hold.get(2).scoreMål();

        System.out.println("Resultat i vandpolo: ");
        for (Spiller s : hold) {
            System.out.println(s);
        }
    }
}
