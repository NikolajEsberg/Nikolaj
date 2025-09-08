package Lesson03.Constructor;

public class RektangelTest02 {
    public static void main(String[] args) {
    RektangelOmkreds();
    }

    public static void RektangelOmkreds()
    {
        Rektangel01 r1 = new Rektangel01(5,5);
        Rektangel01 r2 = new Rektangel01(10,7);

        double omkred1 = r1.beregnOmkreds();
        double omkred2 = r2.beregnOmkreds();

        System.out.println("Omkreds af rekstangel 1: " + omkred1);
        if (omkred1 > 20) {
            System.out.println("Rektangel 1 er stor");
        } else  {
            System.out.println("Rektangel 1 er lille");
        }

        System.out.println("Omkreds af rekstangel 2: " + omkred2);
        if (omkred2 > 20) {
            System.out.println("Rektangel 2 er stor");
        } else  {
            System.out.println("Rektangel 2 er lille");
        }


    }
}
