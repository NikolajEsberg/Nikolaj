package Lesson02.Constructors;

public class Circle02  {
    public static void main(String[] args) {
        OpretCirkler();
    }
    public static void OpretCirkler() {
        Circle01 c1 = new Circle01(5);
        UdskrivArealer(c1);
        Circle01 c2 = new Circle01(10);
        UdskrivArealer(c2);
    }
    public static void UdskrivArealer(Circle01 c1) {
        System.out.println("Arealet af cirklen er " + c1.beregnAreal());
    }
    public static void circleAreal(){}


}
