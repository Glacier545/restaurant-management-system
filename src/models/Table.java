package models;

// table class
class Table{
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

    public String getStatus() { return status; }
    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isAvailable(String status) {
        if(status == "available") {
            return true;
        }
        return false;
    }


}

//class Table {
//  - number : int
//  - capacity : int
//  - status : TableStatus
//  + isAvailable() : boolean
//  + occupy() : void
//  + release() : void
//}
