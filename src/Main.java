import model.Menu;
import repository.IRestaurantRepository;
import repository.RestaurantRepository;
import usecase.IRestaurantUsecase;
import usecase.RestaurantUsecase;

import java.util.Scanner;

/*

Pemrograman Berbasis Desktop/STSI4201

Dr. Ahmad Abdul Chamid, S.Kom., M.Kom.

Input Menu Restoran: Program harus memiliki data menu makanan dan minuman beserta harganya.
Data ini dapat disimpan dalam sebuah array. Setiap item menu harus memiliki nama, harga, kategori (makanan, minuman)


Pemesanan: Program harus memungkinkan pelanggan untuk memesan makanan dan minuman berdasarkan daftar menu yang ditampilkan sebelumnya.
Pelanggan dapat memasukkan menu-menu yang ingin mereka pesan tidak terbatas, hingga pelanggan memasukkan input ‘selesai’, maka pelanggan telah menyelesaikan pemesanannya.
Catatan: jika menginput nilai/teks di luar dari pilihan menu-menu restoran yang ada, sistem akan terus meminta input kembali.

Menghitung Total Biaya: Program harus dapat menghitung total biaya pesanan berdasarkan item-menu yang dipilih dan jumlahnya.
Total Biaya keseluruhan pesanan ditambahkan dengan biaya pajak 10% dari total biaya keseluruhan dan biaya pelayanan sebesar Rp. 20.000,-.
Selain itu, restoran ini juga menerapkan diskon atau penawaran khusus:
Diskon 10% jika total biaya keseluruhan pesanan melebihi Rp 100.000,-
Penawaran beli satu gratis satu untuk salah satu kategori minuman jika total biaya keseluruhan pesanan melebihi Rp 50.000


Mencetak Struk Pesanan: Program harus dapat mencetak struk pesanan yang mencantumkan item-menu yang dipesan, jumlahnya, harga per item, total harga per item, total biaya pemesanan,
informasi pajak dan biaya pajak, dan biaya pelayanan.
jika ada diskon dan harga setelah diskon / penawaran , tampilkan informasinya ke dalam struk pembayaran.

Manajemen Menu Aplikasi: Program dapat memungkinkan terdapat dua menu utama, yaitu menu untuk pelanggan memesan dan menu untuk pengelolaan menu untuk pemilik restoran agar dapat menambahkan menu baru, mengubah harga, dan menghapus menu restoran.
Navigasi menu dapat kembali ke menu parent sebelumnya. Pada saat mengubah dan menghapus data, akan memunculkan daftar menu dan kemudian menginput nomor menu tersebut.
Sebelum dieksekusi, terdapat konfirmasi terlebih dahulu ke layar monitor. Jika sudah yakin untuk mengubah/menghapus, pemilik restoran dapat meng-input ‘Ya’.
Kemudian akan kembali ke menu pengelolaan. Jika memilih ‘Ya’, terdapat perubahan pada daftar menu. Jika tidak, maka tidak akan ada perubahan.
Catatan: jika menginput nilai/teks di luar dari pilihan menu yang ada, sistem akan terus meminta input kembali.

 */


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
        try {
            int option = scanner.nextInt();
            scanner.nextLine();
            switch (option) {
                case 1 -> showMenus();
                case 2 -> addOrder();
                case 3 -> printReceipt();
                case 0 -> adminMenu();
                case 4 -> System.exit(0);
                default -> System.out.println("Invalid option.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Unexpected error or invalid input.");
        }

    }

    private static void adminMenu() {
        System.out.println("\n=== MENU ADMIN ===");
        System.out.println("1. Show Menu");
        System.out.println("2. Add Menu");
        System.out.println("3. Change Price");
        System.out.println("4. Delete Menu");
        System.out.println("5. Back");
        System.out.print("Choose: ");

        Scanner scanner = new Scanner(System.in);
        int option = scanner.nextInt();

        switch (option) {
            case 1:
                showMenusForAdmin();

                break;
            case 2:
                addMenu();

                break;
            case 3:
                changePrice();

                break;
            case 4:
                deleteMenu();

                break;
            case 5:
                showMainMenu();
                break;
            default:
                System.out.println("Invalid Option.");
        }

    }


    private static void addMenu() {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter Menu ID        : ");
        String id = input.nextLine();

        System.out.print("Enter Menu Name      : ");
        String name = input.nextLine();

        System.out.print("Enter Category       : ");
        String category = input.nextLine();

        System.out.print("Enter Price          : ");
        float price = input.nextFloat();
        Menu newMenu = new Menu(id, name, category, price);


        if (iRestaurantUsecase.addMenu(newMenu)) {
            System.out.println("Invalid Menu ID");
        } else {
            System.out.println("\n=== Menu Successfully Created ===");
            System.out.println("ID       : " + newMenu.getId());
            System.out.println("Name     : " + newMenu.getName());
            System.out.println("Category : " + newMenu.getCategory());
            System.out.println("Price    : " + newMenu.getPrice());

        }
        adminMenu();

    }


    private static void changePrice() {

        System.out.println(iRestaurantUsecase.ShowMenusForAdmin());

        Scanner input = new Scanner(System.in);
        System.out.print("Enter Menu Number to Change the Price        : ");
        int number = input.nextInt();


        System.out.print("Enter New Price          : ");
        float price = input.nextFloat();

        if (!iRestaurantUsecase.changeMenu(number, price)) {
            System.out.println("Invalid Menu ID");
            changePrice();
        } else {
            System.out.println("Successfully change price.");
            adminMenu();
        }


    }

    private static void deleteMenu() {

        System.out.println(iRestaurantUsecase.ShowMenusForAdmin());

        Scanner input = new Scanner(System.in);
        System.out.print("Enter Menu  Number to Change Delete        : ");
        int number = input.nextInt();
        input.nextLine();

        System.out.print("Type 'Y' to confirm deletion      : ");
        String confirm = input.nextLine();

        if (confirm.equalsIgnoreCase("Y")) {
            if (!iRestaurantUsecase.deleteMenu(number)) {
                System.out.println("Invalid Menu ID");
                deleteMenu();
            } else {
                System.out.println("Successfully delete menu.");
                adminMenu();
            }
        }


    }

    private static void showMenus() {
        System.out.println(iRestaurantUsecase.ShowMenus());
        showMainMenu();
    }

    private static void showMenusForAdmin() {
        System.out.println(iRestaurantUsecase.ShowMenusForAdmin());
        adminMenu();
    }


    private static void addOrder() {

        boolean isFinish = false;
        String menuId = "";

        while (!isFinish) {

            menuId = InputMenu();
            if (menuId.equalsIgnoreCase("finish")) {
                isFinish = true;
            } else {
                // check if menu available
                boolean isMenuExist = iRestaurantUsecase.CheckMenu(menuId);
                if (!isMenuExist) {
                    // show incorrect menu message
                    String invalidMenuMessage = "Invalid menu ID. Please type again";
                    System.out.println(invalidMenuMessage);
                } else {
                    System.out.print("Qty: ");
                    int qty = new Scanner(System.in).nextInt();
                    System.out.println(iRestaurantUsecase.OrderMenu(menuId, qty).getMessage());
                }
            }

        }

        showMainMenu();

    }

    private static String InputMenu() {
        System.out.print("Type MenuID (example: F1). Type 'finish' to end the order: ");
        String menuId = new Scanner(System.in).nextLine();

        return menuId;
    }

    private static void printReceipt() {
        System.out.println(iRestaurantUsecase.printReceipt());
        showMainMenu();
    }
}