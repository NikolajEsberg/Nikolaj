package Lesson02.Constructors;

public class Circle01 {
    private double radius;

    public Circle01(double radius) {
        this.radius = radius;
    }

    public double beregnAreal() {
        return Math.PI * radius * radius;
    }

}
