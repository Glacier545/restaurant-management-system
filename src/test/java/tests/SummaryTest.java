package tests.java;

import models.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SummaryTest {

    public static void main(String[] args) {
        
        Food burger = new Food(120, "Burger");
        Food fries = new Food(60, "Fries");

        Order order1 = new Order("001", "Alice", 1);
        order1.addItem(burger, 2);
        order1.addItem(fries, 1);

        Order order2 = new Order("002", "Bob", 2);
        order2.addItem(burger, 1);
        order2.addItem(fries, 3);

        List<Order> orders = new ArrayList<>();
        orders.add(order1);
        orders.add(order2);

        DailySalesSummary sales =
                new DailySalesSummary(LocalDate.now(), orders);

        DailyOrderSummary orderSummary =
                new DailyOrderSummary(LocalDate.now(), orders);

        System.out.println(sales);
        System.out.println(orderSummary);
    }
}
