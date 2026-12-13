
package gui;

import database.DatabaseConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DashboardPanel extends JPanel {

    private final Color NAVY = new Color(20, 36, 59);
    private final Color BACKGROUND = new Color(241, 245, 249);

    private JLabel customersLabel = new JLabel("--");
    private JLabel roomsLabel = new JLabel("--");
    private JLabel bookingsLabel = new JLabel("--");
    private JLabel revenueLabel = new JLabel("--");

    private JLabel availableLabel = new JLabel("--");
    private JLabel unavailableLabel = new JLabel("--");

    private JLabel paidLabel = new JLabel("--");
    private JLabel pendingLabel = new JLabel("--");

    private JLabel connectionLabel = new JLabel("Not connected");
    private JLabel lastUpdatedLabel = new JLabel("");

    private JProgressBar paidBar = new JProgressBar(0, 100);
    private JProgressBar pendingBar = new JProgressBar(0, 100);

    public DashboardPanel() {

        setLayout(new BorderLayout(15, 15));
        setBackground(BACKGROUND);

        setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        add(createHeader(), BorderLayout.NORTH);

        JPanel content = new JPanel();

        content.setOpaque(false);

        content.setLayout(
            new BoxLayout(content, BoxLayout.Y_AXIS)
        );

        JPanel statisticsPanel = createStatistics();
        statisticsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        content.add(statisticsPanel);

        content.add(Box.createVerticalStrut(20));

        JPanel paymentPanel = createPaymentOverview();
        paymentPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        content.add(paymentPanel);

        add(content, BorderLayout.CENTER);
        add(createFooter(), BorderLayout.SOUTH);
    }

    // Dashboard Header
    private JPanel createHeader() {

        JPanel panel = new JPanel(
            new BorderLayout(10, 10)
        );

        panel.setOpaque(false);

        JPanel titles = new JPanel();

        titles.setOpaque(false);

        titles.setLayout(
            new BoxLayout(titles, BoxLayout.Y_AXIS)
        );

        JLabel heading = new JLabel("Dashboard");

        heading.setFont(
            new Font("Segoe UI", Font.BOLD, 32)
        );

        heading.setForeground(NAVY);

        JLabel subtitle = new JLabel(
            "Welcome to the Hotel Reservation Management System"
        );

        subtitle.setFont(
            new Font("Segoe UI", Font.PLAIN, 14)
        );

        subtitle.setForeground(Color.GRAY);

        titles.add(heading);
        titles.add(Box.createVerticalStrut(5));
        titles.add(subtitle);

        JButton refreshButton = new JButton("Refresh");
        
        refreshButton.setMnemonic(
        	    java.awt.event.KeyEvent.VK_R
        	);

        	refreshButton.setToolTipText(
        	    "Refresh dashboard statistics (Alt + R)"
        	);

        refreshButton.setBackground(
            new Color(37, 99, 235)
        );

        refreshButton.setForeground(Color.WHITE);

        refreshButton.setFont(
            new Font("Segoe UI", Font.BOLD, 14)
        );

        refreshButton.setFocusPainted(false);
        refreshButton.setBorderPainted(false);
        refreshButton.setOpaque(true);

        refreshButton.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        refreshButton.addActionListener(
            e -> refreshData()
        );

        panel.add(titles, BorderLayout.CENTER);
        panel.add(refreshButton, BorderLayout.EAST);

        return panel;
    }

    // Statistics Cards
    private JPanel createStatistics() {

        JPanel panel = new JPanel(
            new GridLayout(2, 3, 15, 15)
        );

        panel.setOpaque(false);

        panel.add(createCard(
            "Total Customers",
            customersLabel,
            new Color(37, 99, 235)
        ));

        panel.add(createCard(
            "Total Rooms",
            roomsLabel,
            new Color(13, 148, 136)
        ));

        panel.add(createCard(
            "Total Reservations",
            bookingsLabel,
            new Color(147, 51, 234)
        ));

        panel.add(createCard(
            "Total Revenue",
            revenueLabel,
            new Color(22, 163, 74)
        ));

        panel.add(createCard(
            "Bookable Rooms",
            availableLabel,
            new Color(8, 145, 178)
        ));

        panel.add(createCard(
            "Unavailable Rooms",
            unavailableLabel,
            new Color(220, 38, 38)
        ));

        return panel;
    }

    // Individual Card Design
    private JPanel createCard(
        String title, JLabel value, Color color
    ) {

        JPanel panel = new JPanel(
            new BorderLayout(5, 12)
        );

        panel.setBackground(Color.WHITE);

        panel.setBorder(
            BorderFactory.createCompoundBorder(

                BorderFactory.createMatteBorder(
                    0, 5, 0, 0, color
                ),

                BorderFactory.createEmptyBorder(
                    20, 15, 20, 15
                )
            )
        );

        JLabel titleLabel = new JLabel(title);
        
        String tooltip = switch (title) {
        case "Total Customers" ->
            "Total number of registered customers.";
        case "Total Rooms" ->
            "Total number of hotel rooms.";
        case "Total Reservations" ->
            "Total number of recorded reservations.";
        case "Total Revenue" ->
            "Total revenue from paid reservations.";
        case "Bookable Rooms" ->
            "Rooms marked as available for booking.";
        case "Unavailable Rooms" ->
            "Rooms marked as unavailable.";
        default -> title;
    };

    panel.setToolTipText(tooltip);
    titleLabel.setToolTipText(tooltip);
    value.setToolTipText(tooltip);

        titleLabel.setFont(
            new Font("Segoe UI", Font.PLAIN, 14)
        );

        titleLabel.setForeground(Color.GRAY);

        value.setFont(
            new Font("Segoe UI", Font.BOLD, 24)
        );

        value.setForeground(color);

        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(value, BorderLayout.CENTER);

        return panel;
    }

    // Payment Overview
    private JPanel createPaymentOverview() {

        JPanel panel = new JPanel();

        panel.setBackground(Color.WHITE);

        panel.setLayout(
            new BoxLayout(panel, BoxLayout.Y_AXIS)
        );

        panel.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        JLabel title = new JLabel("Payment Overview");

        title.setFont(
            new Font("Segoe UI", Font.BOLD, 22)
        );

        title.setForeground(NAVY);

        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(title);
        panel.add(Box.createVerticalStrut(20));

        panel.add(createProgressRow(
            "Paid Reservations",
            paidLabel,
            paidBar,
            new Color(22, 163, 74)
        ));

        panel.add(Box.createVerticalStrut(20));

        panel.add(createProgressRow(
            "Pending Reservations",
            pendingLabel,
            pendingBar,
            new Color(217, 119, 6)
        ));

        return panel;
    }

    // Progress Bar Design
    private JPanel createProgressRow(
        String title,
        JLabel count,
        JProgressBar bar,
        Color color
    ) {

        JPanel panel = new JPanel(
            new BorderLayout(5, 8)
        );

        panel.setOpaque(false);
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel labels = new JPanel(
            new BorderLayout()
        );

        labels.setOpaque(false);

        JLabel text = new JLabel(title);

        text.setFont(
            new Font("Segoe UI", Font.BOLD, 14)
        );

        count.setFont(
            new Font("Segoe UI", Font.BOLD, 16)
        );

        count.setForeground(color);

        labels.add(text, BorderLayout.WEST);
        labels.add(count, BorderLayout.EAST);

        bar.setForeground(color);

        bar.setBackground(
            new Color(226, 232, 240)
        );

        bar.setBorderPainted(false);
        bar.setStringPainted(true);

        bar.setPreferredSize(
            new Dimension(200, 22)
        );

        panel.add(labels, BorderLayout.NORTH);
        panel.add(bar, BorderLayout.CENTER);

        return panel;
    }

    // Database Status Footer
    private JPanel createFooter() {

        JPanel panel = new JPanel(
            new BorderLayout()
        );

        panel.setOpaque(false);

        connectionLabel.setFont(
            new Font("Segoe UI", Font.BOLD, 13)
        );

        lastUpdatedLabel.setForeground(Color.GRAY);

        panel.add(connectionLabel, BorderLayout.WEST);
        panel.add(lastUpdatedLabel, BorderLayout.EAST);

        return panel;
    }

    // Load Live Database Statistics
    public void refreshData() {

        String sql =
            "SELECT "

            + "(SELECT COUNT(*) FROM customers) "
            + "AS total_customers, "

            + "(SELECT COUNT(*) FROM rooms) "
            + "AS total_rooms, "

            + "(SELECT COUNT(*) FROM bookings) "
            + "AS total_bookings, "

            + "(SELECT COUNT(*) FROM rooms "
            + "WHERE available = TRUE) "
            + "AS available_rooms, "

            + "(SELECT COUNT(*) FROM rooms "
            + "WHERE available = FALSE) "
            + "AS unavailable_rooms, "

            + "(SELECT COUNT(*) FROM payments "
            + "WHERE payment_status = 'Paid') "
            + "AS paid_count, "

            + "(SELECT COUNT(*) FROM payments "
            + "WHERE payment_status = 'Pending') "
            + "AS pending_count, "

            + "(SELECT COALESCE(SUM(b.total_amount), 0) "
            + "FROM bookings b JOIN payments p "
            + "ON b.booking_id = p.booking_id "
            + "WHERE p.payment_status = 'Paid') "
            + "AS total_revenue";

        try (
            Connection con =
                DatabaseConnection.getConnection();

            PreparedStatement ps =
                con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery()
        ) {

            if (rs.next()) {

                customersLabel.setText(
                    String.valueOf(
                        rs.getInt("total_customers")
                    )
                );

                roomsLabel.setText(
                    String.valueOf(
                        rs.getInt("total_rooms")
                    )
                );

                bookingsLabel.setText(
                    String.valueOf(
                        rs.getInt("total_bookings")
                    )
                );

                availableLabel.setText(
                    String.valueOf(
                        rs.getInt("available_rooms")
                    )
                );

                unavailableLabel.setText(
                    String.valueOf(
                        rs.getInt("unavailable_rooms")
                    )
                );

                revenueLabel.setText(
                    "Rs. " + String.format(
                        "%,.2f",
                        rs.getBigDecimal("total_revenue")
                    )
                );

                int paid = rs.getInt("paid_count");
                int pending = rs.getInt("pending_count");

                paidLabel.setText(
                    String.valueOf(paid)
                );

                pendingLabel.setText(
                    String.valueOf(pending)
                );

                int total = paid + pending;

                int paidPercentage = total == 0
                    ? 0
                    : (int) Math.round(
                        paid * 100.0 / total
                    );

                int pendingPercentage = total == 0
                    ? 0
                    : 100 - paidPercentage;

                paidBar.setValue(paidPercentage);
                pendingBar.setValue(pendingPercentage);

                paidBar.setString(
                    paidPercentage + "%"
                );

                pendingBar.setString(
                    pendingPercentage + "%"
                );

                connectionLabel.setText(
                    "Database Connected"
                );

                connectionLabel.setForeground(
                    new Color(22, 163, 74)
                );

                DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern(
                        "yyyy-MM-dd HH:mm:ss"
                    );

                lastUpdatedLabel.setText(
                    "Last Updated: "
                    + LocalDateTime.now().format(formatter)
                );
            }

        } catch (SQLException | NullPointerException e) {

            resetStatistics();

            connectionLabel.setText(
                "Database Connection / Query Error"
            );

            connectionLabel.setForeground(Color.RED);

            JOptionPane.showMessageDialog(
                this,
                "Unable to load dashboard data.\n"
                		+ "Please check your MySQL server and "
                		+ "database connection settings, then try again.",
                "Database Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Reset Statistics on Error
    private void resetStatistics() {

        customersLabel.setText("--");
        roomsLabel.setText("--");
        bookingsLabel.setText("--");
        revenueLabel.setText("--");

        availableLabel.setText("--");
        unavailableLabel.setText("--");

        paidLabel.setText("--");
        pendingLabel.setText("--");

        paidBar.setValue(0);
        pendingBar.setValue(0);

        paidBar.setString("--");
        pendingBar.setString("--");

        lastUpdatedLabel.setText("");
    }
}
