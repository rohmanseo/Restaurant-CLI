package repository;

import model.MenuData;

import java.util.*;

public class RestaurantRepository implements IRestaurantRepository {

    private String menusByCategory;
    private final Map<String, Integer> orderedQty = new HashMap<>();

    private float total;

    private String buyOneGetOne = "";

    private void init() {

        menusByCategory = "=== FOOD ===\n" +
                MenuData.FOOD[0] + "\n" +
                MenuData.FOOD[1] + "\n" +
                MenuData.FOOD[2] + "\n" +
                MenuData.FOOD[3] + "\n" +
                "=== DRINK ===\n" +
                MenuData.DRINK[0] + "\n" +
                MenuData.DRINK[1] + "\n" +
                MenuData.DRINK[2] + "\n" +
                MenuData.DRINK[3] + "\n" +
                "=== DESSERT ===\n" +
                MenuData.DESSERT[0] + "\n" +
                MenuData.DESSERT[1] + "\n" +
                MenuData.DESSERT[2] + "\n" +
                MenuData.DESSERT[3] + "\n";
    }

    public RestaurantRepository() {
        init();
    }


    @Override
    public String getMenusByCategory() {
        return menusByCategory;
    }

    @Override
    public float addOrder(String menuId,int qty) {
        float price =  MenuData.MenuPrice.get(menuId);
        total += price * qty;

        orderedQty.put(menuId, orderedQty.getOrDefault(menuId, 0) + qty);
        return total;
    }

    @Override
    public Map<String,Integer> getOrderedMenu() {
      return orderedQty;
    }

    @Override
    public float getTotalPrice() {
        return total;
    }

    @Override
    public void addBuyOneGetOne(String menuId) {
        buyOneGetOne = menuId;
    }

    @Override
    public boolean isBuyOneGetOneTaken() {
        return !buyOneGetOne.equals("");
    }

    @Override
    public String getBuyOneGetOne() {
        return buyOneGetOne;
    }


}
