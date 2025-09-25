package Lesson12;

public class PremiumUser extends User {

    public PremiumUser(String username) {
        super(username);
    }

    @Override
    public boolean canAddSongs() {
        return true; // Kan tilføje sange
    }

    @Override
    public boolean hasAds() {
        return false; // Ingen reklamer
    }

    @Override
    public boolean canDownload() {
        return true; // Kan downloade
    }

    @Override
    public String toString() {
        return super.toString() + " (Premium User uden reklamer)";
    }
}
