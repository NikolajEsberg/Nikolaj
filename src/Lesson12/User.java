package Lesson12;

public abstract class User {
    protected String username;

    public User(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    // Kan brugeren tilføje sange?
    public abstract boolean canAddSongs();

    // Får brugeren reklamer?
    public abstract boolean hasAds();

    // Kan brugeren downloade?
    public abstract boolean canDownload();

    @Override
    public String toString() {
        return "Bruger: " + username;
    }
}
