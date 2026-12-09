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
        if(quantity <= 0) throw new IllegalArgumentException("Cannot add item with quantity of negative or zero.");

        for(OrderItem item : itemsOrdered) {
            if(item.getFood().equals(food)) {
                item.addQuantity(quantity);
                return;
            }
        }
        itemsOrdered.add(new OrderItem(food, quantity));
    }

    public void removeItem(Food food) {
        for(int i = itemsOrdered.size() - 1; i >= 0; i--) {
            if(itemsOrdered.get(i).getFood().equals(food)) {
                itemsOrdered.remove(i);
                return;
            }
        }
    }

    public void decreaseItemQuantity(Food food, int quantity) {
        if(quantity <= 0) throw new IllegalArgumentException("Quantity cannot be negative or zero.");

        OrderItem target = null;

        for (OrderItem item : itemsOrdered) {
            if (item.getFood().equals(food)) {
                target = item;
                break;
            }
        }

        if(target == null) return;

        target.decreaseQuantity(quantity);

        if(target.getQuantity() == 0) {
            itemsOrdered.remove(target);
        }
    }

    public List<OrderItem> getItemsOrdered() {
        return Collections.unmodifiableList(itemsOrdered);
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
        int totalQuantity = 0;

        for(OrderItem item : itemsOrdered) {
            totalQuantity += item.getQuantity();
        }

        return String.format(
            "[ Order ID: %s | Customer Name: %s | Table No.: %d | Total Item Quantities Ordered: %d | Total Price: PHP%.2f ]",
            orderId, customerName, tableNum, totalQuantity, computeTotalPrice()
        );
    }
}
