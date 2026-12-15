package gui;

import models.Order;
import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class OrderTableModel extends AbstractTableModel {
    private final String[] cols = {"Order ID", "Customer", "Table", "Status", "Total"};
    private final List<Order> orders = new ArrayList<>();

    public void setOrders(List<Order> list) {
        orders.clear();
        orders.addAll(list);
        fireTableDataChanged();
    }

    public Order getOrderAt(int row) { return orders.get(row); }

    @Override public int getRowCount() { return orders.size(); }
    @Override public int getColumnCount() { return cols.length; }
    @Override public String getColumnName(int c) { return cols[c]; }

    @Override public Object getValueAt(int r, int c) {
        Order o = orders.get(r);
        switch (c) {
            case 0: return o.getOrderId();
            case 1: return o.getCustomerName();
            case 2: return o.getTableNum();
            case 3: return o.getPreparationStatus();
            case 4: return String.format("PHP %.2f", o.computeTotalPrice());
            default: return "";
        }
    }
}
