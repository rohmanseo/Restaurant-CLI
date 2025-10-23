package repository;

import java.util.Map;

public interface IRestaurantRepository {
    String getMenusByCategory();
    float addOrder(String menuId,int qty);
    Map<String,Integer> getOrderedMenu();

    float getTotalPrice();

    void addBuyOneGetOne(String menuId);

    boolean isBuyOneGetOneTaken();
    String getBuyOneGetOne();


}
