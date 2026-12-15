package models;

import java.util.ArrayList;
import java.util.List;

// temp hard coded menu
public final class MenuData {
    private MenuData() {}

    public static List<Food> getMenu() {
        List<Food> menu = new ArrayList<>();
        menu.add(new Food(185, "Chicken Adobo", "/images/adobo.jpg"));
        menu.add(new Food(235, "Sinigang na Baboy", "/images/sinigang.jpg"));
        menu.add(new Food(260, "Lechon Kawali", "/images/lechon-kawali.jpg"));
        menu.add(new Food(320, "Kare-Kare", "/images/kare-kare.jpg"));
        menu.add(new Food(165, "Pancit Canton", "/images/pancit.jpg"));
        menu.add(new Food(225, "Sizzling Sisig", "/images/sisig.jpg"));
        menu.add(new Food(145, "Burger", "/images/burger.jpg"));
        menu.add(new Food(85, "Fries", "/images/fries.jpg"));
        menu.add(new Food(25, "Bottled Water", "/images/water.jpg"));
        menu.add(new Food(50, "Soda", "/images/soda.jpg"));
        menu.add(new Food(50, "Iced Tea", "/images/icetea.jpg"));

        return menu;
    }
}
