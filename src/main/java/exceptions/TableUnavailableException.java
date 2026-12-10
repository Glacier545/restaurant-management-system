package exceptions;

public class TableUnavailableException extends InvalidInputException {

    public TableUnavailableException(int tableNumber) {
        super("Table " + tableNumber + " is currently occupied or unavailable.");
    }
}
