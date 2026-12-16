package gui;

import exceptions.InvalidInputException;
import models.Table;
import models.TableStatus;
import services.TableManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

// The "Manage Table" tab: shows all tables and lets the user add,
// update the capacity, set the status, and delete tables.
public class ManageTablePanel extends JPanel {

    private final TableManager manager;

    private final JTextField numberField = new JTextField(6);
    private final JTextField capacityField = new JTextField(6);

    private final JButton addButton = new JButton("Add Table");
    private final JButton updateButton = new JButton("Update Capacity");
    private final JButton occupiedButton = new JButton("Mark Occupied");
    private final JButton availableButton = new JButton("Mark Available");
    private final JButton deleteButton = new JButton("Delete Table");

    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"Table No.", "Capacity", "Status"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false; // the user changes tables with the buttons, not by typing in the grid
        }
    };
    private final JTable grid = new JTable(model);

    public ManageTablePanel(TableManager manager) {
        this.manager = manager;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        add(buildFormPanel(), BorderLayout.NORTH);
        add(new JScrollPane(grid), BorderLayout.CENTER);
        add(buildButtonPanel(), BorderLayout.SOUTH);

        grid.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        grid.setRowHeight(24);

        // Clicking a row copies its values into the form fields.
        grid.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                fillFormFromSelection();
            }
        });

        addButton.addActionListener(e -> addTable());
        updateButton.addActionListener(e -> updateCapacity());
        occupiedButton.addActionListener(e -> changeStatus(TableStatus.OCCUPIED));
        availableButton.addActionListener(e -> changeStatus(TableStatus.AVAILABLE));
        deleteButton.addActionListener(e -> deleteTable());

        refreshTable();
    }

    // ---------- Layout ----------

    private JPanel buildFormPanel() {
        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        form.setBorder(BorderFactory.createTitledBorder("Table details"));
        form.add(new JLabel("Table No.:"));
        form.add(numberField);
        form.add(new JLabel("Capacity (seats):"));
        form.add(capacityField);
        form.add(addButton);
        return form;
    }

    private JPanel buildButtonPanel() {
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
        buttons.add(updateButton);
        buttons.add(occupiedButton);
        buttons.add(availableButton);
        buttons.add(deleteButton);
        return buttons;
    }

    // ---------- Button actions ----------

    private void addTable() {
        try {
            int number = readInt(numberField, "Table No.");
            int capacity = readInt(capacityField, "Capacity");

            manager.addTable(number, capacity);
            refreshTable();
            clearForm();
        } catch (InvalidInputException | NumberFormatException ex) {
            showError(ex.getMessage());
        }
    }

    private void updateCapacity() {
        try {
            int number = selectedTableNumber();
            int capacity = readInt(capacityField, "Capacity");

            manager.updateCapacity(number, capacity);
            refreshTable();
        } catch (InvalidInputException | NumberFormatException ex) {
            showError(ex.getMessage());
        }
    }

    private void changeStatus(TableStatus status) {
        try {
            manager.setStatus(selectedTableNumber(), status);
            refreshTable();
        } catch (InvalidInputException ex) {
            showError(ex.getMessage());
        }
    }

    private void deleteTable() {
        try {
            int number = selectedTableNumber();

            if (!confirm("Delete Table " + number + "?")) {
                return;
            }

            manager.removeTable(number);
            refreshTable();
            clearForm();
        } catch (InvalidInputException ex) {
            showError(ex.getMessage());
        }
    }

    // ---------- Helpers ----------

    // Reload every row from the TableManager.
    public void refreshTable() {
        manager.syncStatusesFromOrders();
        int selectedNumber = -1;
        if (grid.getSelectedRow() != -1) {
            selectedNumber = (Integer) model.getValueAt(grid.getSelectedRow(), 0);
        }

        model.setRowCount(0);

        for (Table table : manager.getTables()) {
            model.addRow(new Object[]{
                    table.getNumber(), table.getCapacity(), table.getStatus()
            });
        }

        // Keep the same table selected after the list is rebuilt.
        for (int row = 0; row < model.getRowCount(); row++) {
            if ((Integer) model.getValueAt(row, 0) == selectedNumber) {
                grid.setRowSelectionInterval(row, row);
                break;
            }
        }
    }

    private int selectedTableNumber() {
        int row = grid.getSelectedRow();

        if (row == -1) {
            throw new InvalidInputException("Please select a table in the list first.");
        }
        return (Integer) model.getValueAt(row, 0);
    }

    private void fillFormFromSelection() {
        int row = grid.getSelectedRow();

        if (row != -1) {
            numberField.setText(String.valueOf(model.getValueAt(row, 0)));
            capacityField.setText(String.valueOf(model.getValueAt(row, 1)));
        }
    }

    private int readInt(JTextField field, String name) {
        String text = field.getText().trim();

        if (text.isEmpty()) {
            throw new InvalidInputException(name + " is required.");
        }

        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException ex) {
            throw new InvalidInputException(name + " must be a whole number.");
        }
    }

    private void clearForm() {
        numberField.setText("");
        capacityField.setText("");
        grid.clearSelection();
    }

    // These two are separate methods so a test can replace them.
    protected void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Manage Table", JOptionPane.ERROR_MESSAGE);
    }

    protected boolean confirm(String message) {
        return JOptionPane.showConfirmDialog(this, message, "Confirm",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    // Quick preview: run this file to see the tab on its own.
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TableManager manager = new TableManager(new services.RestaurantService());
            manager.addTable(1, 4);
            manager.addTable(2, 4);
            manager.addTable(3, 6);
            manager.addTable(4, 4);
            manager.addTable(5, 4);
            manager.addTable(6, 6);
            manager.addTable(7, 8);
            manager.addTable(8, 8);

            JFrame frame = new JFrame("Manage Table - preview");
            frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            frame.add(new ManageTablePanel(manager));
            frame.setSize(640, 420);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
