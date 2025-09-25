package Lesson11.Enum.HarryPotter;

import java.util.ArrayList;

public class HogwartsArrayList {
    public static void main(String[] args) {
        ArrayList<Elev> elever = new ArrayList<>();

        elever.add(new Elev("Harry", Hus.GRYFFINDOR, Fag.FORSVAR_MOD_MØRKE_KUNSTER));
        elever.add(new Elev("Hermione", Hus.GRYFFINDOR, Fag.FORTRYLLELSER));
        elever.add(new Elev("Draco", Hus.SLYTHERIN, Fag.ELIXIR));
        elever.add(new Elev("Luna", Hus.RAVENCLAW, Fag.ASTROLOGI));
        elever.add(new Elev("Cedric", Hus.HUFFLEPUFF, Fag.FORSVAR_MOD_MØRKE_KUNSTER));

        System.out.println("Elever på Hogwarts i Gryffindor:");
        for (Elev e : elever) {
            if (e.getHus() == Hus.GRYFFINDOR) {
                System.out.println(e.getNavn());
            }
        }

        System.out.println();
        visEleverMedFavoritFag(elever, Fag.FORSVAR_MOD_MØRKE_KUNSTER);
    }

    public static void visEleverMedFavoritFag(ArrayList<Elev> elever, Fag fag) {
        System.out.println("Elever med favoritfag: " + fag);
        for (Elev e : elever) {
            if (e.getFavoritFag() == fag) {
                System.out.println(e);
            }
        }
    }
}
