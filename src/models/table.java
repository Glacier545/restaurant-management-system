package models;

public class Table{
    int number;
    int capacity;
    String status;

    public Table(int number, int capacity, String status) {
        this.number = number;
        this.capacity = capacity;
        this.status = status;
    }

    public int getNumber() { return number; }
    public void setNumber(int number) {
        this.number = number;
    }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public boolean isAvailable(String status) {
        if(status == "available") {
            return true;
        }
        return false;
    }


}
