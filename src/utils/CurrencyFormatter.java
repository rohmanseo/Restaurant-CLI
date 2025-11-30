package utils;

public class CurrencyFormatter {

    public static String ToRupiah(float price) {
            return "Rp " + String.format("%,.0f", price).replace(",", ".");

    }
}
