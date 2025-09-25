package Lesson09.Vehicle;

class Bicycle extends Vehicle {
    private boolean hasBell;

    public Bicycle(String name, int speed, boolean hasBell) {
        super(name, speed);
        this.hasBell = hasBell;
    }

    @Override
    public String toString() {
        return "Bicycle: " + name + ", speed " + speed + " km/t, bell: " + (hasBell ? "Yes" : "No");
    }

    public void ringBell() {
        if (hasBell) {
            System.out.println(name + " rings: Ding Ding!");
        } else {
            System.out.println(name +  " has no bell");
        }
    }
}
