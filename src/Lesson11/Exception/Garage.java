package Lesson11.Exception;

import java.util.ArrayList;
import java.util.Scanner;

class Garage {
    private ArrayList<Car> cars = new ArrayList<>();

    public void addCar(Car car) {
        cars.add(car);
    }

    public void listCars() {
        System.out.println("Cars in the garage:");
        for (int i = 0; i < cars.size(); i++) {
            System.out.println(i + ": " + cars.get(i).getInfo());
        }
    }

    // Ny metode til opgave 1
    public void removeCarFromUserInput(Scanner scanner) {
        System.out.print("Enter index of car to remove: ");
        try {
            String input = scanner.nextLine();
            int index = Integer.parseInt(input);
            Car removed = cars.remove(index);
            System.out.println("Removed: " + removed.getInfo());
        } catch (NumberFormatException e) {
            System.out.println("Error: You must enter a number.");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: No car at that index.");
        }
    }
}
