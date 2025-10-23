package model;

import java.util.HashMap;
import java.util.Map;

public class MenuData {

    public static final String[] FOOD = {
            "F1 - Cheese Burger - 30000",
            "F2 - Grilled Chicken - 42000",
            "F3 - Spaghetti Bolognese - 38000",
            "F4 - Caesar Salad - 30000"
    };

    public static final String[] DRINK = {
            "D1 - Lemon Tea - 15000",
            "D2 - Iced Coffee - 20000",
            "D3 - Orange Juice - 18000",
            "D4 - Mineral Water - 8000"
    };

    public static final String[] DESSERT = {
            "DS1 - Chocolate Cake - 30000",
            "DS2 - Ice Cream Sundae - 25000",
            "DS3 - Apple Pie - 28000",
            "DS4 - Pudding Caramel - 22000"
    };


    // PRICE
    public static final Map<String, Float> MenuPrice = new HashMap<>();
    static {
        MenuPrice.put("F1", 30000f);
        MenuPrice.put("F2", 42000f);
        MenuPrice.put("F3", 38000f);
        MenuPrice.put("F4", 30000f);
        MenuPrice.put("D1", 15000f);
        MenuPrice.put("D2", 20000f);
        MenuPrice.put("D3", 18000f);
        MenuPrice.put("D4", 8000f);
        MenuPrice.put("DS1", 30000f);
        MenuPrice.put("DS2", 25000f);
        MenuPrice.put("DS3", 28000f);
        MenuPrice.put("DS4", 22000f);
    }

    // NAME
    public static final Map<String, String> MenuName = new HashMap<>();
    static {
        MenuName.put("F1", "Cheese Burger");
        MenuName.put("F2", "Grilled Chicken");
        MenuName.put("F3", "Spaghetti Bolognese");
        MenuName.put("F4", "Caesar Salad");
        MenuName.put("D1", "Lemon Tea");
        MenuName.put("D2", "Iced Coffee");
        MenuName.put("D3", "Orange Juice");
        MenuName.put("D4", "Mineral Water");
        MenuName.put("DS1", "Chocolate Cake");
        MenuName.put("DS2", "Ice Cream Sundae");
        MenuName.put("DS3", "Apple Pie");
        MenuName.put("DS4", "Pudding Caramel");
    }
}
