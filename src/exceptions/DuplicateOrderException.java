package exceptions;

public class DuplicateOrderException extends InvalidException {

    public DuplicateOrderException(String entityName, String orderId) {
        super("Order ID #" + orderId + " already exists.");
    }
}
