
package service;

import model.Room;
import database.DatabaseConnection;
import java.sql.*;
import java.util.Scanner;

public class RoomService {

    // Add Room
    public void addRoom(Scanner input) {

        System.out.println("\n--- ADD ROOM ---");

        System.out.print("Enter Room ID: ");
        int id = input.nextInt();
        input.nextLine();

        if (id <= 0) {
        System.out.println("Invalid Room ID!");
        return;
        }


        if (findRoomById(id) != null) {
            System.out.println("Room ID Already Exists!");
            return;
        }

        System.out.print("Enter Room Type: ");
        String type = input.nextLine();

        if (type.trim().isEmpty()) {
        System.out.println("Room Type Cannot Be Empty!");
        return;
        }

        System.out.print("Enter Room Price: ");
        double price = input.nextDouble();

        if (!Double.isFinite(price) || price <= 0) {
            System.out.println("Invalid Room Price!");
            return;
        }

        System.out.print("Available (true/false): ");
        boolean available = input.nextBoolean();

        String sql = "INSERT INTO rooms "
                + "(room_id, room_type, price, available) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, type);
            ps.setDouble(3, price);
            ps.setBoolean(4, available);

            ps.executeUpdate();

            System.out.println("Room Added Successfully!");

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // View Rooms
    public void viewRooms() {

        System.out.println("\n--- ROOM DETAILS ---");

        String sql = "SELECT * FROM rooms";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Room ID: "
                        + rs.getInt("room_id"));

                System.out.println("Room Type: "
                        + rs.getString("room_type"));

                System.out.println("Price: "
                        + rs.getDouble("price"));

                System.out.println("Available: "
                        + rs.getBoolean("available"));

                System.out.println("------------------------");
            }

            if (!found) {
                System.out.println("No Rooms Available!");
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // Find Room
    public Room findRoomById(int id) {

        String sql = "SELECT * FROM rooms "
                + "WHERE room_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Room(
                        rs.getInt("room_id"),
                        rs.getString("room_type"),
                        rs.getDouble("price"),
                        rs.getBoolean("available")
                    );
                }
            }

        } catch (SQLException e) {
            throw new IllegalStateException(
                "Database Error: " + e.getMessage(), e
            );
        }

        return null;
    }

    // Update Room
    public void updateRoom(Scanner input) {

        System.out.println("\n--- UPDATE ROOM ---");

        System.out.print("Enter Room ID: ");
        int id = input.nextInt();
        input.nextLine();

        if (findRoomById(id) == null) {
            System.out.println("Room Not Found!");
            return;
        }

        System.out.print("Enter New Room Type: ");
        String type = input.nextLine();

        System.out.print("Enter New Room Price: ");
        double price = input.nextDouble();

        if (!Double.isFinite(price) || price <= 0) {
            System.out.println("Invalid Room Price!");
            return;
        }

        String sql = "UPDATE rooms SET "
                + "room_type = ?, price = ? "
                + "WHERE room_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, type);
            ps.setDouble(2, price);
            ps.setInt(3, id);

            ps.executeUpdate();

            System.out.println("Room Updated Successfully!");

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // Delete Room
    public void deleteRoom(Scanner input,
                           BookingService bookingService) {

        System.out.println("\n--- DELETE ROOM ---");

        System.out.print("Enter Room ID: ");
        int id = input.nextInt();

        if (bookingService.hasRoomBooking(id)) {

            System.out.println(
                "Cannot delete room with reservations!"
            );

            return;
        }

        String sql = "DELETE FROM rooms "
                + "WHERE room_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Room Deleted Successfully!");
            } else {
                System.out.println("Room Not Found!");
            }

        } catch (SQLIntegrityConstraintViolationException e) {

            System.out.println(
                "Cannot delete room with reservations!"
            );

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // Total Rooms
    public int getTotalRooms() {

        String sql = "SELECT COUNT(*) FROM rooms";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            throw new IllegalStateException(
                "Database Error: " + e.getMessage(), e
            );
        }

        return 0;
    }
}
