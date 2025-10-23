package usecase;

import model.SelectedMenu;

public interface IRestaurantUsecase {
    String ShowMenus();
    SelectedMenu OrderMenu(String menuId,int qty);

    String printReceipt();
}
