
USE hotel_management;

-- Sample Customers

INSERT INTO customers
(customer_id, name, phone, email)
VALUES
(2001, 'Nimal Perera', '0771234567',
'nimal@example.com'),

(2002, 'Kamal Silva', '0712345678',
'kamal@example.com'),

(2003, 'Amaya Fernando', '0763456789',
'amaya@example.com');


-- Sample Rooms

INSERT INTO rooms
(room_id, room_type, price, available)
VALUES
(3001, 'Single', 3500.00, TRUE),
(3002, 'Double', 5000.00, TRUE),
(3003, 'Deluxe', 8500.00, TRUE),
(3004, 'Suite', 12000.00, TRUE),
(3005, 'Family', 10000.00, FALSE);


-- Sample Reservations

INSERT INTO bookings
(booking_id, customer_id, room_id,
check_in_date, check_out_date, total_amount)
VALUES
(4001, 2001, 3001,
'2027-01-10', '2027-01-13', 10500.00),

(4002, 2002, 3002,
'2027-01-15', '2027-01-19', 20000.00),

(4003, 2003, 3003,
'2027-01-20', '2027-01-22', 17000.00);


-- Sample Payments

INSERT INTO payments
(booking_id, payment_method, payment_status)
VALUES
(4001, 'Cash', 'Paid'),
(4002, 'Card', 'Pending'),
(4003, 'Card', 'Paid');
