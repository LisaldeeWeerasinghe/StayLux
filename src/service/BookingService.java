
package service;

import model.Customer;
import model.Room;
import database.DatabaseConnection;

import java.sql.*;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.time.format.DateTimeParseException;

public class BookingService {

    // Make Reservation
    public void makeReservation(
            Scanner input,
            CustomerService customerService,
            RoomService roomService) {

        System.out.println("\n--- MAKE RESERVATION ---");

        System.out.print("Enter Booking ID: ");
        int bookingId = input.nextInt();

        if (bookingId <= 0) {
        System.out.println("Invalid Booking ID!");
        return;
        }


        if (recordExists(
                "SELECT 1 FROM bookings WHERE booking_id = ?",
                bookingId)) {

            System.out.println("Booking ID Already Exists!");
            return;
        }

        System.out.print("Enter Customer ID: ");
        int customerId = input.nextInt();

        Customer customer =
                customerService.findCustomerById(customerId);

        if (customer == null) {
            System.out.println("Customer Not Found!");
            return;
        }

        System.out.print("Enter Room ID: ");
        int roomId = input.nextInt();
        input.nextLine();

        Room room = roomService.findRoomById(roomId);

        if (room == null) {
            System.out.println("Room Not Found!");
            return;
        }

        if (!room.isAvailable()) {
            System.out.println("Room is Unavailable!");
            return;
        }

        LocalDate checkIn;
        LocalDate checkOut;

        try {

            System.out.print("Check-in Date (YYYY-MM-DD): ");
            checkIn = LocalDate.parse(input.nextLine());

            System.out.print("Check-out Date (YYYY-MM-DD): ");
            checkOut = LocalDate.parse(input.nextLine());

        } catch (DateTimeParseException e) {

            System.out.println("Invalid Date Format!");
            return;
        }

        if (checkIn.isBefore(LocalDate.now())) {

            System.out.println(
                "Check-in Date Cannot Be in the Past!"
            );

            return;
        }
        
        if (!checkOut.isAfter(checkIn)) {

            System.out.println(
                "Check-out must be after check-in!"
            );
            return;
        }

        long nights = ChronoUnit.DAYS.between(
                checkIn, checkOut);

        double totalAmount = nights * room.getPrice();

        System.out.println("\n--- PAYMENT METHOD ---");
        System.out.println("1. Cash");
        System.out.println("2. Card");
        System.out.print("Enter Choice: ");

        int method = input.nextInt();

        if (method != 1 && method != 2) {
            System.out.println("Invalid Payment Method!");
            return;
        }

        String paymentMethod =
                method == 1 ? "Cash" : "Card";

        System.out.println("\n--- PAYMENT STATUS ---");
        System.out.println("1. Paid");
        System.out.println("2. Pending");
        System.out.print("Enter Choice: ");

        int status = input.nextInt();

        if (status != 1 && status != 2) {
            System.out.println("Invalid Payment Status!");
            return;
        }

        String paymentStatus =
                status == 1 ? "Paid" : "Pending";

        String bookingSql =
            "INSERT INTO bookings "
            + "(booking_id, customer_id, room_id, "
            + "check_in_date, check_out_date, total_amount) "
            + "VALUES (?, ?, ?, ?, ?, ?)";

        String paymentSql =
            "INSERT INTO payments "
            + "(booking_id, payment_method, payment_status) "
            + "VALUES (?, ?, ?)";

        try (Connection con =
                DatabaseConnection.getConnection()) {

            con.setAutoCommit(false);

            try {

                // Lock room during reservation
                try (PreparedStatement lock =
                        con.prepareStatement(
                            "SELECT available FROM rooms "
                            + "WHERE room_id = ? FOR UPDATE")) {

                    lock.setInt(1, roomId);

                    try (ResultSet rs = lock.executeQuery()) {

                        if (!rs.next()
                                || !rs.getBoolean("available")) {

                            con.rollback();
                            System.out.println(
                                "Room is Unavailable!"
                            );
                            return;
                        }
                    }
                }

                // Check overlapping reservations
                String overlapSql =
                    "SELECT booking_id FROM bookings "
                    + "WHERE room_id = ? "
                    + "AND check_in_date < ? "
                    + "AND check_out_date > ?";

                try (PreparedStatement ps =
                        con.prepareStatement(overlapSql)) {

                    ps.setInt(1, roomId);
                    ps.setDate(2, Date.valueOf(checkOut));
                    ps.setDate(3, Date.valueOf(checkIn));

                    try (ResultSet rs = ps.executeQuery()) {

                        if (rs.next()) {

                            con.rollback();

                            System.out.println(
                                "Room Already Booked "
                                + "for Selected Dates!"
                            );

                            return;
                        }
                    }
                }

                // Save booking
                try (PreparedStatement ps =
                        con.prepareStatement(bookingSql)) {

                    ps.setInt(1, bookingId);
                    ps.setInt(2, customerId);
                    ps.setInt(3, roomId);
                    ps.setDate(4, Date.valueOf(checkIn));
                    ps.setDate(5, Date.valueOf(checkOut));
                    ps.setDouble(6, totalAmount);

                    ps.executeUpdate();
                }

                // Save payment
                try (PreparedStatement ps =
                        con.prepareStatement(paymentSql)) {

                    ps.setInt(1, bookingId);
                    ps.setString(2, paymentMethod);
                    ps.setString(3, paymentStatus);

                    ps.executeUpdate();
                }

                con.commit();

                System.out.println(
                    "\nReservation Made Successfully!"
                );

                System.out.println("\n--- BOOKING BILL ---");
                System.out.println("Booking ID: " + bookingId);
                System.out.println("Customer: " + customer.getName());
                System.out.println("Room: " + room.getRoomType());
                System.out.println("Check-in: " + checkIn);
                System.out.println("Check-out: " + checkOut);
                System.out.println("Total Nights: " + nights);

                System.out.printf(
                    "Total Amount: Rs. %.2f%n", totalAmount
                );

                System.out.println(
                    "Payment Method: " + paymentMethod
                );

                System.out.println(
                    "Payment Status: " + paymentStatus
                );

            } catch (SQLException e) {

                con.rollback();
                throw e;
            }

        } catch (SQLException e) {

            System.out.println(
                "Database Error: " + e.getMessage()
            );
        }
    }

    // View Reservations
    public void viewBookings() {

        System.out.println("\n--- RESERVATION DETAILS ---");

        displayBookings(null);
    }

    // Search Reservation
    public void searchBooking(Scanner input) {

        System.out.print("Enter Booking ID: ");
        int id = input.nextInt();

        displayBookings(id);
    }

    // Display Reservation Details
    private void displayBookings(Integer id) {

        String sql =
            "SELECT b.*, c.name, r.room_type, "
            + "p.payment_method, p.payment_status "
            + "FROM bookings b "
            + "JOIN customers c "
            + "ON b.customer_id = c.customer_id "
            + "JOIN rooms r "
            + "ON b.room_id = r.room_id "
            + "JOIN payments p "
            + "ON b.booking_id = p.booking_id";

        if (id != null) {
            sql += " WHERE b.booking_id = ?";
        }

        try (Connection con =
                DatabaseConnection.getConnection();

             PreparedStatement ps =
                con.prepareStatement(sql)) {

            if (id != null) {
                ps.setInt(1, id);
            }

            try (ResultSet rs = ps.executeQuery()) {

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    System.out.println("Booking ID: "
                        + rs.getInt("booking_id"));

                    System.out.println("Customer: "
                        + rs.getString("name"));

                    System.out.println("Room ID: "
                        + rs.getInt("room_id"));

                    System.out.println("Room Type: "
                        + rs.getString("room_type"));

                    System.out.println("Check-in: "
                        + rs.getDate("check_in_date"));

                    System.out.println("Check-out: "
                        + rs.getDate("check_out_date"));

                    System.out.println("Total Amount: Rs. "
                        + rs.getBigDecimal("total_amount"));

                    System.out.println("Payment Method: "
                        + rs.getString("payment_method"));

                    System.out.println("Payment Status: "
                        + rs.getString("payment_status"));

                    System.out.println("------------------------");
                }

                if (!found) {
                    System.out.println("No Reservations Found!");
                }
            }

        } catch (SQLException e) {

            System.out.println(
                "Database Error: " + e.getMessage()
            );
        }
    }

    // Cancel Reservation
    public void cancelReservation(Scanner input) {

        System.out.println("\n--- CANCEL RESERVATION ---");

        System.out.print("Enter Booking ID: ");
        int id = input.nextInt();

        String sql =
            "DELETE FROM bookings WHERE booking_id = ?";

        try (Connection con =
                DatabaseConnection.getConnection();

             PreparedStatement ps =
                con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                    "Reservation Cancelled Successfully!"
                );

            } else {

                System.out.println("Booking Not Found!");
            }

        } catch (SQLException e) {

            System.out.println(
                "Database Error: " + e.getMessage()
            );
        }
    }

    // View Payment Details
    public void viewPaymentDetails() {

        System.out.println("\n--- PAYMENT DETAILS ---");

        String sql =
            "SELECT p.*, b.total_amount, c.name "
            + "FROM payments p "
            + "JOIN bookings b "
            + "ON p.booking_id = b.booking_id "
            + "JOIN customers c "
            + "ON b.customer_id = c.customer_id";

        try (Connection con =
                DatabaseConnection.getConnection();

             PreparedStatement ps =
                con.prepareStatement(sql);

             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Booking ID: "
                    + rs.getInt("booking_id"));

                System.out.println("Customer: "
                    + rs.getString("name"));

                System.out.println("Amount: Rs. "
                    + rs.getBigDecimal("total_amount"));

                System.out.println("Payment Method: "
                    + rs.getString("payment_method"));

                System.out.println("Payment Status: "
                    + rs.getString("payment_status"));

                System.out.println("------------------------");
            }

            if (!found) {
                System.out.println("No Payment Records!");
            }

        } catch (SQLException e) {

            System.out.println(
                "Database Error: " + e.getMessage()
            );
        }
    }

    // Check Existing Records
    private boolean recordExists(String sql, int id) {

        try (Connection con =
                DatabaseConnection.getConnection();

             PreparedStatement ps =
                con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                return rs.next();
            }

        } catch (SQLException e) {

            throw new IllegalStateException(
                "Database Error: " + e.getMessage(), e
            );
        }
    }

    // Check Customer Reservations
    public boolean hasCustomerBooking(int customerId) {

        return recordExists(
            "SELECT 1 FROM bookings WHERE customer_id = ?",
            customerId
        );
    }

    // Check Room Reservations
    public boolean hasRoomBooking(int roomId) {

        return recordExists(
            "SELECT 1 FROM bookings WHERE room_id = ?",
            roomId
        );
    }

    // Dashboard
    public void viewDashboard(
            CustomerService customerService,
            RoomService roomService) {

        String sql =
            "SELECT COUNT(*) AS total_bookings, "
            + "SUM(CASE WHEN p.payment_status = 'Paid' "
            + "THEN 1 ELSE 0 END) AS paid_count, "
            + "SUM(CASE WHEN p.payment_status = 'Pending' "
            + "THEN 1 ELSE 0 END) AS pending_count, "
            + "SUM(CASE WHEN p.payment_status = 'Paid' "
            + "THEN b.total_amount ELSE 0 END) AS revenue, "
            + "SUM(CASE WHEN p.payment_status = 'Pending' "
            + "THEN b.total_amount ELSE 0 END) AS pending_amount "
            + "FROM bookings b "
            + "JOIN payments p "
            + "ON b.booking_id = p.booking_id";

        try (Connection con =
                DatabaseConnection.getConnection();

             PreparedStatement ps =
                con.prepareStatement(sql);

             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                System.out.println(
                    "\n================================"
                );

                System.out.println(
                    "   HOTEL MANAGEMENT DASHBOARD"
                );

                System.out.println(
                    "================================"
                );

                System.out.println("Total Customers: "
                    + customerService.getTotalCustomers());

                System.out.println("Total Rooms: "
                    + roomService.getTotalRooms());

                System.out.println("Total Reservations: "
                    + rs.getInt("total_bookings"));

                System.out.println("Paid Reservations: "
                    + rs.getInt("paid_count"));

                System.out.println("Pending Reservations: "
                    + rs.getInt("pending_count"));

                System.out.printf(
                    "Total Revenue: Rs. %.2f%n",
                    rs.getDouble("revenue")
                );

                System.out.printf(
                    "Pending Payments: Rs. %.2f%n",
                    rs.getDouble("pending_amount")
                );

                System.out.println(
                    "================================"
                );
            }

        } catch (SQLException e) {

            System.out.println(
                "Database Error: " + e.getMessage()
            );
        }
    }
}
