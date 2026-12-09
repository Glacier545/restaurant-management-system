package models;

public class OrderItem {
    private final Food food;
    private int quantity;

    public OrderItem(Food food, int quantity) {
        if(quantity <= 0) throw new IllegalArgumentException("Quantity cannot be negative or zero.");

        this.food = food;
        this.quantity = quantity;
    }

    public Food getFood() { return food; }
    public int getQuantity() { return quantity; }

    public void addQuantity(int n) {
        // Early return if n is negative or zero
        if(n <= 0) return;
        quantity += n;
    }
    public void decreaseQuantity(int n) {
        // Early return if n is negative or zero
        if(n <= 0) return;
        quantity = Math.max(0, quantity - n);
    }

    public double getItemPriceTotal() { return food.getPrice() * quantity; }
}
