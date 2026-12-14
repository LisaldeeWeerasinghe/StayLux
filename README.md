# StayLux – Hotel Reservation Management System

Version 1.0

## 1. Project Overview

StayLux is a Java-based Hotel Reservation Management System developed to simplify hotel operations through a user-friendly graphical interface and a MySQL database.

## 2. System Features

- Interactive dashboard with database statistics
- Customer management
- Room management
- Room availability management
- Reservation management
- Automatic reservation cost calculation
- Double-booking prevention
- Payment record management
- Search and filtering
- Input validation
- Database persistence

## 3. Technologies Used

- Java (JDK 25)
- Java Swing
- JDBC
- MySQL Server
- MySQL Connector/J
- Eclipse IDE
- MySQL Workbench
- GitHub
- Draw.io

## 4. Database Setup

1. Install and start MySQL Server.
2. Open MySQL Workbench.
3. Execute hotel_management_schema.sql.
4. Optionally execute hotel_management_sample_data.sql on an empty database.
5. Create a dedicated database user using the following SQL statements:

```sql
CREATE USER 'hotel_app'@'localhost'
IDENTIFIED BY 'YOUR_NEW_PASSWORD';

GRANT SELECT, INSERT, UPDATE, DELETE
ON hotel_management.*
TO 'hotel_app'@'localhost';
```

Replace YOUR_NEW_PASSWORD with a secure password before executing the statements.

## 5. Database Configuration

- Database: hotel_management
- Host: localhost
- Port: 3306
- Username: hotel_app
- Password environment variable: HOTEL_DB_PASSWORD

Database passwords are not included in the source code.

## 6. Project Installation

1. Extract the Java project ZIP file.
2. Open Eclipse IDE.
3. Select File > Import.
4. Select General > Existing Projects into Workspace.
5. Select the extracted project folder.
6. Ensure that MySQL Connector/J is configured in the Java Build Path using the lib folder.

## 7. Running the Application

1. Open src/gui/MainFrame.java.
2. Open Run > Run Configurations.
3. Select or create the MainFrame Java Application configuration.
4. Open the Environment tab.
5. Add an environment variable named HOTEL_DB_PASSWORD.
6. Enter the password created for the hotel_app database user.
7. Click Apply and Run.

The StayLux graphical dashboard should appear.

## 8. Database Tables

- customers
- rooms
- bookings
- payments

## 9. System Limitations

- The system is designed for hotel staff.
- Payment methods and statuses are recorded without processing actual online payments.
- Reservation cancellation does not process refunds.
- The application requires a running MySQL database server.

## 10. Group Members

- Member 1: L.S.Weerasinghaa 
- Member 2: M.M.J.Gunawardena
- Member 3: S.M.S.Yapa
- Member 4: U.H.T.H.Hewavitharana

## 11. Academic Purpose

This project was developed as a group coursework assignment to demonstrate Java programming, object-oriented programming, graphical user interface development, database integration and collaborative software development.

## 12. MySQL Connector/J Setup

The MySQL Connector/J library is not included in this GitHub repository.

1. Download MySQL Connector/J version 26.10.0 from https://dev.mysql.com/downloads/connector/j/
2. Extract the downloaded ZIP file.
3. Create a folder named lib inside the Java project.
4. Copy mysql-connector-j-26.10.0.jar into the lib folder.
5. Refresh the project in Eclipse.
6. Verify that the JAR is available in the Java Build Path.

The application requires this library to connect to the MySQL database.

## Development Contributions

### Lead Developer & System Integration
- Designed and developed the original StayLux system.
- Implemented Java OOP architecture and business logic.
- Developed customer, room, reservation and payment modules.
- Designed and implemented the graphical user interface.
- Implemented MySQL database connectivity.
- Prepared the initial project source code for GitHub.

### Team Collaboration
Team members contribute through module improvements, testing,
project documentation and code reviews using dedicated GitHub branches.

## MySQL Connector/J Setup

1. Install Java JDK 25 and Eclipse IDE.
2. Download MySQL Connector/J from the official MySQL website:
   https://dev.mysql.com/downloads/connector/j/
3. Create a folder named `lib` in the project root.
4. Place `mysql-connector-j-26.10.0.jar` inside the `lib` folder.
5. Refresh the Eclipse project.
6. Verify the MySQL Connector in the Java Build Path.
7. Configure the MySQL database connection.
8. Run `gui.MainFrame` as a Java Application.

## Member 1 - Customer Management Improvements

### Contributions

- Synchronized the customer management branch with main.
- Added descriptive tooltips to customer input fields.
- Improved input validation and automatic field focus.
- Implemented customer table sorting.
- Fixed row selection after sorting.
- Enhanced search by customer ID, name, phone and email.
- Improved database error handling with user-friendly messages.

### Technologies Used

- Java
- Java Swing
- MySQL
- JDBC
- Git and GitHub

### Testing Status

- Customer management code improvements completed.
- Runtime testing of the latest changes is pending.
- Final integration testing is planned on the main project.

### Branch

`customer_management`

## Room Management Module Improvements

The Room Management module has been enhanced with:

- Descriptive tooltips for room input fields.
- Improved input validation and automatic field focus.
- Numeric sorting for room IDs and prices.
- Correct row selection after table sorting.
- Search by room ID, room type and availability.
- User-friendly database error handling.
- Preservation of existing room management operations.

### Testing Status

- Source code improvements: Completed.
- Runtime testing: Pending.
- Final integrated system testing: Pending.
-

## Reservation and Payment Management Improvements

### Reservation Management
- Added descriptive input field tooltips.
- Improved booking ID validation.
- Improved check-in and check-out date validation.
- Enabled reservation table sorting.
- Corrected row selection after sorting.

### Payment Management
- Added descriptive payment control tooltips.
- Improved payment search validation.
- Improved invalid input focus and selection.
- Enabled payment table sorting.
- Corrected payment record selection and details display.

### Testing Status
- Runtime testing of the latest improvements is pending.
