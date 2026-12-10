package exceptions;

public class DuplicateOrderException extends InvalidInputException {

    public DuplicateOrderException(String entityName, String orderId) {
        super("Order ID #" + orderId + " already exists.");
    }
}
