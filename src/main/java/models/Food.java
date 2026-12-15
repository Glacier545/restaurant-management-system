package models;

import java.util.Objects;

public class Food {
    private double price;
    private String foodName;
    private String imagePath;

    public Food(float price, String foodName) {
        this.price = price;
        this.foodName = foodName;
    }

    public Food(float price, String foodName, String imagePath) {
        this.price = price;
        this.foodName = foodName;
        this.imagePath = imagePath;
    }

    public double getPrice() { return price; }
    public void setPrice(float price) {
        this.price = price;
    }

    public String getFoodName() { return foodName; }
    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public String getImagePath() { return imagePath; }
    public void getImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    @Override
    public String toString() {
        return String.format("[ Food: %s | Price: PHP%.2f ]",
                            foodName, price);
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj) return true;
        if(!(obj instanceof Food)) return false;

        Food other = (Food) obj;
        return Double.compare(price, other.price) == 0 &&
                Objects.equals(foodName, other.foodName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(foodName, price);
    }
}
