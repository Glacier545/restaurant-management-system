package models;

import java.util.*;

public class Order {
    private String orderId, customerName;
    private int tableNum;

    private List<Food> foodsOrdered;
    private float totalPrice;

    public Order(String orderId, String customerName, int tableNum) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.tableNum = tableNum;
        foodsOrdered = new ArrayList<>();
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

    public float getTotalPrice() { return totalPrice; }
    public void setTotalPrice(float totalPrice) {
        this.totalPrice = totalPrice;
    }

    @Override
    public String toString() {
        return String.format("[ Order ID: %s | Customer Name: %s | Table No.: %d | Total Price: PHP%.2f ]",
                            orderId, customerName, tableNum, totalPrice);
    }
}
