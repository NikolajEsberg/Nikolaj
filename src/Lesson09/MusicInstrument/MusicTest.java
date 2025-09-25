package Lesson09.MusicInstrument;

public class MusicTest {
    public static void main(String[] args) {
        test();
    }

    public static void test() {
        Instrument guitar = new Guitar("Fender Stratocaster", 6, "Fender");
        Instrument drum = new Drum("Yamaha Drumkit", true, "Yamaha");
        Instrument piano = new Piano("Yamaha Grand", 88, "Yamaha");

        // Guitar
        guitar.show();
        guitar.play();
        guitar.tune();
        if (guitar instanceof Guitar) ((Guitar) guitar).strum();

        System.out.println();

        // Drum
        drum.show();
        drum.play();
        drum.tune();
        if (drum instanceof Drum) ((Drum) drum).hit();

        System.out.println();

        // Piano
        piano.show();
        piano.play();
        piano.tune();
        if (piano instanceof Piano) ((Piano) piano).pressKeys();
    }
}
