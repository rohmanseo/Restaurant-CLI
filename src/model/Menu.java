package model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Menu {
    private ArrayList<MenuItem> items = new ArrayList<>();
    private ArrayList<MenuItem> discounts = new ArrayList<>();

    private static Menu instance;
    private Menu() {}

    public static Menu getInstance() {
        if (instance == null) {
            instance = new Menu();
        }
        return instance;
    }

    public void addItem(MenuItem item) {
        items.add(item);
    }

    public void addDiscount(MenuItem item) {
        discounts.add(item);
    }

    public MenuItem getItem(int index) throws IndexOutOfBoundsException {
        if (index < 0 || index >= items.size()) {
            throw new IndexOutOfBoundsException("Menu item does not exist.");
        }
        return items.get(index);
    }

    public void showMenu() {
        System.out.println("\n===== RESTAURANT MENU =====");
        if (items.isEmpty()) {
            System.out.println("No menu items available.");
            return;
        }
        for (int i = 0; i < items.size(); i++) {
            System.out.print(i + ". ");
            items.get(i).displayMenu();
        }
    }

    public ArrayList<Discount> getAllDiscounts() {
        ArrayList<Discount> list = new ArrayList<>();
        for (MenuItem item : discounts) {
            if (item instanceof Discount) {
                list.add((Discount) item);
            }
        }
        return list;
    }

    public int size() { return items.size(); }

    // Save menu to file
    public void saveToFile(String filename) throws IOException {
        FileWriter fw = new FileWriter(filename);
        for (MenuItem item : items) {
            fw.write(item.serialize() + "\n");
        }
        fw.close();
    }

    // Load menu from file
    public void loadFromFile(String filename) throws IOException {
        items.clear();
        BufferedReader br = new BufferedReader(new FileReader(filename));
        String line;

        while ((line = br.readLine()) != null) {
            String[] data = line.split("\\|");

            switch (data[0]) {
                case "FOOD":
                    addItem(new Food(data[1], Double.parseDouble(data[2]), data[3]));
                    break;
                case "DRINK":
                    addItem(new Drink(data[1], Double.parseDouble(data[2]), data[3]));
                    break;
                case "DISCOUNT":
                    addDiscount(new Discount(
                            data[1],
                            Double.parseDouble(data[2]),
                            data[3]
                    ));
                    break;
            }
        }
        br.close();
    }
}
