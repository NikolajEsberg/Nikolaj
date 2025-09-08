package Homework.Lesson03;

public class Tshirt {
    String color;
    String size;
    String print;
    int cost;



    public Tshirt(String color, String size, String print, int cost) {
        this.color = color;
        this.size = size;
        this.print = print;
        this.cost = cost;
    }

    public String getColor() {
        return color;
    }

    public String getPrint() {
        return print;
    }
    public int getCost() {
        return cost;
    }
    public String getSize() {
        return size;
    }

    public void print () {
        System.out.println(color + " " + size + " " + print + " " + cost + "kr" );
    }

}

