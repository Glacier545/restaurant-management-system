package models;

import java.util.*;

public class Order {
    private String orderId, customerName, preparationStatus;
    private int tableNum;

    private List<OrderItem> itemsOrdered;

    public Order(String orderId, String customerName, int tableNum) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.tableNum = tableNum;
        itemsOrdered = new ArrayList<>();
    }

    public String getOrderId() { return orderId; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public int getTableNum() { return tableNum; }
    public void setTableNum(int tableNum) {
        this.tableNum = tableNum;
    }

    public void addItem(Food food, int quantity) {
        // Check if order item already exists then add quantity if it does
        for (OrderItem item : itemsOrdered) {
            if (item.getFood().equals(food)) {
                item.addQuantity(quantity);
                return;
            }
        }
        // If the item doesn't already exist in the order,
        // then create new OrderItem then add it to itemsOrdered
        itemsOrdered.add(new OrderItem(food, quantity));
    }

    public void removeItem(Food food) {
        // Iterates through the order list to find the target food item
        for (int i = itemsOrdered.size()-1; i >= 0; i--) {
            // If target food item is found, remove it and exit early
            if (itemsOrdered.get(i).getFood().equals(food)) {
                itemsOrdered.remove(i);
                return;
            }
        }
    }

    public void decreaseItemQuantity(Food food, int quantity) {
        OrderItem target = null;
        // Iterates through itemsOrdered list to check if target food item exists in list
        for (OrderItem item : itemsOrdered) {
            // If target food item is found, assign it to target object
            if (item.getFood().equals(food)) {
                target = item;
                break;
            }
        }
        if (target == null) return; // Early exit if target food item is not found/isn't in list

        target.decreaseQuantity(quantity); // Decrease quantity of target food item
        // If the target food item quantity is 0,
        // automatically remove from list
        if (target.getQuantity() == 0) itemsOrdered.remove(target);
    }

    public double computeTotalPrice() {
        double total = 0;
        for(OrderItem item : itemsOrdered) {
            total += item.getItemPriceTotal();
        }
        return total;
    }

    @Override
    public String toString() {
        return String.format("[ Order ID: %s | Customer Name: %s | Table No.: %d | Total Items Ordered: %d | Total Price: PHP%.2f ]",
                            orderId, customerName, tableNum, itemsOrdered.size() , computeTotalPrice());
    }
}
