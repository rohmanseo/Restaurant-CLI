package model;

public class Food extends MenuItem {
    private String foodType;

    public Food(String name, double price, String foodType) {
        super(name, price, "FOOD");
        this.foodType = foodType;
    }

    @Override
    public void displayMenu() {
        System.out.println("Food - " + getName() + " - Rp " + getPrice() + " (" + foodType + ")");
    }

    @Override
    public String serialize() {
        return "FOOD|" + getName() + "|" + getPrice() + "|" + foodType;
    }
}
