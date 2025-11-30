package utils;

import model.Category;
import model.Menu;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CsvLoader {
    public static List<Menu> LoadMenuFromCSV(String filePath) {
        List<Menu> menus = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            br.readLine();

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String category = parts[0].trim();
                    String code = parts[1].trim();
                    String name = parts[2].trim();
                    int price = Integer.parseInt(parts[3].trim());
                    menus.add(new Menu(code, name, category,price));
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return menus;
    }
}
