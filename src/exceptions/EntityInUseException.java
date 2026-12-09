package exceptions;

public class EntityInUseException extends InvalidException {

    public EntityInUseException(String entityName, String orderId) {
        super("Cannot delete '" + entityName + "' because it is used in active Order #" + orderId + ".");
    }
}
