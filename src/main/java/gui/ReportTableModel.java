package gui;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.util.*;

public class ReportTableModel extends AbstractTableModel {
    private final String[] cols = {"Date", "Total Items Sold", "Total Orders", "Total Sales", "Best Seller", "Photo"};
    private List<Object[]> rows = new ArrayList<>();

    public void setRows(List<Object[]> rows) {
        this.rows = rows;
        fireTableDataChanged();
    }
    @Override public int getRowCount() { return rows.size(); }
    @Override public int getColumnCount() { return cols.length; }
    @Override public String getColumnName(int c) { return cols[c]; }
    @Override public Object getValueAt(int r, int c) { return rows.get(r)[c]; }
    @Override public Class<?> getColumnClass(int c) {
        return c == 5 ? ImageIcon.class : Object.class;
    }
}
