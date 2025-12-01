package model;

public class Drink extends MenuItem {
    private String drinkType;

    public Drink(String name, double price, String drinkType) {
        super(name, price, "DRINK");
        this.drinkType = drinkType;
    }

    @Override
    public void displayMenu() {
        System.out.println("Drink - " + getName() + " - Rp " + getPrice() + " (" + drinkType + ")");
    }

    @Override
    public String serialize() {
        return "DRINK|" + getName() + "|" + getPrice() + "|" + drinkType;
    }
}
