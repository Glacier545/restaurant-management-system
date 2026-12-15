package models;

import exceptions.TableUnavailableException;
import exceptions.InvalidInputException;

// table class
public class Table{
    int number;
    int capacity;
    TableStatus status;

    public Table(int number, int capacity) {
        if (number <= 0) {
            throw new InvalidInputException("Table number must be positive.");
        }
        if (capacity <= 0) {
            throw new InvalidInputException("Capacity must be positive.");
        }

        this.number = number;
        this.capacity = capacity;
        this.status = TableStatus.AVAILABLE;
    }

    public boolean isAvailable(TableStatus status) {
        return this.status == TableStatus.AVAILABLE;
    }

    public void occupy() {
        if (!isAvailable(status)) {
            throw new TableUnavailableException(this.number);
        }
        this.status = TableStatus.OCCUPIED;
    }

    public void release() {
        this.status = TableStatus.AVAILABLE;
    }

    // Change the seating capacity (must stay positive).
    public void setCapacity(int capacity) {
        if (capacity <= 0) {
            throw new InvalidInputException("Capacity must be positive.");
        }
        this.capacity = capacity;
    }

    public int getNumber() { return number; }
    public int getCapacity() { return capacity; }
    public TableStatus getStatus() { return status; }
}
