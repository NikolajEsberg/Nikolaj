package Lesson09.Vehicle;

class Vehicle {
    protected String name;
    protected int speed;

    public Vehicle(String name, int speed) {
        this.name = name;
        this.speed = speed;
    }

    @Override
    public String toString() {
        return "Vehicle: " + name + " Speed: " + speed + " km/t";
    }

    public void move() {
        System.out.println(name + " is moving at " + speed + " km/t");
    }
}
