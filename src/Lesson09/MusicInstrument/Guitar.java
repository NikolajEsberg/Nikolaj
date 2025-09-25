package Lesson09.MusicInstrument;

public class Guitar extends Instrument {
    private int strings;

    public Guitar(String name, int strings, String brand) {
        super(name, "Strenge", brand);
        this.strings = strings;
    }

    @Override
    public String toString() {
        return "Guitar: " + getName() + ", strings: " + strings + ", brand: " + getBrand();
    }

    @Override
    public void show() {
        System.out.println(toString());
    }

    public void strum() {
        System.out.println(getName() + " bliver strummet: Strum Strum!");
    }
}
