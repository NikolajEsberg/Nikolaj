package Lesson02.Constructors;

public class Circle03 {
    public static void main(String[] args) {
        circlearealer();
    }

    public static void circlearealer()
    {
        Circle01 c1 = new Circle01(5);
        Circle01 c2 = new Circle01(10);

        double areal1 = c1.beregnAreal();
        double areal2 = c2.beregnAreal();

        System.out.println("Areal af cirkel 1: " + areal1);
        if (areal1 > 100) {
            System.out.println("Cirklen er stor");
        } else {
            System.out.println("Cirklen lille");

        }
        System.out.print("Areal af cirkel 2: " + areal2);
        if(areal2 > 100) {
            System.out.println(" Cirklen er stor ");
        } else {
            System.out.println("Cirklen lille");
        }

    }
}
