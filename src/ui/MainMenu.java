
package ui;

import java.util.Scanner;

import service.CustomerService;
import service.RoomService;
import service.BookingService;
import java.util.InputMismatchException;

public class MainMenu {

    public void displayMenu() {

        Scanner input = new Scanner(System.in);

        CustomerService customerService =
                new CustomerService();

        RoomService roomService =
                new RoomService();

        BookingService bookingService =
                new BookingService();

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println(" HOTEL RESERVATION MANAGEMENT ");
            System.out.println("================================");

            System.out.println("1. Add Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Add Room");
            System.out.println("4. View Rooms");
            System.out.println("5. Make Reservation");
            System.out.println("6. View Reservations");
            System.out.println("7. Cancel Reservation");
            System.out.println("8. View Payment Details");
            System.out.println("9. Search Customer");
            System.out.println("10. Search Reservation");
            System.out.println("11. Update Customer");
            System.out.println("12. Update Room");
            System.out.println("13. Delete Customer");
            System.out.println("14. Delete Room");
            System.out.println("15. View Dashboard");
            System.out.println("16. Exit");

            System.out.println("================================");
            System.out.print("Enter your choice: ");

            try {
                choice = input.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                input.nextLine();
                choice = 0;
                continue;
            }
            
            try {
            switch (choice) {

                case 1:
                    customerService.addCustomer(input);
                    break;

                case 2:
                    customerService.viewCustomers();
                    break;

                case 3:
                    roomService.addRoom(input);
                    break;

                case 4:
                    roomService.viewRooms();
                    break;

                case 5:
                    bookingService.makeReservation(
                        input,
                        customerService,
                        roomService
                    );
                    break;

                case 6:
                    bookingService.viewBookings();
                    break;

                case 7:
                    bookingService.cancelReservation(input);
                    break;

                case 8:
                    bookingService.viewPaymentDetails();
                    break;

                case 9:
                    customerService.searchCustomer(input);
                    break;

                case 10:
                     bookingService.searchBooking(input);
                     break;

                case 11:
                     customerService.updateCustomer(input);
                     break;

                case 12:
                     roomService.updateRoom(input);
                     break;

                case 13:
                     customerService.deleteCustomer(
                     input, bookingService
                );
                break;

                case 14:
                     roomService.deleteRoom(
                     input, bookingService
                );
                break;

                case 15:
                     bookingService.viewDashboard(
                     customerService, roomService
                );
                break;

                case 16:
                     System.out.println("Thank You!");
                break;

                default:
                    System.out.println("Invalid Choice!");
            }

            } catch (InputMismatchException e) {

                   System.out.println(
                       "Invalid Input! Please enter correct details."
            );

              input.nextLine();

            } catch (IllegalStateException e) {

                   System.out.println(
                        "System Error: " + e.getMessage()
            );
            }


        } while (choice != 16);
    }
}
