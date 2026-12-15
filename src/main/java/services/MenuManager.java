package services;

import models.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MenuManager {

    private ArrayList<Food> menu;

    // Constructor
    public MenuManager() {
        menu = new ArrayList<>();
    }

    // Add a food item to the menu
    public boolean addFood(Food food) {
        if (food == null) {
            return false;
        }

        // Reject duplicate food names using Food.equals()
        if (menu.contains(food)) {
            return false;
        }

        menu.add(food);
        return true;
    }

    // Update the price of a food item
    public boolean updatePrice(String foodName, float newPrice) {
        if (foodName == null || newPrice < 0) {
            return false;
        }

        Food food = searchByName(foodName);

        if (food == null) {
            return false;
        }

        food.setPrice(newPrice);
        return true;
    }

    // Remove a food item from the menu
    public boolean removeFood(String foodName) {
        Food food = searchByName(foodName);

        if (food == null) {
            return false;
        }

        menu.remove(food);
        return true;
    }

    // Search for food by name
    public Food searchByName(String foodName) {
        if (foodName == null) {
            return null;
        }

        for (Food food : menu) {
            if (food.getFoodName().equalsIgnoreCase(foodName)) {
                return food;
            }
        }

        return null;
    }

    // Get all menu items
    public List<Food> getMenu() {
        return Collections.unmodifiableList(menu);
    }

    // TODO!!: Adapt this method for the GUI, not the console
    // Display the menu
    // public void displayMenu() {
    //     if (menu.isEmpty()) {
    //         System.out.println("The menu is currently empty.");
    //         return;
    //     }

    //     System.out.println(" RESTAURANT MENU ");

    //     for (Food food : menu) {
    //         System.out.println(food);
    //     }
    // }

    // Get the number of menu items
    public int getMenuSize() {
        return menu.size();
    }
}
