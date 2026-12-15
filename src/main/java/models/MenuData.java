package models;

import java.util.ArrayList;
import java.util.List;

// temp hard coded menu
public final class MenuData {
    private MenuData() {}

    public static List<Food> getMenu() {
        List<Food> menu = new ArrayList<>();
        menu.add(new Food(180, "Chicken Adobo", "/images/adobo.jpg"));
        menu.add(new Food(220, "Sinigang na Baboy", "/images/sinigang.jpg"));
        menu.add(new Food(250, "Lechon Kawali", "/images/lechon-kawali.jpg"));
        menu.add(new Food(320, "Kare-Kare", "/images/kare-kare.jpg"));
        menu.add(new Food(150, "Pancit Canton", "/images/pancit.jpg"));
        menu.add(new Food(230, "Sizzling Sisig", "/images/sisig.jpg"));
        menu.add(new Food(50, "Burger", "/images/burger.jpg"));
        menu.add(new Food(120, "Fries", "/images/fries.jpg"));

        return menu;
    }
}
