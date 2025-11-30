package usecase;

import model.Menu;
import model.SelectedMenu;

public interface IRestaurantUsecase {
    String ShowMenusForAdmin();
    String ShowMenus();
    SelectedMenu OrderMenu(String menuId,int qty);

    String printReceipt();

    boolean CheckMenu(String menuId);

    boolean addMenu(Menu menu);
    boolean deleteMenu(int number);
    boolean changeMenu(int number, float price);
}
