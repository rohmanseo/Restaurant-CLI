
/*
Pemrograman Berbasis Desktop/STSI4201

Dr. Ahmad Abdul Chamid, S.Kom., M.Kom.

1. Kelas Abstrak MenuItem
   - Atribut: nama (String), harga (double), kategori (String).
   - Semua atribut dienkapsulasi (private + getter/setter).
   - Memiliki metode abstrak tampilMenu().
   - polymorphism

2. Kelas Turunan
   A. Makanan
      - extends MenuItem.
      - Atribut tambahan: jenisMakanan.
      - Override tampilMenu().

   B. Minuman
      - extends MenuItem.
      - Atribut tambahan: jenisMinuman.
      - Override tampilMenu().

   C. Diskon
      - extends MenuItem.
      - Atribut tambahan: diskon (double).
      - Override tampilMenu().
      - Digunakan untuk potongan harga.

3. Kelas Menu
   - ArrayList<MenuItem> daftarMenu.
   - Fitur: tambah item, tampilkan menu, cari, hapus.
   - Exception jika item tidak ditemukan.
   - Simpan & muat menu dari file .txt.

4. Kelas Pesanan
   - ArrayList<MenuItem> itemsDipesan.
   - Fitur: tambah item, hitung total, terapkan diskon.
   - Tampilkan struk.
   - Simpan & muat struk dari file .txt.

5. Program Utama
   - Menu utama memungkinkan:
        1. Tambah item menu (makanan/minuman/diskon).
        2. Tampilkan menu restoran.
        3. Input pesanan pelanggan.
        4. Hitung total + diskon.
        5. Tampilkan & simpan struk pesanan.
        6. Keluar.

6. Ketentuan Tambahan
   - Gunakan inheritance, encapsulation, exception handling.
   - Gunakan struktur kontrol (if, switch, loop).
   - Gunakan I/O file untuk menu dan struk pesanan.

        */


import model.*;


import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Menu menu = Menu.getInstance();
        Order order = new Order();

        int choice;

        do {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Add menu");
            System.out.println("2. Show menu");
            System.out.println("3. Order");
            System.out.println("4. Print receipt");
            System.out.println("5. Save menu");
            System.out.println("6. Load menu");
            System.out.println("7. Save receipt");
            System.out.println("8. Load receipt");
            System.out.println("9. Exit");
            System.out.print("Choose option: ");
            choice = scan.nextInt();
            scan.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Choose type: 1.Food  2.Drink");
                    int type = scan.nextInt();
                    scan.nextLine();

                    System.out.print("Name: ");
                    String name = scan.nextLine();

                    System.out.print("Price: ");
                    double price = scan.nextDouble();
                    scan.nextLine();

                    if (type == 1) {
                        System.out.print("Food type: ");
                        menu.addItem(new Food(name, price, scan.nextLine()));
                    } else {
                        System.out.print("Drink type: ");
                        menu.addItem(new Drink(name, price, scan.nextLine()));
                    }
                    break;

                case 2:
                    menu.showMenu();
                    break;

                case 3:
                    menu.showMenu();
                    System.out.print("Choose item index: ");
                    int index = scan.nextInt();

                    try {
                        order.addItem(menu.getItem(index));
                        System.out.println("Item added to order!");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 4:
                    order.printReceipt();
                    break;

                case 5:
                    try {
                        menu.saveToFile("src/storage/menu.txt");
                        System.out.println("saved!");
                    } catch (IOException e) {
                        System.out.println("Failed to save file.");
                    }
                    break;

                case 6:
                    try {
                        menu.loadFromFile("src/storage/menu.txt");
                        System.out.println("loaded!");
                    } catch (IOException e) {
                        System.out.println("Failed to load file.");
                    }
                    break;

                case 7:
                    try {
                        order.saveReceipt();
                        System.out.println("saved!");
                    } catch (IOException e) {
                        System.out.println("Error saving receipt.");
                    }
                    break;

                case 8:
                    System.out.print("Enter receipt filename: ");
                    String f = scan.nextLine();
                    Order loaded = new Order();
                    try {
                        loaded = Order.loadReceipt(f);
                    }catch (Exception e){
                        System.out.println("Error saving receipt.");
                    }
                    loaded.printReceipt();
                    break;

                case 9:
                    System.out.println("Exiting...");
                    break;
            }

        } while (choice != 9);
    }

}

