package Lesson09.Vehicle;

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle car = new Car("Toyota", 120, 5);
        Vehicle bike = new Bicycle("MB", 25, true);

        System.out.println(car);
        car.move();
        if (car instanceof Car) ((Car) car).honk();

        System.out.println();

        System.out.println(bike);
        bike.toString();
        bike.move();
        if (bike instanceof Bicycle) ((Bicycle) bike).ringBell();
    }
}
