package Lesson09.Vehicle;

class Car extends Vehicle {
    private int seats;

    public Car(String name, int speed, int seats) {
        super(name, speed);
        this.seats = seats;
    }

    @Override
    public String toString() {
        return "Car " + name + " speed " + speed + " seats " + seats;
    }

    public void honk() {
        System.out.println(name + "says: beep beep!");
    }
}
