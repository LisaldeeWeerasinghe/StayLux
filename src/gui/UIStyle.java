
package gui;

import javax.swing.*;
import javax.swing.table.JTableHeader;
import javax.swing.plaf.FontUIResource;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Enumeration;

public final class UIStyle {

    public static final Color NAVY =
        new Color(20, 36, 59);

    public static final Color SIDEBAR =
        new Color(30, 48, 75);

    public static final Color BLUE =
        new Color(52, 93, 157);

    public static final Color BACKGROUND =
        new Color(241, 245, 249);

    private UIStyle() {
    }

    // Global Application Theme
    public static void applyTheme() {

        try {

            UIManager.setLookAndFeel(
                UIManager.getCrossPlatformLookAndFeelClassName()
            );

        } catch (Exception e) {

            System.out.println(
                "Default theme will be used."
            );
        }

        FontUIResource font = new FontUIResource(
            "Segoe UI", Font.PLAIN, 14
        );

        Enumeration<Object> keys =
            UIManager.getDefaults().keys();

        while (keys.hasMoreElements()) {

            Object key = keys.nextElement();

            if (UIManager.get(key)
                    instanceof FontUIResource) {

                UIManager.put(key, font);
            }
        }

        UIManager.put(
            "Panel.background", BACKGROUND
        );

        UIManager.put(
            "OptionPane.background", Color.WHITE
        );

        UIManager.put(
            "TextField.background", Color.WHITE
        );

        UIManager.put(
            "ComboBox.background", Color.WHITE
        );

        UIManager.put(
            "Table.selectionBackground",
            new Color(219, 234, 254)
        );

        UIManager.put(
            "Table.selectionForeground", NAVY
        );

        UIManager.put(
            "ScrollPane.background", Color.WHITE
        );
    }

    // Professional Table Styling
    public static void styleTable(JTable table) {

        table.setFont(
            new Font("Segoe UI", Font.PLAIN, 14)
        );

        table.setRowHeight(32);

        table.setBackground(Color.WHITE);
        table.setForeground(NAVY);

        table.setSelectionBackground(
            new Color(219, 234, 254)
        );

        table.setSelectionForeground(NAVY);

        table.setShowVerticalLines(false);
        table.setShowHorizontalLines(true);

        table.setGridColor(
            new Color(226, 232, 240)
        );

        table.setIntercellSpacing(
            new Dimension(0, 1)
        );

        table.setFillsViewportHeight(true);

        JTableHeader header = table.getTableHeader();

        header.setFont(
            new Font("Segoe UI", Font.BOLD, 13)
        );

        header.setBackground(NAVY);
        header.setForeground(Color.WHITE);
        header.setOpaque(true);

        header.setPreferredSize(
            new Dimension(0, 38)
        );

        header.setReorderingAllowed(false);
    }

    // Input Field Styling
    public static void styleTextField(
        JTextField field
    ) {

        field.setFont(
            new Font("Segoe UI", Font.PLAIN, 14)
        );

        field.setForeground(NAVY);
        field.setBackground(Color.WHITE);

        field.setBorder(
            BorderFactory.createCompoundBorder(

                BorderFactory.createLineBorder(
                    new Color(203, 213, 225)
                ),

                BorderFactory.createEmptyBorder(
                    5, 10, 5, 10
                )
            )
        );
    }

    // Button Hover Effect
    public static void addHoverEffect(
        JButton button
    ) {

        Color normal = button.getBackground();

        Color hover = normal.brighter();

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);

        button.addMouseListener(
            new MouseAdapter() {

                @Override
                public void mouseEntered(MouseEvent e) {

                    if (button.isEnabled()) {
                        button.setBackground(hover);
                    }
                }

                @Override
                public void mouseExited(MouseEvent e) {

                    button.setBackground(normal);
                }
            }
        );
    }

    // Apply Styling to Existing Components
    public static void styleComponents(
        Container container
    ) {

        for (Component component :
                container.getComponents()) {

            if (component instanceof JTable) {

                styleTable((JTable) component);

            } else if (component instanceof JTextField) {

                styleTextField(
                    (JTextField) component
                );

            } else if (component instanceof JButton) {

                addHoverEffect(
                    (JButton) component
                );
            }

            if (component instanceof Container
                    && !(component instanceof JTable)
                    && !(component instanceof JComboBox)
                    && !(component instanceof JScrollBar)) {

                styleComponents(
                    (Container) component
                );
            }
        }
    }
}
