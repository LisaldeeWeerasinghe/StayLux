
package gui;

import database.DatabaseConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.math.BigDecimal;

public class PaymentPanel extends JPanel {

    private final Color NAVY = new Color(20, 36, 59);
    private final Color BACKGROUND = new Color(241, 245, 249);

    private JLabel revenueLabel;
    private JLabel pendingAmountLabel;
    private JLabel paidCountLabel;
    private JLabel pendingCountLabel;

    private JTextField bookingIdField;
    private JComboBox<String> statusBox;

    private JTable paymentTable;
    private DefaultTableModel tableModel;

    public PaymentPanel() {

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
            "Payment Management"
        );

        heading.setFont(
            new Font("Segoe UI", Font.BOLD, 30)
        );

        heading.setForeground(NAVY);

        JLabel subtitle = new JLabel(
            "Manage and monitor reservation payments"
        );

        subtitle.setForeground(Color.GRAY);

        topPanel.add(heading);
        topPanel.add(Box.createVerticalStrut(5));
        topPanel.add(subtitle);
        topPanel.add(Box.createVerticalStrut(15));

        topPanel.add(createSummaryCards());

        topPanel.add(Box.createVerticalStrut(15));

        topPanel.add(createFilterPanel());

        add(topPanel, BorderLayout.NORTH);
        add(createTable(), BorderLayout.CENTER);
    }

    // Payment Summary Cards
    private JPanel createSummaryCards() {

        JPanel panel = new JPanel(
            new GridLayout(2, 2, 12, 12)
        );

        panel.setOpaque(false);

        revenueLabel = new JLabel("Rs. 0.00");

        pendingAmountLabel = new JLabel("Rs. 0.00");

        paidCountLabel = new JLabel("0");

        pendingCountLabel = new JLabel("0");

        panel.add(createCard(
            "Total Revenue",
            revenueLabel,
            new Color(22, 163, 74)
        ));

        panel.add(createCard(
            "Pending Amount",
            pendingAmountLabel,
            new Color(217, 119, 6)
        ));

        panel.add(createCard(
            "Paid Reservations",
            paidCountLabel,
            new Color(37, 99, 235)
        ));

        panel.add(createCard(
            "Pending Reservations",
            pendingCountLabel,
            new Color(147, 51, 234)
        ));

        return panel;
    }

    // Card Design
    private JPanel createCard(
        String title, JLabel value, Color color
    ) {

        JPanel panel = new JPanel(
            new BorderLayout(5, 8)
        );

        panel.setBackground(Color.WHITE);

        panel.setBorder(
            BorderFactory.createCompoundBorder(

                BorderFactory.createMatteBorder(
                    0, 5, 0, 0, color
                ),

                BorderFactory.createEmptyBorder(
                    12, 15, 12, 15
                )
            )
        );

        JLabel titleLabel = new JLabel(title);

        titleLabel.setFont(
            new Font("Segoe UI", Font.PLAIN, 14)
        );

        titleLabel.setForeground(Color.GRAY);

        value.setFont(
            new Font("Segoe UI", Font.BOLD, 25)
        );

        value.setForeground(color);

        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(value, BorderLayout.CENTER);

        return panel;
    }

    // Search and Filter Panel
    private JPanel createFilterPanel() {

        JPanel panel = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 10, 10)
        );

        panel.setBackground(Color.WHITE);

        bookingIdField = new JTextField(8);

        bookingIdField.setFont(
            new Font("Segoe UI", Font.PLAIN, 14)
        );

        statusBox = new JComboBox<>(
            new String[] {
                "All Payments",
                "Paid",
                "Pending"
            }
        );

        JButton searchButton = createButton(
            "Search", new Color(37, 99, 235)
        );

        JButton refreshButton = createButton(
            "Refresh", new Color(13, 148, 136)
        );

        JButton detailsButton = createButton(
            "View Details", new Color(52, 93, 157)
        );

        bookingIdField.setToolTipText(
    "Enter a booking ID or leave empty for all bookings"
);

statusBox.setToolTipText(
    "Filter payments by Paid or Pending status"
);

searchButton.setToolTipText(
    "Search payment records using selected filters"
);

refreshButton.setToolTipText(
    "Reset filters and reload payment records"
);

detailsButton.setToolTipText(
    "View details of the selected payment record"
);
        searchButton.addActionListener(
            e -> searchPayments()
        );

        refreshButton.addActionListener(e -> {

            bookingIdField.setText("");
            statusBox.setSelectedIndex(0);

            refreshData();
        });

        detailsButton.addActionListener(
            e -> viewPaymentDetails()
        );

        panel.add(new JLabel("Booking ID:"));
        panel.add(bookingIdField);

        panel.add(new JLabel("Status:"));
        panel.add(statusBox);

        panel.add(searchButton);
        panel.add(refreshButton);
        panel.add(detailsButton);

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
            new Font("Segoe UI", Font.BOLD, 13)
        );

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

    // Payment Table
    private JPanel createTable() {

        JPanel panel = new JPanel(
            new BorderLayout(10, 10)
        );

        panel.setBackground(Color.WHITE);

        panel.setBorder(
            BorderFactory.createEmptyBorder(12, 12, 12, 12)
        );

        JLabel title = new JLabel("Payment Records");

        title.setFont(
            new Font("Segoe UI", Font.BOLD, 20)
        );

        title.setForeground(NAVY);

        String[] columns = {

            "Booking ID",
            "Customer Name",
            "Room ID",
            "Total Amount (Rs.)",
            "Payment Method",
            "Payment Status"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(
                int row, int column
            ) {
                return false;
            }
        };

        paymentTable = new JTable(tableModel);
        paymentTable.setAutoCreateRowSorter(true);
paymentTable.getTableHeader().setReorderingAllowed(false);

        paymentTable.setRowHeight(30);

        paymentTable.setFont(
            new Font("Segoe UI", Font.PLAIN, 13)
        );

        paymentTable.getTableHeader().setFont(
            new Font("Segoe UI", Font.BOLD, 13)
        );

        paymentTable.setFillsViewportHeight(true);

        paymentTable.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        paymentTable.getSelectionModel()
            .addListSelectionListener(e -> {

                int row = paymentTable.getSelectedRow();

                if (!e.getValueIsAdjusting() && row >= 0) {

                    bookingIdField.setText(
    tableModel.getValueAt(
        paymentTable.convertRowIndexToModel(row), 0
    ).toString()
);
                }
            });

        panel.add(title, BorderLayout.NORTH);

        panel.add(
            new JScrollPane(paymentTable),
            BorderLayout.CENTER
        );

        return panel;
    }

    // Refresh Payment Data
    public void refreshData() {

        bookingIdField.setText("");
        statusBox.setSelectedIndex(0);

        loadSummary();
        loadPayments(null, "All Payments");
    }

    // Load Payment Summary
    private void loadSummary() {

        String sql =
            "SELECT "
            + "COALESCE(SUM(CASE "
            + "WHEN p.payment_status = 'Paid' "
            + "THEN b.total_amount ELSE 0 END), 0) "
            + "AS revenue, "

            + "COALESCE(SUM(CASE "
            + "WHEN p.payment_status = 'Pending' "
            + "THEN b.total_amount ELSE 0 END), 0) "
            + "AS pending_amount, "

            + "COUNT(CASE WHEN "
            + "p.payment_status = 'Paid' "
            + "THEN 1 END) AS paid_count, "

            + "COUNT(CASE WHEN "
            + "p.payment_status = 'Pending' "
            + "THEN 1 END) AS pending_count "

            + "FROM payments p "
            + "JOIN bookings b "
            + "ON p.booking_id = b.booking_id";

        try (
            Connection con =
                DatabaseConnection.getConnection();

            PreparedStatement ps =
                con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery()
        ) {

            if (rs.next()) {

                revenueLabel.setText(
                    formatMoney(
                        rs.getBigDecimal("revenue")
                    )
                );

                pendingAmountLabel.setText(
                    formatMoney(
                        rs.getBigDecimal("pending_amount")
                    )
                );

                paidCountLabel.setText(
                    String.valueOf(
                        rs.getInt("paid_count")
                    )
                );

                pendingCountLabel.setText(
                    String.valueOf(
                        rs.getInt("pending_count")
                    )
                );
            }

        } catch (SQLException e) {

            revenueLabel.setText("--");
            pendingAmountLabel.setText("--");
            paidCountLabel.setText("--");
            pendingCountLabel.setText("--");

            showError(e.getMessage());
        }
    }

    // Load Payment Records
    private void loadPayments(
        Integer bookingId, String status
    ) {

        String sql =
            "SELECT b.booking_id, c.name, "
            + "b.room_id, b.total_amount, "
            + "p.payment_method, p.payment_status "

            + "FROM payments p "

            + "JOIN bookings b "
            + "ON p.booking_id = b.booking_id "

            + "JOIN customers c "
            + "ON b.customer_id = c.customer_id "

            + "WHERE 1 = 1 ";

        if (bookingId != null) {

            sql += "AND b.booking_id = ? ";
        }

        if (!"All Payments".equals(status)) {

            sql += "AND p.payment_status = ? ";
        }

        sql += "ORDER BY b.booking_id DESC";

        try (
            Connection con =
                DatabaseConnection.getConnection();

            PreparedStatement ps =
                con.prepareStatement(sql)
        ) {

            int index = 1;

            if (bookingId != null) {

                ps.setInt(index++, bookingId);
            }

            if (!"All Payments".equals(status)) {

                ps.setString(index, status);
            }

            try (ResultSet rs = ps.executeQuery()) {

                tableModel.setRowCount(0);

                while (rs.next()) {

                    tableModel.addRow(new Object[] {

                        rs.getInt("booking_id"),

                        rs.getString("name"),

                        rs.getInt("room_id"),

                        rs.getBigDecimal("total_amount"),

                        rs.getString("payment_method"),

                        rs.getString("payment_status")
                    });
                }
            }

        } catch (SQLException e) {

            tableModel.setRowCount(0);

            showError(e.getMessage());
        }
    }

    // Search Payments
   private void searchPayments() {

    try {

        Integer bookingId = null;

        String input =
            bookingIdField.getText().trim();

        if (!input.isEmpty()) {

            bookingId = Integer.parseInt(input);

            if (bookingId <= 0) {
                throw new IllegalArgumentException();
            }
        }

        String status =
            statusBox.getSelectedItem().toString();

        loadPayments(bookingId, status);

    } catch (IllegalArgumentException e) {

        showError("Enter a valid positive Booking ID!");

        bookingIdField.requestFocusInWindow();
        bookingIdField.selectAll();
    }
}

    // View Payment Details
    private void viewPaymentDetails() {

        int row = paymentTable.getSelectedRow();

        if (row < 0) {

            showError(
                "Please select a payment record!"
            );

            return;
        }
       row = paymentTable.convertRowIndexToModel(row);
        String details =
            "HOTEL RESERVATION PAYMENT SUMMARY\n"
            + "---------------------------------------\n\n"

            + "Booking ID: "
            + tableModel.getValueAt(row, 0) + "\n\n"

            + "Customer: "
            + tableModel.getValueAt(row, 1) + "\n\n"

            + "Room ID: "
            + tableModel.getValueAt(row, 2) + "\n\n"

            + "Total Amount: "
            + formatMoney(
                (BigDecimal) tableModel.getValueAt(row, 3)
            ) + "\n\n"

            + "Payment Method: "
            + tableModel.getValueAt(row, 4) + "\n\n"

            + "Payment Status: "
            + tableModel.getValueAt(row, 5) + "\n\n"

            + "---------------------------------------";

        JOptionPane.showMessageDialog(
            this,
            details,
            "Payment Summary",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    // Format Currency
    private String formatMoney(BigDecimal amount) {

        return "Rs. " + String.format("%,.2f", amount);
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
