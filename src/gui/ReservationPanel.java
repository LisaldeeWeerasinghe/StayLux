
package gui;

import database.DatabaseConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.math.BigDecimal;

public class ReservationPanel extends JPanel {

    private final Color NAVY = new Color(20, 36, 59);
    private final Color BACKGROUND = new Color(241, 245, 249);

    private JTextField bookingIdField;
    private JTextField checkInField;
    private JTextField checkOutField;

    private JComboBox<String> customerBox;
    private JComboBox<String> roomBox;
    private JComboBox<String> paymentMethodBox;
    private JComboBox<String> paymentStatusBox;

    private JLabel nightsLabel;
    private JLabel totalLabel;

    private JTable bookingTable;
    private DefaultTableModel tableModel;

    public ReservationPanel() {

        setLayout(new BorderLayout(15, 15));
        setBackground(BACKGROUND);

        setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        JPanel topPanel = new JPanel();

        topPanel.setOpaque(false);

        topPanel.setLayout(
            new BoxLayout(topPanel, BoxLayout.Y_AXIS)
        );

        JLabel heading = new JLabel(
            "Reservation Management"
        );

        heading.setFont(
            new Font("Segoe UI", Font.BOLD, 30)
        );

        heading.setForeground(NAVY);

        JLabel subtitle = new JLabel(
            "Create and manage hotel reservations"
        );

        subtitle.setForeground(Color.GRAY);

        topPanel.add(heading);
        topPanel.add(Box.createVerticalStrut(5));
        topPanel.add(subtitle);
        topPanel.add(Box.createVerticalStrut(15));
        topPanel.add(createForm());

        add(topPanel, BorderLayout.NORTH);
        add(createTable(), BorderLayout.CENTER);
    }

    // Reservation Form
    private JPanel createForm() {

        JPanel panel = new JPanel(
            new BorderLayout(10, 10)
        );

        panel.setBackground(Color.WHITE);

        panel.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JPanel fields = new JPanel(
            new GridLayout(4, 2, 10, 10)
        );

        fields.setOpaque(false);

        bookingIdField = new JTextField();

        customerBox = new JComboBox<>();
        roomBox = new JComboBox<>();

        checkInField = new JTextField(
            LocalDate.now().toString()
        );

        checkOutField = new JTextField(
            LocalDate.now().plusDays(1).toString()
        );

        paymentMethodBox = new JComboBox<>(
            new String[] {"Cash", "Card"}
        );

        paymentStatusBox = new JComboBox<>(
            new String[] {"Paid", "Pending"}
        );

        bookingIdField.setToolTipText("Enter a positive booking ID");
customerBox.setToolTipText("Select a registered customer");
roomBox.setToolTipText("Select an available room");
checkInField.setToolTipText("Enter check-in date (YYYY-MM-DD)");
checkOutField.setToolTipText("Enter check-out date (YYYY-MM-DD)");
paymentMethodBox.setToolTipText("Select Cash or Card");
paymentStatusBox.setToolTipText("Select Paid or Pending");
        nightsLabel = new JLabel("0");

        nightsLabel.setFont(
            new Font("Segoe UI", Font.BOLD, 20)
        );

        fields.add(createField(
            "Booking ID", bookingIdField
        ));

        fields.add(createField(
            "Select Customer", customerBox
        ));

        fields.add(createField(
            "Select Room", roomBox
        ));

        fields.add(createField(
            "Check-in (YYYY-MM-DD)", checkInField
        ));

        fields.add(createField(
            "Check-out (YYYY-MM-DD)", checkOutField
        ));

        fields.add(createField(
            "Payment Method", paymentMethodBox
        ));

        fields.add(createField(
            "Payment Status", paymentStatusBox
        ));

        fields.add(createField(
            "Number of Nights", nightsLabel
        ));

        panel.add(fields, BorderLayout.CENTER);

        JPanel bottom = new JPanel();

        bottom.setOpaque(false);

        bottom.setLayout(
            new BoxLayout(bottom, BoxLayout.Y_AXIS)
        );

        totalLabel = new JLabel(
            "Total Amount: Rs. 0.00"
        );

        totalLabel.setFont(
            new Font("Segoe UI", Font.BOLD, 23)
        );

        totalLabel.setForeground(
            new Color(22, 163, 74)
        );

        bottom.add(totalLabel);

        JPanel buttons = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 6, 5)
        );

        buttons.setOpaque(false);

        JButton calculateButton = createButton(
            "Calculate", new Color(37, 99, 235)
        );

        JButton bookButton = createButton(
            "Make Reservation", new Color(22, 163, 74)
        );

        JButton cancelButton = createButton(
            "Cancel Reservation", new Color(220, 38, 38)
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

        calculateButton.addActionListener(
            e -> calculateAmount()
        );

        bookButton.addActionListener(
            e -> makeReservation()
        );

        cancelButton.addActionListener(
            e -> cancelReservation()
        );

        searchButton.addActionListener(
            e -> searchReservation()
        );

        clearButton.addActionListener(
            e -> clearFields()
        );

        refreshButton.addActionListener(
            e -> refreshData()
        );

        buttons.add(calculateButton);
        buttons.add(bookButton);
        buttons.add(cancelButton);
        buttons.add(searchButton);
        buttons.add(clearButton);
        buttons.add(refreshButton);

        bottom.add(buttons);

        panel.add(bottom, BorderLayout.SOUTH);

        return panel;
    }

    // Field Design
    private JPanel createField(
        String text, JComponent field
    ) {

        JPanel panel = new JPanel(
            new BorderLayout(4, 4)
        );

        panel.setOpaque(false);

        JLabel label = new JLabel(text);

        label.setFont(
            new Font("Segoe UI", Font.BOLD, 13)
        );

        label.setForeground(NAVY);

        field.setFont(
            new Font("Segoe UI", Font.PLAIN, 14)
        );

        field.setPreferredSize(
            new Dimension(180, 30)
        );

        panel.add(label, BorderLayout.NORTH);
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
            new Font("Segoe UI", Font.BOLD, 12)
        );

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

    // Reservation Table
    private JPanel createTable() {

        JPanel panel = new JPanel(
            new BorderLayout(10, 10)
        );

        panel.setBackground(Color.WHITE);

        panel.setBorder(
            BorderFactory.createEmptyBorder(12, 12, 12, 12)
        );

        JLabel title = new JLabel(
            "Reservation Records"
        );

        title.setFont(
            new Font("Segoe UI", Font.BOLD, 20)
        );

        title.setForeground(NAVY);

        String[] columns = {
            "Booking ID",
            "Customer",
            "Room ID",
            "Check-in",
            "Check-out",
            "Total (Rs.)",
            "Method",
            "Status"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(
                int row, int column
            ) {
                return false;
            }
        };

        bookingTable = new JTable(tableModel);
        bookingTable.setAutoCreateRowSorter(true);
        bookingTable.getTableHeader().setReorderingAllowed(false);

        bookingTable.setRowHeight(28);

        bookingTable.setFont(
            new Font("Segoe UI", Font.PLAIN, 13)
        );

        bookingTable.setFillsViewportHeight(true);

        bookingTable.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        bookingTable.getSelectionModel()
            .addListSelectionListener(e -> {

                int row = bookingTable.getSelectedRow();

                if (!e.getValueIsAdjusting() && row >= 0) {

                    bookingIdField.setText(
                       tableModel.getValueAt(
    bookingTable.convertRowIndexToModel(row), 0
)
                            .toString()
                    );
                }
            });

        panel.add(title, BorderLayout.NORTH);

        panel.add(
            new JScrollPane(bookingTable),
            BorderLayout.CENTER
        );

        return panel;
    }

    // Refresh All Data
    public void refreshData() {

        loadCustomers();
        loadRooms();
        loadReservations(null);
    }

    // Load Customer Dropdown
    private void loadCustomers() {

        String sql =
            "SELECT customer_id, name FROM customers "
            + "ORDER BY customer_id";

        customerBox.removeAllItems();

        try (
            Connection con =
                DatabaseConnection.getConnection();

            PreparedStatement ps =
                con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                customerBox.addItem(
                    rs.getInt("customer_id")
                    + " - "
                    + rs.getString("name")
                );
            }

        } catch (SQLException e) {

            showError(e.getMessage());
        }
    }

    // Load Bookable Rooms
    private void loadRooms() {

        String sql =
            "SELECT room_id, room_type, price "
            + "FROM rooms WHERE available = TRUE "
            + "ORDER BY room_id";

        roomBox.removeAllItems();

        try (
            Connection con =
                DatabaseConnection.getConnection();

            PreparedStatement ps =
                con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                roomBox.addItem(
                    rs.getInt("room_id")
                    + " - "
                    + rs.getString("room_type")
                    + " (Rs. "
                    + rs.getBigDecimal("price")
                    + ")"
                );
            }

        } catch (SQLException e) {

            showError(e.getMessage());
        }
    }

    // Get Selected ID
    private int getSelectedId(
        JComboBox<String> box
    ) {

        String selected =
            (String) box.getSelectedItem();

        if (selected == null) {

            throw new IllegalArgumentException(
                "Please select a customer and room!"
            );
        }

        return Integer.parseInt(
            selected.split(" - ", 2)[0]
        );
    }

    // Validate Booking ID
   private int getBookingId() {

    String input = bookingIdField.getText().trim();

    try {

        int id = Integer.parseInt(input);

        if (id <= 0) {
            throw new NumberFormatException();
        }

        return id;

    } catch (NumberFormatException e) {

        bookingIdField.requestFocusInWindow();
        bookingIdField.selectAll();

        throw new IllegalArgumentException(
            "Enter a valid positive Booking ID!"
        );
    }
}

    // Validate Dates
   
private long getNights() {

    LocalDate checkIn;
    LocalDate checkOut;

    try {
        checkIn = LocalDate.parse(
            checkInField.getText().trim()
        );
    } catch (java.time.format.DateTimeParseException e) {

        checkInField.requestFocusInWindow();
        checkInField.selectAll();

        throw new IllegalArgumentException(
            "Enter a valid check-in date (YYYY-MM-DD)!"
        );
    }

    try {
        checkOut = LocalDate.parse(
            checkOutField.getText().trim()
        );
    } catch (java.time.format.DateTimeParseException e) {

        checkOutField.requestFocusInWindow();
        checkOutField.selectAll();

        throw new IllegalArgumentException(
            "Enter a valid check-out date (YYYY-MM-DD)!"
        );
    }

    if (checkIn.isBefore(LocalDate.now())) {

        checkInField.requestFocusInWindow();

        throw new IllegalArgumentException(
            "Check-in date cannot be in the past!"
        );
    }

    if (!checkOut.isAfter(checkIn)) {

        checkOutField.requestFocusInWindow();

        throw new IllegalArgumentException(
            "Check-out must be after check-in!"
        );
    }

    return ChronoUnit.DAYS.between(
        checkIn, checkOut
    );
}


    // Display Total Amount
    private void displayAmount(
        long nights, BigDecimal total
    ) {

        nightsLabel.setText(
            String.valueOf(nights)
        );

        totalLabel.setText(
            "Total Amount: Rs. "
            + String.format("%,.2f", total)
        );
    }

    // Calculate Reservation Cost
    private void calculateAmount() {

        try {

            long nights = getNights();

            int roomId = getSelectedId(roomBox);

            String sql =
                "SELECT price FROM rooms "
                + "WHERE room_id = ? AND available = TRUE";

            try (
                Connection con =
                    DatabaseConnection.getConnection();

                PreparedStatement ps =
                    con.prepareStatement(sql)
            ) {

                ps.setInt(1, roomId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {

                        showError("Room is unavailable!");
                        return;
                    }

                    BigDecimal total =
                        rs.getBigDecimal("price")
                        .multiply(
                            BigDecimal.valueOf(nights)
                        );

                    displayAmount(nights, total);
                }
            }

        } catch (Exception e) {

            showError(
                "Unable to calculate: " + e.getMessage()
            );
        }
    }

    // Make Reservation
    private void makeReservation() {

        try {

            int bookingId = getBookingId();

            int customerId =
                getSelectedId(customerBox);

            int roomId =
                getSelectedId(roomBox);

            long nights = getNights();

            LocalDate checkIn = LocalDate.parse(
                checkInField.getText().trim()
            );

            LocalDate checkOut = LocalDate.parse(
                checkOutField.getText().trim()
            );

            String method =
                paymentMethodBox.getSelectedItem()
                    .toString();

            String status =
                paymentStatusBox.getSelectedItem()
                    .toString();

            BigDecimal total;

            try (
                Connection con =
                    DatabaseConnection.getConnection()
            ) {

                con.setAutoCommit(false);

                try {

                    // Lock Room and Read Current Price
                    String roomSql =
                        "SELECT price, available FROM rooms "
                        + "WHERE room_id = ? FOR UPDATE";

                    BigDecimal price;

                    try (
                        PreparedStatement ps =
                            con.prepareStatement(roomSql)
                    ) {

                        ps.setInt(1, roomId);

                        try (
                            ResultSet rs = ps.executeQuery()
                        ) {

                            if (!rs.next() ||
                                !rs.getBoolean("available")) {

                                throw new SQLException(
                                    "Room is unavailable!"
                                );
                            }

                            price = rs.getBigDecimal("price");
                        }
                    }

                    // Prevent Overlapping Reservations
                    String overlapSql =
                        "SELECT booking_id FROM bookings "
                        + "WHERE room_id = ? "
                        + "AND check_in_date < ? "
                        + "AND check_out_date > ? "
                        + "FOR UPDATE";

                    try (
                        PreparedStatement ps =
                            con.prepareStatement(overlapSql)
                    ) {

                        ps.setInt(1, roomId);

                        ps.setDate(
                            2, Date.valueOf(checkOut)
                        );

                        ps.setDate(
                            3, Date.valueOf(checkIn)
                        );

                        try (
                            ResultSet rs = ps.executeQuery()
                        ) {

                            if (rs.next()) {

                                throw new SQLException(
                                    "Room already booked "
                                    + "for selected dates!"
                                );
                            }
                        }
                    }

                    // Calculate Final Amount
                    total = price.multiply(
                        BigDecimal.valueOf(nights)
                    );

                    if (total.compareTo(
                        new BigDecimal("9999999999.99")
                    ) > 0) {

                        throw new SQLException(
                            "Total amount exceeds allowed limit!"
                        );
                    }

                    // Insert Booking
                    String bookingSql =
                        "INSERT INTO bookings "
                        + "(booking_id, customer_id, room_id, "
                        + "check_in_date, check_out_date, "
                        + "total_amount) "
                        + "VALUES (?, ?, ?, ?, ?, ?)";

                    try (
                        PreparedStatement ps =
                            con.prepareStatement(bookingSql)
                    ) {

                        ps.setInt(1, bookingId);
                        ps.setInt(2, customerId);
                        ps.setInt(3, roomId);

                        ps.setDate(
                            4, Date.valueOf(checkIn)
                        );

                        ps.setDate(
                            5, Date.valueOf(checkOut)
                        );

                        ps.setBigDecimal(6, total);

                        ps.executeUpdate();
                    }

                    // Insert Payment Record
                    String paymentSql =
                        "INSERT INTO payments "
                        + "(booking_id, payment_method, "
                        + "payment_status) "
                        + "VALUES (?, ?, ?)";

                    try (
                        PreparedStatement ps =
                            con.prepareStatement(paymentSql)
                    ) {

                        ps.setInt(1, bookingId);
                        ps.setString(2, method);
                        ps.setString(3, status);

                        ps.executeUpdate();
                    }

                    con.commit();

                } catch (SQLException | RuntimeException e) {

                    con.rollback();
                    throw e;
                }
            }

            displayAmount(nights, total);

            showMessage(
                "Reservation created successfully!\n"
                + "Booking ID: " + bookingId + "\n"
                + "Number of Nights: " + nights + "\n"
                + "Total Amount: Rs. "
                + String.format("%,.2f", total)
                + "\nPayment Status: " + status
            );

            clearFields();
            refreshData();

        } catch (SQLException e) {

            if (e.getErrorCode() == 1062) {

                showError("Booking ID already exists!");

            } else {

                showError(e.getMessage());
            }

        } catch (Exception e) {

            showError(
                "Invalid reservation details: "
                + e.getMessage()
            );
        }
    }

    // Load Reservations
    private void loadReservations(Integer bookingId) {

        String sql =
            "SELECT b.booking_id, c.name, b.room_id, "
            + "b.check_in_date, b.check_out_date, "
            + "b.total_amount, p.payment_method, "
            + "p.payment_status "
            + "FROM bookings b "
            + "JOIN customers c "
            + "ON b.customer_id = c.customer_id "
            + "LEFT JOIN payments p "
            + "ON b.booking_id = p.booking_id ";

        if (bookingId != null) {

            sql += "WHERE b.booking_id = ? ";
        }

        sql += "ORDER BY b.booking_id DESC";

        try (
            Connection con =
                DatabaseConnection.getConnection();

            PreparedStatement ps =
                con.prepareStatement(sql)
        ) {

            if (bookingId != null) {

                ps.setInt(1, bookingId);
            }

            try (ResultSet rs = ps.executeQuery()) {

                tableModel.setRowCount(0);

                while (rs.next()) {

                    tableModel.addRow(new Object[] {

                        rs.getInt("booking_id"),
                        rs.getString("name"),
                        rs.getInt("room_id"),
                        rs.getDate("check_in_date"),
                        rs.getDate("check_out_date"),
                        rs.getBigDecimal("total_amount"),
                        rs.getString("payment_method"),
                        rs.getString("payment_status")
                    });
                }

                if (bookingId != null &&
                    tableModel.getRowCount() == 0) {

                    showError("Reservation not found!");
                }
            }

        } catch (SQLException e) {

            showError(e.getMessage());
        }
    }

    // Search Reservation
    private void searchReservation() {

        try {

            loadReservations(getBookingId());

        } catch (IllegalArgumentException e) {

            showError("Enter a valid Booking ID!");
        }
    }

    // Cancel Reservation
    private void cancelReservation() {

        try {

            int bookingId = getBookingId();

            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Cancel reservation " + bookingId
                + "?\nThe booking and payment record "
                + "will be deleted.\n"
                + "No automatic refund will be processed.",
                "Confirm Cancellation",
                JOptionPane.YES_NO_OPTION
            );

            if (confirm != JOptionPane.YES_OPTION) {

                return;
            }

            String sql =
                "DELETE FROM bookings "
                + "WHERE booking_id = ?";

            try (
                Connection con =
                    DatabaseConnection.getConnection();

                PreparedStatement ps =
                    con.prepareStatement(sql)
            ) {

                ps.setInt(1, bookingId);

                int rows = ps.executeUpdate();

                if (rows > 0) {

                    showMessage(
                        "Reservation cancelled successfully!"
                    );

                    clearFields();
                    refreshData();

                } else {

                    showError("Reservation not found!");
                }
            }

        } catch (IllegalArgumentException e) {

            showError("Enter a valid Booking ID!");

        } catch (SQLException e) {

            showError(e.getMessage());
        }
    }

    // Clear Form
    private void clearFields() {

        bookingTable.clearSelection();

        bookingIdField.setText("");

        checkInField.setText(
            LocalDate.now().toString()
        );

        checkOutField.setText(
            LocalDate.now().plusDays(1).toString()
        );

        if (customerBox.getItemCount() > 0) {

            customerBox.setSelectedIndex(0);
        }

        if (roomBox.getItemCount() > 0) {

            roomBox.setSelectedIndex(0);
        }

        paymentMethodBox.setSelectedIndex(0);
        paymentStatusBox.setSelectedIndex(0);

        nightsLabel.setText("0");

        totalLabel.setText(
            "Total Amount: Rs. 0.00"
        );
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
