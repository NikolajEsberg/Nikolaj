package Lesson04.Operators;

public class Grade {
    private int score;

    public Grade(int score) {
        this.score = score;
    }

    public String getGrade() {
        if (score >= 90) {
            return "A";
        } else if (score >= 75) {
            return "B";
        } else if (score >= 50) {
            return "C";
        } else {
            return "Failed";
        }
    }
    public int getScore() {
        return score;
    }

}
