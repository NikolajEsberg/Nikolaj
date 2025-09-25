package Lesson08.Array;

public class AlienBase {
    private int[] locationCells;
    private int numbOfHits = 0;

    public void setLocation(int[] location) {
        this.locationCells = location;
    }

    public boolean checkHit(int guess) {
        for (int i = 0; i < locationCells.length; i++) {
            if (locationCells[i] == guess) {
                locationCells[i] = -1; // marker som ramt
                numbOfHits++;
                return true;
            }
        }
        return false;
    }

    public boolean isDestroyed() {
        return numbOfHits >= locationCells.length;
    }
}