package repository;

import model.Menu;

import java.util.ArrayList;
import java.util.Map;

public interface IRestaurantRepository {
    ArrayList<Menu> getAllMenus();

    Menu getMenuById(String menuId);

    float addOrder(Menu menu, int qty);

    ArrayList<Menu> getOrderedMenu();
    Map<String,Integer> getOrderedQty();

    float getTotalPrice();

    void addBuyOneGetOne(String menuId);

    boolean isBuyOneGetOneTaken();

    String getBuyOneGetOne();


    void addMenu(Menu menu);
    void deleteMenu(int index);
    void changePrice(int index,float price);
    boolean checkMenuIsExistByIndex(int index);

}
