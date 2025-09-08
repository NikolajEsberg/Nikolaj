package Lesson03.Constructor;

public class RektangelTest01 {
    public static void main(String[] args) {
        OpretRektangel();
    }

    public static void OpretRektangel() {
    Rektangel01 r1 = new Rektangel01(5,5);
    udskrivInfo(r1);
    Rektangel01 r2 = new Rektangel01(10,7);
    udskrivInfo(r2);

    }

    public static void udskrivInfo (Rektangel01 r1) {
        System.out.println("Hej, arealet er: " + r1.beregnArea() + " omkredsen er:" + r1.beregnOmkreds());
    }

}