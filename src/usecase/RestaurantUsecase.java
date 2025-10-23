package usecase;

import model.Category;
import model.MenuData;
import model.SelectedMenu;
import repository.IRestaurantRepository;

import java.util.Map;
import java.util.Scanner;

public class RestaurantUsecase implements IRestaurantUsecase {

    public RestaurantUsecase(IRestaurantRepository iRestaurantRepository) {
        this.iRestaurantRepository = iRestaurantRepository;
    }

    private final IRestaurantRepository iRestaurantRepository;

    @Override
    public String ShowMenus() {
        String menus = iRestaurantRepository.getMenusByCategory();
        menus = "=== LIST MENU ===\n" + menus;
        return menus;
    }

    @Override
    public SelectedMenu OrderMenu(String menuId, int qty) {

        SelectedMenu selectedMenu;

        Map<String, Integer> orderedMenu = iRestaurantRepository.getOrderedMenu();
        if (orderedMenu.size() == 4) {
            return new SelectedMenu(false, "Maximum 4 orders", "", -1);
        }

        // identify & validate
        if (menuId.equals("")) {
            return new SelectedMenu(false, "Input is empty", "", -1);
        } else if (menuId.startsWith("DS")) {
            int number = Integer.parseInt(menuId.substring(2));
            selectedMenu = getSelectedMenu(Category.DESSERT, number - 1);
        } else if (menuId.startsWith("D")) {
            int number = Integer.parseInt(menuId.substring(1));
            selectedMenu = getSelectedMenu(Category.DRINK, number - 1);
        } else if (menuId.startsWith("F")) {
            int number = Integer.parseInt(menuId.substring(1));
            selectedMenu = getSelectedMenu(Category.FOOD, number - 1);
        } else {
            return new SelectedMenu(false, "Invalid menu", "", -1);
        }

        if (!selectedMenu.isValid()) {
            return selectedMenu;
        }

        if (iRestaurantRepository.addOrder(menuId, qty) > 50000f &&
                selectedMenu.getCategory().equals(Category.DRINK) &&
                !iRestaurantRepository.isBuyOneGetOneTaken()) {

            System.out.print("Buy one get one? Type 'Y' if agree\n");
            String oneFree = new Scanner(System.in).nextLine();
            if (oneFree.equals("y")) {
                iRestaurantRepository.addBuyOneGetOne(menuId);
            }
        }
        return new SelectedMenu(true, "Order saved", "", -1);


    }

    SelectedMenu getSelectedMenu(String category, int index) {

        if (category.equals(Category.FOOD)) {
            if (index > MenuData.FOOD.length - 1) {
                return new SelectedMenu(false, "Menu does not exist", "", -1);
            } else {
                return new SelectedMenu(true, "", Category.FOOD, index);
            }
        } else if (category.equals(Category.DRINK)) {
            if (index > MenuData.DRINK.length - 1) {
                return new SelectedMenu(false, "Menu does not exist", "", -1);
            } else {
                return new SelectedMenu(true, "", Category.DRINK, index);
            }
        } else if (category.equals(Category.DESSERT)) {
            if (index > MenuData.DESSERT.length - 1) {
                return new SelectedMenu(false, "Menu does not exist", "", -1);
            } else {
                return new SelectedMenu(true, "", Category.DESSERT, index);
            }
        }

        return new SelectedMenu(false, "Menu does not exist", "", -1);
    }


    // PS: Really need loooppp...
    @Override
    public String printReceipt() {
        Map<String, Integer> orderedQty = iRestaurantRepository.getOrderedMenu();

        String temp = "=== ORDERED MENU ===\n";
        float total = iRestaurantRepository.getTotalPrice();

        if (orderedQty.isEmpty()) {
            return temp;
        }

        // FOOD
        if (orderedQty.get("F1") != null) {
            float sub = orderedQty.get("F1") * MenuData.MenuPrice.get("F1");
            temp += MenuData.MenuName.get("F1")
                    + " x" + orderedQty.get("F1")
                    + " @ " + formatToRupiah(MenuData.MenuPrice.get("F1"))
                    + " = " + formatToRupiah(sub) + "\n";
        }
        if (orderedQty.get("F2") != null) {
            float sub = orderedQty.get("F2") * MenuData.MenuPrice.get("F2");
            temp += MenuData.MenuName.get("F2")
                    + " x" + orderedQty.get("F2")
                    + " @ " + formatToRupiah(MenuData.MenuPrice.get("F2"))
                    + " = " + formatToRupiah(sub) + "\n";
        }
        if (orderedQty.get("F3") != null) {
            float sub = orderedQty.get("F3") * MenuData.MenuPrice.get("F3");
            temp += MenuData.MenuName.get("F3")
                    + " x" + orderedQty.get("F3")
                    + " @ " + formatToRupiah(MenuData.MenuPrice.get("F3"))
                    + " = " + formatToRupiah(sub) + "\n";
        }
        if (orderedQty.get("F4") != null) {
            float sub = orderedQty.get("F4") * MenuData.MenuPrice.get("F4");
            temp += MenuData.MenuName.get("F4")
                    + " x" + orderedQty.get("F4")
                    + " @ " + formatToRupiah(MenuData.MenuPrice.get("F4"))
                    + " = " + formatToRupiah(sub) + "\n";
        }

        // DRINK
        if (orderedQty.get("D1") != null) {
            float sub = orderedQty.get("D1") * MenuData.MenuPrice.get("D1");
            temp += MenuData.MenuName.get("D1")
                    + " x" + orderedQty.get("D1")
                    + " @ " + formatToRupiah(MenuData.MenuPrice.get("D1"))
                    + " = " + formatToRupiah(sub) + "\n";
        }
        if (orderedQty.get("D2") != null) {
            float sub = orderedQty.get("D2") * MenuData.MenuPrice.get("D2");
            temp += MenuData.MenuName.get("D2")
                    + " x" + orderedQty.get("D2")
                    + " @ " + formatToRupiah(MenuData.MenuPrice.get("D2"))
                    + " = " + formatToRupiah(sub) + "\n";
        }
        if (orderedQty.get("D3") != null) {
            float sub = orderedQty.get("D3") * MenuData.MenuPrice.get("D3");
            temp += MenuData.MenuName.get("D3")
                    + " x" + orderedQty.get("D3")
                    + " @ " + formatToRupiah(MenuData.MenuPrice.get("D3"))
                    + " = " + formatToRupiah(sub) + "\n";
        }
        if (orderedQty.get("D4") != null) {
            float sub = orderedQty.get("D4") * MenuData.MenuPrice.get("D4");
            temp += MenuData.MenuName.get("D4")
                    + " x" + orderedQty.get("D4")
                    + " @ " + formatToRupiah(MenuData.MenuPrice.get("D4"))
                    + " = " + formatToRupiah(sub) + "\n";
        }

        // DESSERT
        if (orderedQty.get("DS1") != null) {
            float sub = orderedQty.get("DS1") * MenuData.MenuPrice.get("DS1");
            temp += MenuData.MenuName.get("DS1")
                    + " x" + orderedQty.get("DS1")
                    + " @ " + formatToRupiah(MenuData.MenuPrice.get("DS1"))
                    + " = " + formatToRupiah(sub) + "\n";
        }
        if (orderedQty.get("DS2") != null) {
            float sub = orderedQty.get("DS2") * MenuData.MenuPrice.get("DS2");
            temp += MenuData.MenuName.get("DS2")
                    + " x" + orderedQty.get("DS2")
                    + " @ " + formatToRupiah(MenuData.MenuPrice.get("DS2"))
                    + " = " + formatToRupiah(sub) + "\n";
        }
        if (orderedQty.get("DS3") != null) {
            float sub = orderedQty.get("DS3") * MenuData.MenuPrice.get("DS3");
            temp += MenuData.MenuName.get("DS3")
                    + " x" + orderedQty.get("DS3")
                    + " @ " + formatToRupiah(MenuData.MenuPrice.get("DS3"))
                    + " = " + formatToRupiah(sub) + "\n";
        }
        if (orderedQty.get("DS4") != null) {
            float sub = orderedQty.get("DS4") * MenuData.MenuPrice.get("DS4");
            temp += MenuData.MenuName.get("DS4")
                    + " x" + orderedQty.get("DS4")
                    + " @ " + formatToRupiah(MenuData.MenuPrice.get("DS4"))
                    + " = " + formatToRupiah(sub) + "\n";
        }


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


    private String formatToRupiah(float price) {
        return "Rp " + String.format("%,.0f", price).replace(",", ".");
    }

}
