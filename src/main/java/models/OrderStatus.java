package models;

public enum OrderStatus {
    PENDING("Pending"),
    PREPARING("Preparing"),
    READY("Ready"),
    SERVED("Served"),
    PAID("Paid"),
    CANCELLED("Cancelled");

    private final String label;

    OrderStatus(String label) {
        this.label = label;
    }

    public boolean canTransitionTo(OrderStatus nextStatus) {
        if(nextStatus == null) { return false; }
        if(this == CANCELLED || this == PAID) { return false; }
        if(nextStatus == CANCELLED) { return this == PENDING || this == PREPARING; }

        switch (this) {
            case PENDING:
                return nextStatus == PREPARING;
            case PREPARING:
                return nextStatus == READY;
            case READY:
                return nextStatus == SERVED;
            case SERVED:
                return nextStatus == PAID;
            default:
                return false;
        }
    }

    @Override
    public String toString() {
        return label;
    }
}
