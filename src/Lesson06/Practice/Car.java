package Lesson06.Practice;

public class Car {
    private String brand;
    private String model;
    private int year;
    private double price;
    private boolean isAvailable;

    public Car(String brand, String model, int year, double price, boolean isAvailable) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.price = price;
        this.isAvailable = true;
    }
    public Car(String brand, String model) {
        this(brand, model, 0, 0.0, false);
    }
    public String getBrand() { return this.brand;}
    public String getModel() { return this.model;}
    public int getYear() { return this.year;}
    public double getPrice() { return this.price;}
    public boolean isAvailable() { return this.isAvailable;}

    public void setBrand(String brand) { this.brand = brand;}
    public void setModel(String model) { this.model = model; }
    public void setYear(int year) { this.year = year; }
    public void setPrice(double price) { this.price = price; }
    public void setAvailable(boolean available) { this.isAvailable = available; }

    @Override
    public String toString() {
        return "Car{" +
                "Brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", year='" + year + '\'' +
                ", price='" + price + '\'' +
                ", isAvailable='" + isAvailable + '\'' +
                '}';

    }
}
