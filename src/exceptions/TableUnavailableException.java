package exceptions;

public class TableUnavailableException extends InvalidException {

    public TableUnavailableException(int tableNumber) {
        super("Table " + tableNumber + " is currently occupied or unavailable.");
    }
}
