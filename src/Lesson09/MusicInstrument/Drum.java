package Lesson09.MusicInstrument;

public class Drum extends Instrument {
    private boolean hasCymbal;

    public Drum(String name, boolean hasCymbal, String brand) {
        super(name, "Slag", brand);
        this.hasCymbal = hasCymbal;
    }

    @Override
    public String toString() {
        return "Drum: " + getName() + ", cymbal: " + (hasCymbal ? "Yes" : "No") + ", brand: " + getBrand();
    }

    @Override
    public void show() {
        System.out.println(toString());
    }

    public void hit() {
        System.out.println(getName() + " bliver slået: Boom Boom!");
    }
}
