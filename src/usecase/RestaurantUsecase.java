package usecase;

import model.Category;
import model.Menu;
import model.MenuData;
import model.SelectedMenu;
import repository.IRestaurantRepository;

import java.util.ArrayList;
import java.util.Map;
import java.util.Scanner;

public class RestaurantUsecase implements IRestaurantUsecase {

    public RestaurantUsecase(IRestaurantRepository iRestaurantRepository) {
        this.iRestaurantRepository = iRestaurantRepository;
    }

    private final IRestaurantRepository iRestaurantRepository;

    @Override
    public String ShowMenusForAdmin() {
        ArrayList<Menu> menus = iRestaurantRepository.getAllMenus();
        StringBuilder menusString = new StringBuilder();

        for (int i = 0; i < menus.size(); i++) {

            String temp = i + 1 + ". " + menus.get(i).getName() + "      " + formatToRupiah(menus.get(i).getPrice()) + "\n";
            menusString.append(temp);
        }
        return menusString.toString();
    }

    @Override
    public String ShowMenus() {

        StringBuilder foods = new StringBuilder();
        StringBuilder drinks = new StringBuilder();
        ;
        StringBuilder desserts = new StringBuilder();
        ;

        // get menus from repo
        ArrayList<Menu> menus = iRestaurantRepository.getAllMenus();

        // format menus to show
        StringBuilder output = new StringBuilder("=== LIST MENU ===\n");

        // seperate each category
        for (Menu menu : menus) {
            if (menu.getCategory().equalsIgnoreCase(Category.FOOD)) {
                foods.append(menu).append("\n");
            } else if (menu.getCategory().equalsIgnoreCase(Category.DRINK)) {
                drinks.append(menu).append("\n");
            } else if (menu.getCategory().equalsIgnoreCase(Category.DESSERT)) {
                desserts.append(menu).append("\n");
            } else {
                System.out.println("process: load menu from repository, invalid menu category " + menu);
            }
        }
        ;

        // add food menu
        output.append(Category.FOOD).append("\n");
        for (String food : foods.toString().split("\n")) {
            output.append(food).append("\n");
        }

        // add drink menu
        output.append(Category.DRINK).append("\n");
        for (String drink : drinks.toString().split("\n")) {
            output.append(drink).append("\n");
        }

        // add dessert menu
        output.append(Category.DESSERT).append("\n");
        for (String dessert : desserts.toString().split("\n")) {
            output.append(dessert).append("\n");
        }


        return output.toString();
    }

    @Override
    public SelectedMenu OrderMenu(String menuId, int qty) {

        Menu menu = iRestaurantRepository.getMenuById(menuId);
        if (iRestaurantRepository.addOrder(menu, qty) > 50000f &&
                menu.getCategory().equalsIgnoreCase(Category.DRINK) &&
                !iRestaurantRepository.isBuyOneGetOneTaken()) {

            System.out.print("Buy one get one? Type 'Y' if agree\n");
            String oneFree = new Scanner(System.in).nextLine();
            if (oneFree.equalsIgnoreCase("y")) {
                iRestaurantRepository.addBuyOneGetOne(menuId);
            }
        }
        return new SelectedMenu(true, "Order saved", "", -1);
    }


    @Override
    public String printReceipt() {
        ArrayList<Menu> orderedMenu = iRestaurantRepository.getOrderedMenu();
        Map<String, Integer> orderedQty = iRestaurantRepository.getOrderedQty();

        String temp = "=== ORDERED MENU ===\n";
        float total = iRestaurantRepository.getTotalPrice();

        if (orderedQty.isEmpty()) {
            return temp;
        }


        for (Menu menu : orderedMenu) {
            float sub = orderedQty.get(menu.getId()) * menu.getPrice();
            temp += menu.getName()
                    + " x" + orderedQty.get(menu.getId())
                    + " @ " + formatToRupiah(menu.getPrice())
                    + " = " + formatToRupiah(sub) + "\n";
        };

        if (iRestaurantRepository.isBuyOneGetOneTaken()) {
            String buyOneGetOne = iRestaurantRepository.getBuyOneGetOne();
            temp += "FREE "
                    + MenuData.MenuName.get(buyOneGetOne)
                    + " x1"
                    + " @1"
                    + " = "
                    + formatToRupiah(0) + "\n";
        }

        temp += "===\n";

        // TOTAL
        float pajak = 0.0F;
        float biayaLayanan = 20000F;
        float discount = 0F;

        if (total != 0) {
            pajak = (float) (total * 0.1);
        }


        total += pajak + biayaLayanan;
        if (total > 100000) {
            discount = (float) (total * 0.1);
        }

        String priceFormat = String.format("""
                PAJAK                   = Rp %,.0f
                BIAYA LAYANAN           = Rp %,.0f
                DISKON                  = Rp %,.0f
                HARGA SEBELUM DISKON    = Rp %,.0f
                TOTAL                   = Rp %,.0f
                """, pajak, biayaLayanan, discount, total, total - discount).replace(",", ".");

        temp += priceFormat;

        return temp;
    }

    @Override
    public boolean CheckMenu(String menuId) {
        // get menu by id from repo
        Menu menu = iRestaurantRepository.getMenuById(menuId);
        return menu != null;
    }

    @Override
    public boolean addMenu(Menu menu) {
        // check if menu exist
        if (CheckMenu(menu.getId())){
            return false;
        }

        iRestaurantRepository.addMenu(menu);

        return true;
    }

    @Override
    public boolean deleteMenu(int number) {

        if (iRestaurantRepository.checkMenuIsExistByIndex(number-1)){
            iRestaurantRepository.deleteMenu(number-1);
            return true;

        }
        return false;
    }

    @Override
    public boolean changeMenu(int number, float price) {

        if (iRestaurantRepository.checkMenuIsExistByIndex(number-1)){
            iRestaurantRepository.changePrice(number-1,price);
            return true;
        }
        return false;
    }

    private String formatToRupiah(float price) {
        return "Rp " + String.format("%,.0f", price).replace(",", ".");
    }

}
