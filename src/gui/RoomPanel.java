
package gui;

import database.DatabaseConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.math.BigDecimal;

public class RoomPanel extends JPanel {

    private final Color NAVY = new Color(20, 36, 59);
    private final Color BACKGROUND = new Color(241, 245, 249);

    private JTextField idField;
    private JTextField typeField;
    private JTextField priceField;

    private JComboBox<String> availabilityBox;

    private JTable roomTable;
    private DefaultTableModel tableModel;

    public RoomPanel() {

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

        JLabel heading = new JLabel("Room Management");

        heading.setFont(
            new Font("Segoe UI", Font.BOLD, 30)
        );

        heading.setForeground(NAVY);

        JLabel subtitle = new JLabel(
            "Manage hotel rooms and availability"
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

    // Room Form
    private JPanel createForm() {

        JPanel panel = new JPanel(
            new BorderLayout(15, 15)
        );

        panel.setBackground(Color.WHITE);

        panel.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        JPanel fields = new JPanel(
            new GridLayout(2, 2, 15, 15)
        );

        fields.setOpaque(false);

        idField = new JTextField();
typeField = new JTextField();
priceField = new JTextField();

idField.setToolTipText(
    "Enter a unique positive room ID"
);

typeField.setToolTipText(
    "Enter the room type, e.g. Single or Double"
);

priceField.setToolTipText(
    "Enter a positive price with up to 2 decimal places"
);

        availabilityBox.setToolTipText(
    "Select the current room availability"
);

        fields.add(createField("Room ID", idField));
        fields.add(createField("Room Type", typeField));
        fields.add(createField("Price Per Night (Rs.)", priceField));
        fields.add(createField("Availability", availabilityBox));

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

        addButton.addActionListener(e -> addRoom());
        updateButton.addActionListener(e -> updateRoom());
        deleteButton.addActionListener(e -> deleteRoom());
        searchButton.addActionListener(e -> searchRoom());
        clearButton.addActionListener(e -> clearFields());
        refreshButton.addActionListener(e -> loadRooms());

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
        String label, JComponent field
    ) {

        JPanel panel = new JPanel(
            new BorderLayout(5, 5)
        );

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

    // Room Table
    private JPanel createTable() {

        JPanel panel = new JPanel(
            new BorderLayout(10, 10)
        );

        panel.setBackground(Color.WHITE);

        panel.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JLabel title = new JLabel("Room Records");

        title.setFont(
            new Font("Segoe UI", Font.BOLD, 20)
        );

        title.setForeground(NAVY);

        String[] columns = {
            "Room ID",
            "Room Type",
            "Price Per Night (Rs.)",
            "Availability"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
public Class<?> getColumnClass(int column) {
    switch (column) {
        case 0: return Integer.class;
        case 2: return BigDecimal.class;
        default: return String.class;
    }
}

            @Override
            public boolean isCellEditable(
                int row, int column
            ) {
                return false;
            }
        };

        roomTable = new JTable(tableModel);
roomTable.setAutoCreateRowSorter(true);

        roomTable.setRowHeight(30);

        roomTable.setFont(
            new Font("Segoe UI", Font.PLAIN, 14)
        );

        roomTable.getTableHeader().setFont(
            new Font("Segoe UI", Font.BOLD, 14)
        );

        roomTable.setFillsViewportHeight(true);

        roomTable.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        roomTable.getSelectionModel()
            .addListSelectionListener(e -> {

                if (!e.getValueIsAdjusting()) {

                   int row = roomTable.getSelectedRow();

if (row >= 0) {

    row = roomTable.convertRowIndexToModel(row);

                        idField.setText(
                            tableModel.getValueAt(row, 0)
                                .toString()
                        );

                        typeField.setText(
                            tableModel.getValueAt(row, 1)
                                .toString()
                        );

                        priceField.setText(
                            tableModel.getValueAt(row, 2)
                                .toString()
                        );

                        availabilityBox.setSelectedItem(
                            tableModel.getValueAt(row, 3)
                                .toString()
                        );
                    }
                }
            });

        panel.add(title, BorderLayout.NORTH);

        panel.add(
            new JScrollPane(roomTable),
            BorderLayout.CENTER
        );

        return panel;
    }

    // Validate Room ID
    private int getRoomId() {

        int id = Integer.parseInt(
            idField.getText().trim()
        );

        if (id <= 0) {

            throw new IllegalArgumentException(
                "Room ID must be positive!"
            );
        }

        return id;
    }

    // Get Room Price
    private BigDecimal getPrice() {

        BigDecimal price = new BigDecimal(
            priceField.getText().trim()
        );

        if (price.signum() <= 0 ||
            price.scale() > 2 ||
            price.compareTo(
                new BigDecimal("9999999999.99")
            ) > 0) {

            throw new IllegalArgumentException(
                "Enter a valid positive room price!"
            );
        }

        return price;
    }

    // Validate Room Details
    private boolean validateFields() {

    try {
        getRoomId();

    } catch (IllegalArgumentException e) {

        showError("Enter a valid positive Room ID!");
        idField.requestFocusInWindow();
        idField.selectAll();
        return false;
    }

    String type = typeField.getText().trim();

    if (type.isEmpty() || type.length() > 50) {

        showError("Enter a valid Room Type!");
        typeField.requestFocusInWindow();
        typeField.selectAll();
        return false;
    }

    try {
        getPrice();

    } catch (IllegalArgumentException e) {

        showError(
            "Enter a valid positive price with up to 2 decimal places!"
        );

        priceField.requestFocusInWindow();
        priceField.selectAll();
        return false;
    }

    return true;
}

    // Get Availability
    private boolean isAvailable() {

        return "Available".equals(
            availabilityBox.getSelectedItem()
        );
    }

    // Load All Rooms
    public void loadRooms() {

        String sql =
            "SELECT * FROM rooms ORDER BY room_id";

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

                    rs.getInt("room_id"),

                    rs.getString("room_type"),

                    rs.getBigDecimal("price"),

                    rs.getBoolean("available")
                        ? "Available"
                        : "Unavailable"
                });
            }

        } catch (SQLException e) {

            showError(
                "Unable to load rooms: " + e.getMessage()
            );
        }
    }

    // Add Room
    private void addRoom() {

        if (!validateFields()) {
            return;
        }

        String sql =
            "INSERT INTO rooms "
            + "(room_id, room_type, price, available) "
            + "VALUES (?, ?, ?, ?)";

        try (
            Connection con =
                DatabaseConnection.getConnection();

            PreparedStatement ps =
                con.prepareStatement(sql)
        ) {

            ps.setInt(1, getRoomId());

            ps.setString(
                2, typeField.getText().trim()
            );

            ps.setBigDecimal(3, getPrice());
            ps.setBoolean(4, isAvailable());

            ps.executeUpdate();

            showMessage("Room added successfully!");

            clearFields();
            loadRooms();

        } catch (SQLException e) {

            if (e.getErrorCode() == 1062) {

                showError("Room ID already exists!");

            } else {

                showError(e.getMessage());
            }
        }
    }

    // Update Room
    private void updateRoom() {

        if (!validateFields()) {
            return;
        }

        String sql =
            "UPDATE rooms SET "
            + "room_type = ?, price = ?, available = ? "
            + "WHERE room_id = ?";

        try (
            Connection con =
                DatabaseConnection.getConnection();

            PreparedStatement ps =
                con.prepareStatement(sql)
        ) {

            ps.setString(
                1, typeField.getText().trim()
            );

            ps.setBigDecimal(2, getPrice());
            ps.setBoolean(3, isAvailable());
            ps.setInt(4, getRoomId());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                showMessage("Room updated successfully!");

                clearFields();
                loadRooms();

            } else {

                showError("Room not found!");
            }

        } catch (SQLException e) {

            showError(e.getMessage());
        }
    }

    // Delete Room
    private void deleteRoom() {

        try {

            int id = getRoomId();

            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete room "
                    + id + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
            );

            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }

            String sql =
                "DELETE FROM rooms WHERE room_id = ?";

            try (
                Connection con =
                    DatabaseConnection.getConnection();

                PreparedStatement ps =
                    con.prepareStatement(sql)
            ) {

                ps.setInt(1, id);

                int rows = ps.executeUpdate();

                if (rows > 0) {

                    showMessage("Room deleted successfully!");

                    clearFields();
                    loadRooms();

                } else {

                    showError("Room not found!");
                }
            }

        } catch (IllegalArgumentException e) {

            showError("Enter a valid Room ID!");

        } catch (SQLException e) {

            if (e.getErrorCode() == 1451) {

                showError(
                    "Cannot delete room with existing reservations!"
                );

            } else {

                showError(e.getMessage());
            }
        }
    }

    // Search Room
    private void searchRoom() {

    String keyword = JOptionPane.showInputDialog(
        this,
        "Enter Room ID, Type or Availability:",
        "Search Room",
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
        "SELECT * FROM rooms "
        + "WHERE CAST(room_id AS CHAR) = ? "
        + "OR room_type LIKE ? "
        + "OR (available = 1 AND LOWER(?) = 'available') "
        + "OR (available = 0 AND LOWER(?) = 'unavailable') "
        + "ORDER BY room_id";

    try (
        Connection con =
            DatabaseConnection.getConnection();

        PreparedStatement ps =
            con.prepareStatement(sql)
    ) {

        ps.setString(1, keyword);
        ps.setString(2, "%" + keyword + "%");
        ps.setString(3, keyword);
        ps.setString(4, keyword);

        try (ResultSet rs = ps.executeQuery()) {

            clearFields();
            tableModel.setRowCount(0);

            int count = 0;

            while (rs.next()) {

                tableModel.addRow(new Object[] {
                    rs.getInt("room_id"),
                    rs.getString("room_type"),
                    rs.getBigDecimal("price"),
                    rs.getBoolean("available")
                        ? "Available"
                        : "Unavailable"
                });

                count++;
            }

            if (count == 0) {
                showError("No matching rooms found!");
            } else {
                showMessage(count + " room(s) found!");
            }
        }

    } catch (SQLException e) {

        showError("Unable to search rooms: "
            + e.getMessage());
    }
}
    // Clear Input Fields
    private void clearFields() {

        roomTable.clearSelection();

        idField.setText("");
        typeField.setText("");
        priceField.setText("");

        availabilityBox.setSelectedIndex(0);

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
                "Database connection failed. Please try again."
            );

        } else {

            showError(
                "Unable to " + operation + ". Please try again."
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
