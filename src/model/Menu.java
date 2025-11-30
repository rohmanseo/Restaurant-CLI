package model;

import utils.CurrencyFormatter;

public class Menu {

    String id, name, category;
    float price;


    public Menu(String id, String name, String category, float price) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCategory() {
        return this.category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return String.format("%-6s | %-25s | %8s", this.id, this.name, CurrencyFormatter.ToRupiah(this.price));
    }
}
