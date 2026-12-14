
package gui;

import database.DatabaseConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class CustomerPanel extends JPanel {

    private final Color NAVY = new Color(20, 36, 59);
    private final Color BACKGROUND = new Color(241, 245, 249);

    private JTextField idField;
    private JTextField nameField;
    private JTextField phoneField;
    private JTextField emailField;

    private JTable customerTable;
    private DefaultTableModel tableModel;

    public CustomerPanel() {

        setLayout(new BorderLayout(15, 15));
        setBackground(BACKGROUND);

        setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        JPanel topPanel = new JPanel();
        topPanel.setOpaque(false);

        topPanel.setLayout(
            new BoxLayout(topPanel, BoxLayout.Y_AXIS)
        );

        JLabel heading = new JLabel("Customer Management");

        heading.setFont(
            new Font("Segoe UI", Font.BOLD, 30)
        );

        heading.setForeground(NAVY);

        JLabel subtitle = new JLabel(
            "Manage hotel customer information"
        );

        subtitle.setForeground(Color.GRAY);

        topPanel.add(heading);
        topPanel.add(Box.createVerticalStrut(5));
        topPanel.add(subtitle);
        topPanel.add(Box.createVerticalStrut(20));

        topPanel.add(createForm());

        add(topPanel, BorderLayout.NORTH);
        add(createTable(), BorderLayout.CENTER);
    }

    // Customer Form
    private JPanel createForm() {

        JPanel panel = new JPanel(new BorderLayout(15, 15));

        panel.setBackground(Color.WHITE);

        panel.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        JPanel fields = new JPanel(
            new GridLayout(2, 2, 15, 15)
        );

        fields.setOpaque(false);

idField = new JTextField();
nameField = new JTextField();
phoneField = new JTextField();
emailField = new JTextField();

idField.setToolTipText(
    "Enter a unique positive customer ID"
);

nameField.setToolTipText(
    "Enter the customer's full name"
);

phoneField.setToolTipText(
    "Enter a 10-digit phone number"
);

emailField.setToolTipText(
    "Enter a valid email address"
);

        fields.add(createField("Customer ID", idField));
        fields.add(createField("Full Name", nameField));
        fields.add(createField("Phone Number", phoneField));
        fields.add(createField("Email Address", emailField));

        panel.add(fields, BorderLayout.CENTER);

        JPanel buttons = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 8, 5)
        );

        buttons.setOpaque(false);

        JButton addButton = createButton(
            "Add", new Color(22, 163, 74)
        );

        JButton updateButton = createButton(
            "Update", new Color(37, 99, 235)
        );

        JButton deleteButton = createButton(
            "Delete", new Color(220, 38, 38)
        );

        JButton searchButton = createButton(
            "Search", new Color(217, 119, 6)
        );

        JButton clearButton = createButton(
            "Clear", new Color(100, 116, 139)
        );

        JButton refreshButton = createButton(
            "Refresh", new Color(13, 148, 136)
        );

        addButton.addActionListener(e -> addCustomer());
        updateButton.addActionListener(e -> updateCustomer());
        deleteButton.addActionListener(e -> deleteCustomer());
        searchButton.addActionListener(e -> searchCustomer());
        clearButton.addActionListener(e -> clearFields());
        refreshButton.addActionListener(e -> loadCustomers());

        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);
        buttons.add(searchButton);
        buttons.add(clearButton);
        buttons.add(refreshButton);

        panel.add(buttons, BorderLayout.SOUTH);

        return panel;
    }

    // Input Field Design
    private JPanel createField(
        String label, JTextField field
    ) {

        JPanel panel = new JPanel(new BorderLayout(5, 5));

        panel.setOpaque(false);

        JLabel text = new JLabel(label);

        text.setFont(
            new Font("Segoe UI", Font.BOLD, 14)
        );

        text.setForeground(NAVY);

        field.setFont(
            new Font("Segoe UI", Font.PLAIN, 15)
        );

        field.setPreferredSize(
            new Dimension(200, 35)
        );

        panel.add(text, BorderLayout.NORTH);
        panel.add(field, BorderLayout.CENTER);

        return panel;
    }

    // Button Design
    private JButton createButton(
        String text, Color color
    ) {

        JButton button = new JButton(text);

        button.setBackground(color);
        button.setForeground(Color.WHITE);

        button.setFont(
            new Font("Segoe UI", Font.BOLD, 14)
        );

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);

        button.setPreferredSize(
            new Dimension(90, 35)
        );

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

    // Customer Table
    private JPanel createTable() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        panel.setBackground(Color.WHITE);

        panel.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JLabel title = new JLabel("Customer Records");

        title.setFont(
            new Font("Segoe UI", Font.BOLD, 20)
        );

        title.setForeground(NAVY);

        String[] columns = {
            "Customer ID", "Full Name",
            "Phone Number", "Email Address"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(
                int row, int column
            ) {
                return false;
            }
        };

        customerTable = new JTable(tableModel);
        customerTable.setAutoCreateRowSorter(true);

        customerTable.setRowHeight(30);

        customerTable.setFont(
            new Font("Segoe UI", Font.PLAIN, 14)
        );

        customerTable.getTableHeader().setFont(
            new Font("Segoe UI", Font.BOLD, 14)
        );

        customerTable.setFillsViewportHeight(true);

        customerTable.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        customerTable.getSelectionModel()
            .addListSelectionListener(e -> {

                if (!e.getValueIsAdjusting()) {

                   int row = customerTable.getSelectedRow();

                   if (row >= 0) {

         row = customerTable.convertRowIndexToModel(row);

                        idField.setText(
                            tableModel.getValueAt(row, 0)
                                .toString()
                        );

                        nameField.setText(
                            tableModel.getValueAt(row, 1)
                                .toString()
                        );

                        phoneField.setText(
                            tableModel.getValueAt(row, 2)
                                .toString()
                        );

                        emailField.setText(
                            tableModel.getValueAt(row, 3)
                                .toString()
                        );
                    }
                }
            });

        panel.add(title, BorderLayout.NORTH);

        panel.add(
            new JScrollPane(customerTable),
            BorderLayout.CENTER
        );

        return panel;
    }

    // Validate Customer ID
    private int getCustomerId() {

        int id = Integer.parseInt(
            idField.getText().trim()
        );

        if (id <= 0) {
            throw new IllegalArgumentException(
                "Customer ID must be positive!"
            );
        }

        return id;
    }

    // Validate Customer Details
    private boolean validateFields() {

    try {
        getCustomerId();
    } catch (IllegalArgumentException e) {

        showError("Enter a valid positive Customer ID!");
        idField.requestFocusInWindow();
        idField.selectAll();
        return false;
    }

    String name = nameField.getText().trim();
    String phone = phoneField.getText().trim();
    String email = emailField.getText().trim();

    if (name.isEmpty() || name.length() > 100) {

        showError("Enter a valid customer name!");
        nameField.requestFocusInWindow();
        nameField.selectAll();
        return false;
    }

    if (!phone.matches("[0-9]{10}")) {

        showError("Phone number must contain 10 digits!");
        phoneField.requestFocusInWindow();
        phoneField.selectAll();
        return false;
    }

    if (email.length() > 100 ||
        !email.matches(
            "^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$"
        )) {

        showError("Enter a valid email address!");
        emailField.requestFocusInWindow();
        emailField.selectAll();
        return false;
    }

    return true;
} 
    // Load All Customers
    public void loadCustomers() {

        String sql =
            "SELECT * FROM customers ORDER BY customer_id";

        try (
            Connection con =
                DatabaseConnection.getConnection();

            PreparedStatement ps =
                con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery()
        ) {

            tableModel.setRowCount(0);

            while (rs.next()) {

                tableModel.addRow(new Object[] {
                    rs.getInt("customer_id"),
                    rs.getString("name"),
                    rs.getString("phone"),
                    rs.getString("email")
                });
            }

        } catch (SQLException e) {

            showError("Unable to load customers: "
                + e.getMessage());
        }
    }

    // Add Customer
    private void addCustomer() {

        if (!validateFields()) {
            return;
        }

        String sql =
            "INSERT INTO customers "
            + "(customer_id, name, phone, email) "
            + "VALUES (?, ?, ?, ?)";

        try (
            Connection con =
                DatabaseConnection.getConnection();

            PreparedStatement ps =
                con.prepareStatement(sql)
        ) {

            ps.setInt(1, getCustomerId());
            ps.setString(2, nameField.getText().trim());
            ps.setString(3, phoneField.getText().trim());
            ps.setString(4, emailField.getText().trim());

            ps.executeUpdate();

            showMessage("Customer added successfully!");

            clearFields();
            loadCustomers();

        } catch (SQLException e) {

            if (e.getErrorCode() == 1062) {

                showError("Customer ID already exists!");

            } else {

                showError(e.getMessage());
            }
        }
    }

    // Update Customer
    private void updateCustomer() {

        if (!validateFields()) {
            return;
        }

        String sql =
            "UPDATE customers "
            + "SET name = ?, phone = ?, email = ? "
            + "WHERE customer_id = ?";

        try (
            Connection con =
                DatabaseConnection.getConnection();

            PreparedStatement ps =
                con.prepareStatement(sql)
        ) {

            ps.setString(1, nameField.getText().trim());
            ps.setString(2, phoneField.getText().trim());
            ps.setString(3, emailField.getText().trim());
            ps.setInt(4, getCustomerId());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                showMessage("Customer updated successfully!");

                clearFields();
                loadCustomers();

            } else {

                showError("Customer not found!");
            }

        } catch (SQLException e) {

            showError(e.getMessage());
        }
    }

    // Delete Customer
    private void deleteCustomer() {

        try {

            int id = getCustomerId();

            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete customer "
                    + id + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
            );

            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }

            String sql =
                "DELETE FROM customers WHERE customer_id = ?";

            try (
                Connection con =
                    DatabaseConnection.getConnection();

                PreparedStatement ps =
                    con.prepareStatement(sql)
            ) {

                ps.setInt(1, id);

                int rows = ps.executeUpdate();

                if (rows > 0) {

                    showMessage("Customer deleted successfully!");

                    clearFields();
                    loadCustomers();

                } else {

                    showError("Customer not found!");
                }
            }

        } catch (IllegalArgumentException e) {

            showError("Enter a valid Customer ID!");

        } catch (SQLException e) {

            if (e.getErrorCode() == 1451) {

                showError(
                    "Cannot delete customer with existing reservations!"
                );

            } else {

                showError(e.getMessage());
            }
        }
    }

    // Search Customer
    private void searchCustomer() {

    String keyword = JOptionPane.showInputDialog(
        this,
        "Enter Customer ID, Name, Phone or Email:",
        "Search Customer",
        JOptionPane.QUESTION_MESSAGE
    );

    if (keyword == null) {
        return;
    }

    keyword = keyword.trim();

    if (keyword.isEmpty()) {
        showError("Please enter a search keyword!");
        return;
    }

    String sql =
        "SELECT * FROM customers "
        + "WHERE CAST(customer_id AS CHAR) = ? "
        + "OR name LIKE ? "
        + "OR phone LIKE ? "
        + "OR email LIKE ? "
        + "ORDER BY customer_id";

    try (
        Connection con =
            DatabaseConnection.getConnection();

        PreparedStatement ps =
            con.prepareStatement(sql)
    ) {

        ps.setString(1, keyword);
        ps.setString(2, "%" + keyword + "%");
        ps.setString(3, "%" + keyword + "%");
        ps.setString(4, "%" + keyword + "%");

        try (ResultSet rs = ps.executeQuery()) {

            clearFields();
            tableModel.setRowCount(0);

            int count = 0;

            while (rs.next()) {

                tableModel.addRow(new Object[] {
                    rs.getInt("customer_id"),
                    rs.getString("name"),
                    rs.getString("phone"),
                    rs.getString("email")
                });

                count++;
            }

            if (count == 0) {
                showError("No matching customers found!");
            } else {
                showMessage(
                    count + " customer(s) found!"
                );
            }
        }

    } catch (SQLException e) {

        showError("Unable to search customers: "
            + e.getMessage());
    }
}

    // Clear Input Fields
    private void clearFields() {

        customerTable.clearSelection();

        idField.setText("");
        nameField.setText("");
        phoneField.setText("");
        emailField.setText("");

        idField.requestFocusInWindow();
    }
// Handle Database Errors
    private void handleDatabaseError(
        String operation, SQLException e
    ) {

        System.err.println(
            operation + ": " + e.getMessage()
        );

        String state = e.getSQLState();

        if (state != null && state.startsWith("08")) {

            showError(
                "Database connection failed. "
                + "Please check the connection and try again."
            );

        } else {

            showError(
                "Unable to " + operation
                + ". Please try again."
            );
        }
    }
    // Success Message
    private void showMessage(String message) {

        JOptionPane.showMessageDialog(
            this,
            message,
            "Success",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    // Error Message
    private void showError(String message) {

        JOptionPane.showMessageDialog(
            this,
            message,
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
    }
}
