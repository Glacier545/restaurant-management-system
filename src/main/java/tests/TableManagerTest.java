package tests;

import exceptions.EntityInUseException;
import exceptions.InvalidInputException;
import exceptions.TableUnavailableException;
import models.*;
import services.RestaurantService;
import services.TableManager;

// Plain-Java test (same style as SummaryTest): run main() and read PASS / FAIL.
public class TableManagerTest {

    static int passed = 0, failed = 0;

    static void check(String name, boolean ok) {
        if (ok) { passed++; System.out.println("PASS: " + name); }
        else    { failed++; System.out.println("FAIL: " + name); }
    }

    static void expectError(String name, Class<? extends RuntimeException> type, Runnable code) {
        try {
            code.run();
            check(name + " (no error thrown)", false);
        } catch (RuntimeException e) {
            check(name, type.isInstance(e));
        }
    }

    public static void main(String[] args) {
        RestaurantService service = new RestaurantService();
        TableManager tables = new TableManager(service);

        // Normal
        tables.addTable(1, 4);
        tables.addTable(2, 2);
        check("add two tables", tables.getTables().size() == 2);
        check("new table is AVAILABLE", tables.getTable(1).getStatus() == TableStatus.AVAILABLE);

        tables.updateCapacity(1, 6);
        check("update capacity", tables.getTable(1).getCapacity() == 6);

        tables.setStatus(1, TableStatus.OCCUPIED);
        check("mark occupied", tables.getTable(1).getStatus() == TableStatus.OCCUPIED);
        tables.setStatus(1, TableStatus.AVAILABLE);
        check("mark available", tables.getTable(1).getStatus() == TableStatus.AVAILABLE);

        tables.addTable(0 + 3, 8);
        check("list is sorted by number",
              tables.getTables().get(0).getNumber() == 1 && tables.getTables().get(2).getNumber() == 3);

        // Boundary
        tables.addTable(99, 1);
        check("capacity of 1 is allowed", tables.getTable(99).getCapacity() == 1);

        // Invalid
        expectError("duplicate table number", InvalidInputException.class, () -> tables.addTable(1, 4));
        expectError("table number 0", InvalidInputException.class, () -> tables.addTable(0, 4));
        expectError("negative table number", InvalidInputException.class, () -> tables.addTable(-5, 4));
        expectError("capacity 0", InvalidInputException.class, () -> tables.addTable(50, 0));
        expectError("update capacity to 0", InvalidInputException.class, () -> tables.updateCapacity(1, 0));
        expectError("update unknown table", InvalidInputException.class, () -> tables.updateCapacity(777, 4));
        expectError("delete unknown table", InvalidInputException.class, () -> tables.removeTable(777));
        expectError("null service", InvalidInputException.class, () -> new TableManager(null));

        tables.setStatus(2, TableStatus.OCCUPIED);
        expectError("occupy an occupied table", TableUnavailableException.class,
                () -> tables.setStatus(2, TableStatus.OCCUPIED));
        tables.setStatus(2, TableStatus.AVAILABLE);

        // Delete rules
        Order order = service.createOrder("Alice", 2);
        expectError("delete table with an active order", EntityInUseException.class,
                () -> tables.removeTable(2));
        check("table still exists after refused delete", tables.getTable(2) != null);

        service.cancelOrder(order.getOrderId());
        tables.removeTable(2);
        check("delete after the order is cancelled", tables.getTable(2) == null);

        System.out.println("\nPassed: " + passed + "  Failed: " + failed);
    }
}
