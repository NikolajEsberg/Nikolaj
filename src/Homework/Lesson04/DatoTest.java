package Homework.Lesson04;

public class DatoTest {
    public static void main(String[] args) {
        AmerikanskDato();
    }

    public static void AmerikanskDato() {
        Dato d1 = new Dato("Juni", 2003, 11, true);
        Dato d2 = new Dato("Juni", 2003, 11, false);
        Dato d3 = new Dato("Marts", 2003, 05, true);
        Dato d4 = new Dato("Marts", 2003, 05, false);

        d2.printdato();
        d1.printdato();
        d3.printdato();
        d4.printdato();
    }
}
