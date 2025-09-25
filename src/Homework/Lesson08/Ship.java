package Homework.Lesson08;

public class Ship {
    private int[] locationCells;  // Skibets placering
    private int numOfHits = 0;    // Antal hits

    // Sætter placering af skibet (3 celler)
    public void setLocation(int[] location) {
        this.locationCells = location;
    }

    // Tjekker om et gæt rammer skibet
    public boolean checkHit(int guess) {
        for (int i = 0; i < locationCells.length; i++) {
            if (locationCells[i] == guess) {
                locationCells[i] = -1; // Marker som ramt
                numOfHits++;
                return true;
            }
        }
        return false;
    }

    // Returnerer om skibet er sunket (3 hits)
    public boolean isSunk() {
        return numOfHits >= locationCells.length;
    }
}