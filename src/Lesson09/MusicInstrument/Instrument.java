package Lesson09.MusicInstrument;

public class Instrument {
    private String name;
    private String type;
    private String brand;

    public Instrument(String name, String type, String brand) {
        this.name = name;
        this.type = type;
        this.brand = brand;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getBrand() {
        return brand;
    }

    public void play() {
        System.out.println(name + " spilles...");
    }

    public void tune() {
        System.out.println("Instrumentet tunes...");
    }

    public void show() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Instrument: " + name + ", type: " + type + ", brand: " + brand;
    }
}
