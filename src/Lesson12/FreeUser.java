package Lesson12;

public class FreeUser extends User {

    public FreeUser(String username) {
        super(username);
    }

    @Override
    public boolean canAddSongs() {
        System.out.println();
        return false; // Kan ikke tilføje sange
    }

    @Override
    public boolean hasAds() {
        return true; // Har reklamer
    }

    @Override
    public boolean canDownload() {
        return false; // Kan ikke downloade
    }

    @Override
    public String toString() {
        return super.toString() + " (Free User med reklamer)";
    }
}
