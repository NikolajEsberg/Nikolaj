package Lesson11.Exception;

import java.util.Scanner;

public class TestGarage {
    public static void main(String[] args) {
        Garage garage = new Garage();
        Scanner scanner = new Scanner(System.in);

        // Brugeren tilføjer en bil
        System.out.print("Enter car brand: ");
        String brand = scanner.nextLine();

        System.out.print("Enter car model: ");
        String model = scanner.nextLine();

        System.out.print("Enter fuel type (PETROL, DIESEL, ELECTRIC, HYBRID): ");
        String fuelInput = scanner.nextLine().toUpperCase();

        FuelType fuelType;
        try {
            fuelType = FuelType.valueOf(fuelInput);
            Car car = new Car(brand, model, fuelType);
            garage.addCar(car);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid fuel type! Car not added.");
        }

        // Tilføj en ekstra bil som default
        garage.addCar(new Car("Tesla", "Model 3", FuelType.ELECTRIC));

        // Vis biler
        garage.listCars();

        // Forsøg at fjerne bil via input
        garage.removeCarFromUserInput(scanner);

        // Luk scanner
        scanner.close();
    }
}
