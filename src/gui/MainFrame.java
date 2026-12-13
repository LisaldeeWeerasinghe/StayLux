
package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MainFrame extends JFrame {

    private final Color NAVY = new Color(20, 36, 59);
    private final Color SIDEBAR = new Color(30, 48, 75);
    private final Color BLUE = new Color(52, 93, 157);
    private final Color BACKGROUND = new Color(241, 245, 249);

    private JPanel contentPanel;
    private CardLayout cardLayout;
    private CustomerPanel customerPanel;
    private RoomPanel roomPanel;
    private ReservationPanel reservationPanel;
    private PaymentPanel paymentPanel;
    private DashboardPanel dashboardPanel;
    private final java.util.Map<String, JButton> menuButtons =
    	    new java.util.LinkedHashMap<>();

    private String selectedMenu = "Dashboard";

    public MainFrame() {

        setTitle("Hotel Reservation Management System");
        setSize(1280, 800);
        setMinimumSize(new Dimension(1000, 650));
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(
        	    JFrame.DO_NOTHING_ON_CLOSE
        	);

        	addWindowListener(
        	    new java.awt.event.WindowAdapter() {

        	        @Override
        	        public void windowClosing(
        	            java.awt.event.WindowEvent e
        	        ) {

        	            int result =
        	                JOptionPane.showConfirmDialog(

        	                    MainFrame.this,

        	                    "Are you sure you want to exit?",

        	                    "Exit System",

        	                    JOptionPane.YES_NO_OPTION,

        	                    JOptionPane.QUESTION_MESSAGE
        	                );

        	            if (result == JOptionPane.YES_OPTION) {

        	                dispose();
        	            }
        	        }
        	    }
        	);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(createHeader(), BorderLayout.NORTH);
        add(createSidebar(), BorderLayout.WEST);

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);

        dashboardPanel = new DashboardPanel();

        contentPanel.add(dashboardPanel, "Dashboard");

        customerPanel = new CustomerPanel();

        contentPanel.add(customerPanel, "Customers");

        roomPanel = new RoomPanel();

        contentPanel.add(roomPanel, "Rooms");

        reservationPanel = new ReservationPanel();

        contentPanel.add(
            reservationPanel, "Reservations"
        );

        paymentPanel = new PaymentPanel();

        contentPanel.add(paymentPanel, "Payments");

        add(contentPanel, BorderLayout.CENTER);
        add(createFooter(), BorderLayout.SOUTH);

        cardLayout.show(contentPanel, "Dashboard");
        dashboardPanel.refreshData();
        UIStyle.styleComponents(contentPanel);
        updateSidebarSelection();
    }

    // Header
    private JPanel createHeader() {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBackground(NAVY);
        panel.setPreferredSize(new Dimension(1200, 80));

        JLabel title = new JLabel(
            "HOTEL RESERVATION MANAGEMENT SYSTEM"
        );

        title.setFont(
            new Font("Segoe UI", Font.BOLD, 24)
        );

        title.setForeground(Color.WHITE);

        title.setBorder(
            BorderFactory.createEmptyBorder(0, 25, 0, 0)
        );

        panel.add(title, BorderLayout.CENTER);

        return panel;
    }

    // Sidebar
    private JPanel createSidebar() {

        JPanel panel = new JPanel();

        panel.setBackground(SIDEBAR);
        panel.setPreferredSize(new Dimension(220, 600));

        panel.setLayout(
            new BoxLayout(panel, BoxLayout.Y_AXIS)
        );

        panel.setBorder(
            BorderFactory.createEmptyBorder(20, 12, 20, 12)
        );

        JLabel menuLabel = new JLabel("MAIN MENU");

        menuLabel.setFont(
            new Font("Segoe UI", Font.BOLD, 14)
        );

        menuLabel.setForeground(Color.LIGHT_GRAY);

        panel.add(menuLabel);
        panel.add(Box.createVerticalStrut(20));

        String[] menus = {
            "Dashboard",
            "Customers",
            "Rooms",
            "Reservations",
            "Payments"
        };

        for (String menu : menus) {

            JButton button = createMenuButton(menu);
            menuButtons.put(menu, button);

            button.addActionListener(e -> {

                selectedMenu = menu;

                updateSidebarSelection();

                cardLayout.show(contentPanel, menu);

                if (menu.equals("Dashboard")) {
                    dashboardPanel.refreshData();
                }

                if (menu.equals("Customers")) {
                    customerPanel.loadCustomers();
                }

                if (menu.equals("Rooms")) {
                    roomPanel.loadRooms();
                }

                if (menu.equals("Reservations")) {
                    reservationPanel.refreshData();
                }

                if (menu.equals("Payments")) {
                    paymentPanel.refreshData();
                }
            });

            panel.add(button);
            panel.add(Box.createVerticalStrut(10));
        }

        panel.add(Box.createVerticalGlue());

        JButton exitButton = createMenuButton("Exit");

        exitButton.setBackground(
            new Color(185, 28, 28)
        );

        exitButton.addActionListener(e -> {

            int result = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to exit?",
                "Confirm Exit",
                JOptionPane.YES_NO_OPTION
            );

            if (result == JOptionPane.YES_OPTION) {
                dispose();
            }
        });

        panel.add(exitButton);

        return panel;
    }

    // Navigation Button
    private JButton createMenuButton(String text) {

        JButton button = new JButton(text);

        button.setFont(
            new Font("Segoe UI", Font.BOLD, 16)
        );

        button.setForeground(Color.WHITE);
        button.setBackground(BLUE);

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);

        button.setHorizontalAlignment(
            SwingConstants.LEFT
        );

        button.setBorder(
            BorderFactory.createEmptyBorder(12, 15, 12, 15)
        );

        button.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 50)
        );

        button.setAlignmentX(Component.LEFT_ALIGNMENT);

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

    // Dashboard
    private JPanel createDashboard() {

        JPanel panel = new JPanel(new BorderLayout(20, 20));

        panel.setBackground(BACKGROUND);

        panel.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        JPanel topPanel = new JPanel();

        topPanel.setOpaque(false);

        topPanel.setLayout(
            new BoxLayout(topPanel, BoxLayout.Y_AXIS)
        );

        JLabel heading = new JLabel("Dashboard");

        heading.setFont(
            new Font("Segoe UI", Font.BOLD, 32)
        );

        heading.setForeground(NAVY);

        JLabel subtitle = new JLabel(
            "Welcome to Hotel Management System"
        );

        subtitle.setFont(
            new Font("Segoe UI", Font.PLAIN, 15)
        );

        subtitle.setForeground(Color.GRAY);

        topPanel.add(heading);
        topPanel.add(Box.createVerticalStrut(5));
        topPanel.add(subtitle);
        topPanel.add(Box.createVerticalStrut(25));

        JPanel cards = new JPanel(
            new GridLayout(2, 2, 15, 15)
        );

        cards.setOpaque(false);

        cards.add(createCard(
            "Total Customers", "--",
            new Color(37, 99, 235)
        ));

        cards.add(createCard(
            "Total Rooms", "--",
            new Color(13, 148, 136)
        ));

        cards.add(createCard(
            "Total Reservations", "--",
            new Color(147, 51, 234)
        ));

        cards.add(createCard(
            "Total Revenue", "--",
            new Color(217, 119, 6)
        ));

        topPanel.add(cards);

        panel.add(topPanel, BorderLayout.NORTH);

        // Recent Reservations Table
        JPanel tablePanel = new JPanel(
            new BorderLayout(10, 10)
        );

        tablePanel.setBackground(Color.WHITE);

        tablePanel.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JLabel tableTitle = new JLabel(
            "Recent Reservations"
        );

        tableTitle.setFont(
            new Font("Segoe UI", Font.BOLD, 20)
        );

        tableTitle.setForeground(NAVY);

        String[] columns = {
            "Booking ID",
            "Customer",
            "Room",
            "Total Amount",
            "Payment Status"
        };

        DefaultTableModel model =
            new DefaultTableModel(columns, 0) {

                @Override
                public boolean isCellEditable(
                    int row, int column
                ) {
                    return false;
                }
            };

        JTable table = new JTable(model);

        table.setRowHeight(30);

        table.setFont(
            new Font("Segoe UI", Font.PLAIN, 14)
        );

        table.getTableHeader().setFont(
            new Font("Segoe UI", Font.BOLD, 14)
        );

        table.setFillsViewportHeight(true);

        tablePanel.add(tableTitle, BorderLayout.NORTH);

        tablePanel.add(
            new JScrollPane(table),
            BorderLayout.CENTER
        );

        panel.add(tablePanel, BorderLayout.CENTER);

        return panel;
    }

    // Dashboard Card
    private JPanel createCard(
        String title, String value, Color color
    ) {

        JPanel card = new JPanel(new BorderLayout(5, 10));

        card.setBackground(Color.WHITE);

        card.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(
                    0, 5, 0, 0, color
                ),
                BorderFactory.createEmptyBorder(
                    15, 20, 15, 20
                )
            )
        );

        JLabel titleLabel = new JLabel(title);

        titleLabel.setFont(
            new Font("Segoe UI", Font.PLAIN, 16)
        );

        titleLabel.setForeground(Color.GRAY);

        JLabel valueLabel = new JLabel(value);

        valueLabel.setFont(
            new Font("Segoe UI", Font.BOLD, 30)
        );

        valueLabel.setForeground(color);

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    // Temporary Pages
    private JPanel createPlaceholder(String title) {

        JPanel panel = new JPanel(new GridBagLayout());

        panel.setBackground(BACKGROUND);

        JLabel label = new JLabel(title);

        label.setFont(
            new Font("Segoe UI", Font.BOLD, 30)
        );

        label.setForeground(NAVY);

        panel.add(label);

        return panel;
    }

    // Footer
    private JLabel createFooter() {

        JLabel footer = new JLabel(
            "Hotel Management System | Version 1.0",
            SwingConstants.CENTER
        );

        footer.setOpaque(true);
        footer.setBackground(NAVY);
        footer.setForeground(Color.WHITE);

        footer.setPreferredSize(
            new Dimension(1200, 35)
        );

        return footer;
    }
    
    private void updateSidebarSelection() {

        for (String menu : menuButtons.keySet()) {

            JButton button = menuButtons.get(menu);

            if (menu.equals(selectedMenu)) {

                button.setBackground(
                    new Color(37, 99, 235)
                );

            } else {

                button.setBackground(
                    new Color(30, 48, 75)
                );
            }

            button.setForeground(Color.WHITE);
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            UIStyle.applyTheme();

            MainFrame frame = new MainFrame();

            frame.setVisible(true);
        });
    }
}
