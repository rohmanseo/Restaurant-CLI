package repository;

import model.Menu;
import model.MenuData;
import utils.CsvLoader;

import java.util.*;

public class RestaurantRepository implements IRestaurantRepository {

    private final Map<String, Integer> orderedQty = new HashMap<>();
    private final ArrayList<Menu> orderedMenu = new ArrayList<Menu>();

    private float total;

    private String buyOneGetOne = "";
    private ArrayList<Menu> menus = new ArrayList<>();

    private void init() {
        menus.addAll(CsvLoader.LoadMenuFromCSV("src/storage/menus.csv"));
    }

    public RestaurantRepository() {
        init();
    }


    @Override
    public ArrayList<Menu> getAllMenus() {
        return menus;
    }

    @Override
    public Menu getMenuById(String menuId) {
        Menu result = null;
        for (int i =0;i<menus.size();i++){
            if (menus.get(i).getId().equalsIgnoreCase(menuId)){
                result = menus.get(i);
            }
        }
        return result;
    }

    @Override
    public float addOrder(Menu menu, int qty) {
        float price = MenuData.MenuPrice.get(menu.getId());
        total += price * qty;

        orderedQty.put(menu.getId(), orderedQty.getOrDefault("", 0) + qty);
        orderedMenu.add(menu);

        return total;
    }

    @Override
    public ArrayList<Menu> getOrderedMenu() {
        return orderedMenu;
    }

    @Override
    public Map<String, Integer> getOrderedQty() {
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
        return !buyOneGetOne.isEmpty();
    }

    @Override
    public String getBuyOneGetOne() {
        return buyOneGetOne;
    }

    @Override
    public void addMenu(Menu menu) {
        menus.add(menu);
    }

    @Override
    public void deleteMenu(int index) {
            menus.remove(index);
    }

    @Override
    public void changePrice(int index, float price) {

        Menu newMenu = menus.get(index);
        newMenu.setPrice(price);

        menus.set(index, newMenu);
    }

    @Override
    public boolean checkMenuIsExistByIndex(int index) {
        return (index >= 0 && index < menus.size());
    }


}
