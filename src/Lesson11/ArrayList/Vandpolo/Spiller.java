package Lesson11.ArrayList.Vandpolo;

public class    Spiller {
    private String navn;
    private int mål;
    private String rolle;

    public Spiller(String navn, String rolle) {
        this.navn = navn;
        this.rolle = rolle;
        this.mål = 0;
    }

    public Spiller(String navn) {
        this(navn, "Ukendt"); // Ekstra konstruktør, hvis rolle ikke er angivet
    }

    public void scoreMål() {
        mål++;
    }

    public String getNavn() {
        return navn;
    }

    public String getRolle() {
        return rolle;
    }

    public int getMål() {
        return mål;
    }

    @Override
    public String toString() {
        return navn + " (" + rolle + ") - Mål: " + mål;
    }
}
