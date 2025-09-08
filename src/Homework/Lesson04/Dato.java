package Homework.Lesson04;

public class Dato {
    String month;
    int year;
    int date;
    boolean isamerican;
//Konstruktør
    public Dato(String month, int year, int date, boolean isamerican) {
        this.month = month;
        this.year = year;
        this.date = date;
        this.isamerican = isamerican;
    }

    public void printdato () {
        if (!isamerican) {
            System.out.println(this.date + this.month + this.year);
        } else {
        System.out.println(this.month + this.date + this.year);

    }

}
}
