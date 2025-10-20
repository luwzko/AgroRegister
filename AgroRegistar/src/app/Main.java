package app;

import java.util.Objects;
import java.util.Scanner;
import entities.Item;

public class Main {
    public static Item findMaxPrice(Item[] items) {
        Item max = items[0];
        for (int i = 1; i < items.length; i++) {
            if (items[i].getPrice() > max.getPrice()) {
                max = items[i];
            }
        }
        return max;
    }

    public static Item findMinPrice(Item[] items) {
        Item min = items[0];
        for (int i = 1; i < items.length; i++) {
            if (items[i].getPrice() < min.getPrice()) {
                min = items[i];
            }
        }
        return min;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Item[] arr = new Item[5];
        // Unos u polje 5 objekata klase Item
        for (int i = 0; i < 5; i++) {
            System.out.println("Unesite naziv proizvoda: ");
            String name = sc.nextLine();

            System.out.println("Unesite cijenu proizvoda: ");
            double price = sc.nextDouble();
            sc.nextLine();

            arr[i] = new Item(name, price);
        }
        // Pretraga kroz polje ovisno o imenu ili cijeni
        System.out.println("Zelite li pretraziti ime ili cijenu (i/c):");
        String choice = sc.nextLine();

        String name_query = "";
        double price_query = 0.0d;

        if (Objects.equals(choice, "i")) {
            System.out.println("Koje ime zelite pretraziti: ");
            name_query = sc.nextLine();
        }
        else if (Objects.equals(choice, "c")) {
            System.out.println("Koju cijenu zelite pretraziti: ");
            price_query = sc.nextDouble();
            sc.nextLine();
        } else {
            System.out.println("Krivi odabir, izaberite ime ili cijenu (i/c)!");
        }

        System.out.println("Pretraga for petljom.");
        for (int i = 0; i < 5; i++) {
            Item curr = arr[i];
            if (Objects.equals(curr.getName(), name_query) || curr.getPrice() == price_query) {
                System.out.println("Proizvod pronaden: ");
                System.out.println("Ime: " + curr.getName());
                System.out.println("Cijena: " + curr.getPrice());
            }
        }

        System.out.println();

        System.out.println("Pretraga while petljom.");
        int j = 0;
        while (!(Objects.equals(arr[j].getName(), name_query) || arr[j].getPrice() == price_query)) {
            j++;
        }
        System.out.println("Proizvod pronaden: ");
        System.out.println("Ime: " + arr[j].getName());
        System.out.println("Cijena: " + arr[j].getPrice());

        System.out.println();

        System.out.println("Pretraga do-while petljom.");
        int k = -1;
        do {
            k++;
        } while (!(Objects.equals(arr[k].getName(), name_query) || arr[k].getPrice() == price_query));
        System.out.println("Proizvod pronaden: ");
        System.out.println("Ime: " + arr[k].getName());
        System.out.println("Cijena: " + arr[k].getPrice());

        System.out.println();

        // Pretraga za minimalnu i maksimalnu cijenu.
        Item minimalna_cijena = findMinPrice(arr);
        System.out.println("Proizvod sa najmanjom cijenom: ");
        System.out.println("Ime: " + minimalna_cijena.getName());
        System.out.println("Cijena: " + minimalna_cijena.getPrice());

        System.out.println();

        Item maximalna_cijena = findMaxPrice(arr);
        System.out.println("Proizvod sa najvisom cijenom: ");
        System.out.println("Ime: " + maximalna_cijena.getName());
        System.out.println("Cijena: " + maximalna_cijena.getPrice());

    }
}