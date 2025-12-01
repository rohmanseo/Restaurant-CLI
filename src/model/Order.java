package model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.UUID;

public class Order {
    private ArrayList<MenuItem> orderedItems = new ArrayList<>();
    private Menu menu = Menu.getInstance();

    public void addItem(MenuItem item) {
        orderedItems.add(item);
    }

    public double calculateTotal(Menu menu) {
        double total = 0;

        ArrayList<Discount> discounts = menu.getAllDiscounts();

        for (MenuItem item : orderedItems) {
            double finalPrice = item.getPrice();

            for (Discount d : discounts) {
                if (d.getCategory().equalsIgnoreCase(item.getCategory()) ||
                        d.getCategory().equalsIgnoreCase("ALL")) {

                    finalPrice -= finalPrice * d.getDiscountPercent();
                }
            }

            total += finalPrice;
        }

        return total;
    }

    public void printReceipt() {
        System.out.println("\n===== CUSTOMER RECEIPT =====");

        ArrayList<Discount> discounts = menu.getAllDiscounts();

        for (MenuItem item : orderedItems) {

            double original = item.getPrice();
            double finalPrice = original;

            for (Discount d : discounts) {
                if (d.getCategory().equalsIgnoreCase(item.getCategory()) ||
                        d.getCategory().equalsIgnoreCase("ALL")) {

                    finalPrice -= finalPrice * d.getDiscountPercent();
                }
            }

            System.out.printf("- %-20s Rp %,d Discounted to Rp %,d\n",
                    item.getName(), (int) original, (int) finalPrice
            );
        }

        System.out.println("---------------------------------");
        System.out.printf("TOTAL : Rp %,d\n", (int) calculateTotal(menu));
    }

    public void saveReceipt() throws IOException {
        Menu menu = Menu.getInstance();
        String uuid = UUID.randomUUID().toString();
        String filename = "receipt-" + uuid + ".txt";

        FileWriter fw = new FileWriter(filename);

        fw.write("=== RECEIPT ===\n");
        fw.write("RECEIPT_ID:" + uuid + "\n");
        fw.write("ITEM_COUNT:" + orderedItems.size() + "\n\n");

        ArrayList<Discount> discounts = menu.getAllDiscounts();

        for (MenuItem item : orderedItems) {

            double original = item.getPrice();
            double finalPrice = original;

            for (Discount d : discounts) {
                if (d.getCategory().equalsIgnoreCase(item.getCategory()) ||
                        d.getCategory().equalsIgnoreCase("ALL")) {
                    finalPrice -= finalPrice * d.getDiscountPercent();
                }
            }

            fw.write("ITEM:\n");
            fw.write("NAME:" + item.getName() + "\n");
            fw.write("CATEGORY:" + item.getCategory() + "\n");
            fw.write("ORIGINAL:" + original + "\n");
            fw.write("FINAL:" + finalPrice + "\n\n");
        }

        fw.write("TOTAL:" + calculateTotal(menu) + "\n");
        fw.write("=========\n");

        fw.close();
        System.out.println("saved: " + filename);
    }

    public static Order loadReceipt(String filename) throws IOException {

        Order order = new Order();

        BufferedReader br = new BufferedReader(new FileReader(filename));
        String line;
        String name = "", category = "";
        double original = 0, finalPrice = 0;

        while ((line = br.readLine()) != null) {

            if (line.startsWith("NAME:")) {
                name = line.substring(5).trim();
            }
            else if (line.startsWith("CATEGORY:")) {
                category = line.substring(9).trim();
            }
            else if (line.startsWith("ORIGINAL:")) {
                original = Double.parseDouble(line.substring(9).trim());
            }
            else if (line.startsWith("FINAL:")) {
                finalPrice = Double.parseDouble(line.substring(6).trim());

                MenuItem loadedItem = new MenuItem(name, finalPrice, category) {
                    @Override
                    public void displayMenu() {}

                    @Override
                    public String serialize() { return ""; }
                };

                order.addItem(loadedItem);
            }
        }

        br.close();
        System.out.println("Receipt loaded successfully.");

        return order;
    }
}
