package services;

import models.*;

import java.time.*;
import java.util.*;

public class RestaurantService {
    private final Map<String, Order> orders = new LinkedHashMap<>();

    public Order createOrder(String customerName, int tableNum) {
        String orderId = UUID.randomUUID().toString();
        Order order = new Order(orderId, customerName, tableNum);

        orders.put(orderId, order);

        return order;
    }

    public boolean addItem(String orderId, Food food, int quantity) {
        Order order = findOrder(orderId);

        if(order == null || food == null || quantity <= 0) { return false; }

        order.addItem(food, quantity);
        return true;
    }

    public boolean removeItem(String orderId, Food food) {
        Order order = findOrder(orderId);

        if(order == null || food == null) { return false; }

        for(OrderItem item : order.getItemsOrdered()) {
            if(item.getFood().equals(food)) {
                order.removeItem(food);
                return true;
            }
        }

        return false;
    }

    public boolean changeStatus(String orderId, OrderStatus newStatus) {
        Order order = findOrder(orderId);

        return order != null && order.setPreparationStatus(newStatus);
    }

    public void addOrder(Order order) {
        if (order == null) return;
        orders.put(order.getOrderId(), order);
    }

    public boolean cancelOrder(String orderId) {
        return changeStatus(orderId, OrderStatus.CANCELLED);
    }

    public double computeBill(String orderId) {
        return requireOrder(orderId).computeTotalPrice();
    }

    public Order getOrder(String orderId) { return findOrder(orderId); }

    public List<Order> getOrders() {
        return Collections.unmodifiableList(new ArrayList<>(orders.values()));
    }

    public DailySalesSummary createDailySalesSummary(LocalDate date) {
        return new DailySalesSummary(date, getOrders());
    }

    public DailyOrderSummary createDailyOrderSummary(LocalDate date) {
        return new DailyOrderSummary(date, getOrders());
    }

    private Order findOrder(String orderId) {
        if(orderId == null) { return null; }
        return orders.get(orderId);
    }

    private Order requireOrder(String orderId) {
        Order order = findOrder(orderId);

        if(order == null) {
            throw new IllegalArgumentException("Unknown order ID:" + orderId);
        }

        return order;
    }
}
