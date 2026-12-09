
package tests;
import models.*;

public class MenuManagerTest {

    public static void main(String[] args) {

        MenuManager manager = new MenuManager();

        Food burger = new Food(120, "Burger");
        Food fries = new Food(60, "Fries");
        Food duplicateBurger = new Food(150, "Burger");

        System.out.println("Add Burger: " + manager.addFood(burger));
        System.out.println("Add Fries: " + manager.addFood(fries));

        System.out.println("Add Duplicate Burger: "
                + manager.addFood(duplicateBurger));

        manager.displayMenu();

        manager.updatePrice("Burger", 135);
        System.out.println("\nAfter Price Update:");
        manager.displayMenu();

        System.out.println("\nSearch Burger: "
                + manager.searchByName("Burger"));

        manager.removeFood("Fries");
        System.out.println("\nAfter Removing Fries:");
        manager.displayMenu();

        System.out.println("\nTotal Menu Items: "
                + manager.getMenuSize());
    }
}
