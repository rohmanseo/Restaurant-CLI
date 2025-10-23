import repository.IRestaurantRepository;
import repository.RestaurantRepository;
import usecase.IRestaurantUsecase;
import usecase.RestaurantUsecase;

import java.util.Scanner;

public class Main {
    static IRestaurantRepository iRestaurantRepository = new RestaurantRepository();
    static IRestaurantUsecase iRestaurantUsecase = new RestaurantUsecase(iRestaurantRepository);

    public static void main(String[] args) {
        showMainMenu();
    }

    private static void showMainMenu() {
        System.out.println("=== SIMPLE CLI RESTAURANT ===");
        System.out.println("1. Show Menu");
        System.out.println("2. Add Order");
        System.out.println("3. Print Receipt");
        System.out.println("4. Exit");
        System.out.print("Choose an option: ");

        Scanner scanner = new Scanner(System.in);

        // input string makes program stopped.
        try{
            int option = scanner.nextInt();
            scanner.nextLine();
            switch (option) {
                case 1 -> showMenus();
                case 2 -> addOrder();
                case 3 -> printReceipt();
                case 4 -> System.exit(0);
                default -> System.out.println("Invalid option.");
            }
            showMainMenu();
        }catch (Exception e){
            e.printStackTrace();
            System.out.println("Unexpected error or invalid input.");
            showMainMenu();
        }
    }
    private static void showMenus(){
        System.out.println(iRestaurantUsecase.ShowMenus());
    }
    private static void addOrder() {
        System.out.print("Type MenuID (example: F1): ");
        String menuId = new Scanner(System.in).nextLine();
        System.out.print("Qty: ");
        int qty = new Scanner(System.in).nextInt();
        System.out.println(iRestaurantUsecase.OrderMenu(menuId,qty).getMessage());
    }

    private static void printReceipt() {
        System.out.println(iRestaurantUsecase.printReceipt());
    }
}