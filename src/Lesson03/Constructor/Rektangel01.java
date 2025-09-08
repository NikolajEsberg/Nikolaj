package Lesson03.Constructor;

public class Rektangel01 {
    private double lenght;
    private double widht;

    public Rektangel01(double lenght, double widht) {
        this.lenght = lenght;
        this.widht = widht;
    }
    public double beregnOmkreds () {
            // 2 * "L" * "B"
            return 2 * lenght + 2 * widht;
    }
    public double beregnArea () {
        return widht * lenght;
    }

}
