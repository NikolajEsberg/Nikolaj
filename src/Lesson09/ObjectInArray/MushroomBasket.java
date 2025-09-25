package Lesson09.ObjectInArray;

public class MushroomBasket {
    public static void main(String[] args) {
        Mushroom[] basket = new Mushroom[4];
        basket[0] = new Mushroom("Champignon", "Hvid");
        basket[1] = new Mushroom("Portobello", "Brun");
        basket[2] = new Mushroom("Østerhat", "Grå");
        basket[3] = new Mushroom("Shiitake", "Brun");

        System.out.println("All mushrooms in the basket:");
        for (Mushroom m : basket) {
            System.out.println(m);
        }
        System.out.println();

        Mushroom checkMushroom = new Mushroom("Østerhat", "Grå");
        boolean found = false;
        for (Mushroom m : basket) {
            if (m.equals(checkMushroom)) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Found!");
        } else {
            System.out.println("Not found");
        }
        System.out.println();

        System.out.println("Mushrooms with color Brun:");
        for (Mushroom m : basket) {
            if (m.getColor().equals("Brun")) {
                System.out.println(m);
            }
        }
    }
}
