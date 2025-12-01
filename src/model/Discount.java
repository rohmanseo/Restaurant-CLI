package model;

public class Discount extends MenuItem {

    private double discountPercent;

    public Discount(String name, double discountPercent, String category) {
        super(name, 0, category);
        this.discountPercent = discountPercent;
    }

    public double getDiscountPercent() {
        return discountPercent;
    }

    @Override
    public void displayMenu() {
        System.out.println(
                "DISCOUNT " + getName() +
                        " - " + (discountPercent * 100) + "% off" +
                        " (Category: " + getCategory() + ")"
        );
    }

    @Override
    public String serialize() {
        return "DISCOUNT;" + getName() + ";" + discountPercent + ";" + getCategory();
    }
}