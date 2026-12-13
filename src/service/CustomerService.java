
package service;

import model.Customer;
import database.DatabaseConnection;
import java.sql.*;
import java.util.Scanner;

public class CustomerService {

    // Add Customer
    public void addCustomer(Scanner input) {

        System.out.println("\n--- ADD CUSTOMER ---");

        System.out.print("Enter Customer ID: ");
        int id = input.nextInt();
        input.nextLine();
        
        if (id <= 0) {
        System.out.println("Invalid Customer ID!");
        return;
        }

        if (findCustomerById(id) != null) {
            System.out.println("Customer ID Already Exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = input.nextLine();

        System.out.print("Enter Phone: ");
        String phone = input.nextLine();

        System.out.print("Enter Email: ");
        String email = input.nextLine();
        
        if (name.trim().isEmpty()) {
        System.out.println("Customer Name Cannot Be Empty!");
        return;
        }

        if (!phone.matches("[0-9]{10}")) {
        System.out.println("Invalid Phone Number!");
        return;
        }

        if (!email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
        System.out.println("Invalid Email Address!");
        return;
        }

        String sql = "INSERT INTO customers "
                + "(customer_id, name, phone, email) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, phone);
            ps.setString(4, email);

            ps.executeUpdate();

            System.out.println("Customer Added Successfully!");

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // View Customers
    public void viewCustomers() {

        System.out.println("\n--- CUSTOMER DETAILS ---");

        String sql = "SELECT * FROM customers";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Customer ID: "
                        + rs.getInt("customer_id"));

                System.out.println("Name: "
                        + rs.getString("name"));

                System.out.println("Phone: "
                        + rs.getString("phone"));

                System.out.println("Email: "
                        + rs.getString("email"));

                System.out.println("------------------------");
            }

            if (!found) {
                System.out.println("No Customers Available!");
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // Find Customer
    public Customer findCustomerById(int id) {

        String sql = "SELECT * FROM customers "
                + "WHERE customer_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Customer(
                        rs.getInt("customer_id"),
                        rs.getString("name"),
                        rs.getString("phone"),
                        rs.getString("email")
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

    // Search Customer
    public void searchCustomer(Scanner input) {

        System.out.print("Enter Customer ID: ");
        int id = input.nextInt();

        Customer customer = findCustomerById(id);

        if (customer == null) {
            System.out.println("Customer Not Found!");
            return;
        }

        System.out.println("Customer ID: "
                + customer.getCustomerId());

        System.out.println("Name: "
                + customer.getName());

        System.out.println("Phone: "
                + customer.getPhone());

        System.out.println("Email: "
                + customer.getEmail());
    }

    // Update Customer
    public void updateCustomer(Scanner input) {

        System.out.print("Enter Customer ID: ");
        int id = input.nextInt();
        input.nextLine();

        if (findCustomerById(id) == null) {
            System.out.println("Customer Not Found!");
            return;
        }

        System.out.print("Enter New Name: ");
        String name = input.nextLine();

        System.out.print("Enter New Phone: ");
        String phone = input.nextLine();

        System.out.print("Enter New Email: ");
        String email = input.nextLine();

        if (name.trim().isEmpty()) {
        System.out.println("Customer Name Cannot Be Empty!");
        return;
        }

        if (!phone.matches("[0-9]{10}")) {
        System.out.println("Invalid Phone Number!");
        return;
        }

        if (!email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
        System.out.println("Invalid Email Address!");
        return;
        }


        String sql = "UPDATE customers SET "
                + "name = ?, phone = ?, email = ? "
                + "WHERE customer_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, email);
            ps.setInt(4, id);

            ps.executeUpdate();

            System.out.println("Customer Updated Successfully!");

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // Delete Customer
    public void deleteCustomer(Scanner input,
                               BookingService bookingService) {

        System.out.print("Enter Customer ID: ");
        int id = input.nextInt();

        if (bookingService.hasCustomerBooking(id)) {

            System.out.println(
                "Cannot delete customer with reservations!"
            );

            return;
        }

        String sql = "DELETE FROM customers "
                + "WHERE customer_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Customer Deleted Successfully!");
            } else {
                System.out.println("Customer Not Found!");
            }

        } catch (SQLIntegrityConstraintViolationException e) {

            System.out.println(
                "Cannot delete customer with reservations!"
            );

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // Total Customers
    public int getTotalCustomers() {

        String sql = "SELECT COUNT(*) FROM customers";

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
