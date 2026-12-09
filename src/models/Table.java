package models;

// table class
class Table{
    int number;
    int capacity;
    TableStatus status;

    public Table(int number, int capacity) {
        this.number = number;
        this.capacity = capacity;
        this.status = TableStatus.AVAILABLE;
    }

    public boolean isAvailable(TableStatus status) {
        return this.status == TableStatus.AVAILABLE;
    }

    public void occupy() {
        if (!isAvailable()) {
            throw new IllegalStateException("Table " + number + " is already occupied.");
        }
        this.status = TableStatus.OCCUPIED;
    }

    public void release() {
        this.status = TableStatus.AVAILABLE;
    }

}
