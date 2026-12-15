package models;

public enum TableStatus {
    AVAILABLE("Available"),
    OCCUPIED("Occupied");

    private final String label;

    TableStatus(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
