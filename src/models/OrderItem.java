package models;

public class OrderItem {
    private final Food food;
    private int quantity;

    public OrderItem(Food food, int quantity) {
        this.food = food;
        this.quantity = quantity;
    }

    public Food getFood() { return food; }
    public int getQuantity() { return quantity; }
    public void addQuantity(int n) { quantity += n; }
    public double getItemPriceTotal() { return food.getPrice() * quantity; }
}
