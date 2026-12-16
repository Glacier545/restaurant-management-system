package services;

import exceptions.EntityInUseException;
import exceptions.InvalidInputException;
import models.*;

import java.util.*;

// Keeps the list of restaurant tables: add, update, delete, set status.
public class TableManager {

    private final Map<Integer, Table> tables = new LinkedHashMap<>();
    private final RestaurantService restaurantService;

    public TableManager(RestaurantService restaurantService) {
        if (restaurantService == null) {
            throw new InvalidInputException("Restaurant service is required.");
        }
        this.restaurantService = restaurantService;
    }

    // Add a new table. The table number must not exist yet.
    public Table addTable(int number, int capacity) {
        if (tables.containsKey(number)) {
            throw new InvalidInputException("Table " + number + " already exists.");
        }

        Table table = new Table(number, capacity); // validates number and capacity
        tables.put(number, table);
        return table;
    }

    // Change the capacity of an existing table.
    public void updateCapacity(int number, int capacity) {
        requireTable(number).setCapacity(capacity);
    }

    // Mark a table OCCUPIED or AVAILABLE.
    public void setStatus(int number, TableStatus status) {
        Table table = requireTable(number);

        if (status == TableStatus.OCCUPIED) {
            table.occupy();      // throws TableUnavailableException if already occupied
        } else if (status == TableStatus.AVAILABLE) {
            table.release();
        } else {
            throw new InvalidInputException("Unknown table status.");
        }
    }

    // Delete a table, unless an active order is still using it.
    public void removeTable(int number) {
        requireTable(number);

        for (Order order : restaurantService.getOrders()) {
            boolean active = order.getPreparationStatus() != OrderStatus.PAID
                          && order.getPreparationStatus() != OrderStatus.CANCELLED;

            if (order.getTableNum() == number && active) {
                throw new EntityInUseException("Table " + number, order.getOrderId());
            }
        }

        tables.remove(number);
    }

    public Table getTable(int number) {
        return tables.get(number);
    }

    // All tables, sorted by table number.
    public List<Table> getTables() {
        List<Table> list = new ArrayList<>(tables.values());
        list.sort(Comparator.comparingInt(Table::getNumber));
        return list;
    }

    private Table requireTable(int number) {
        Table table = tables.get(number);

        if (table == null) {
            throw new InvalidInputException("Table " + number + " does not exist.");
        }
        return table;
    }
}
