package Lesson09.MusicInstrument;

public class Piano extends Instrument {
    private int keys;

    public Piano(String name, int keys, String brand) {
        super(name, "Tangenter", brand);
        this.keys = keys;
    }

    @Override
    public String toString() {
        return "Piano: " + getName() + ", keys: " + keys + ", brand: " + getBrand();
    }

    @Override
    public void show() {
        System.out.println(toString());
    }

    public void pressKeys() {
        System.out.println(getName() + " spilles: Pling Plong!");
    }
}
