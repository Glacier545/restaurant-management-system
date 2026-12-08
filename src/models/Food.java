package models;

public class Food {
    private double price;
    private String foodName;

    public Food(float price, String foodName) {
        this.price = price;
        this.foodName = foodName;
    }

    public double getPrice() { return price; }
    public void setPrice(float price) {
        this.price = price;
    }

    public String getFoodName() { return foodName; }
    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    @Override
    public String toString() {
        return String.format("[ Food: %s | Price: PHP%.2f ]",
                            foodName, price);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Food)) return false;
        Food other = (Food) obj;
        return foodName.equals(other.foodName);
    }
}
