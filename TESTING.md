# StayLux - System Testing

## Testing Overview

Manual smoke testing was performed to verify
the functionality and usability of the system.

## Test Results

| ID | Test Case | Result |
|---|---|---|
| TC01 | GUI application launch | Passed |
| TC02 | Dashboard statistics | Passed |
| TC03 | Database connection status | Passed |
| TC04 | Statistics card tooltips | Passed |
| TC05 | Dashboard refresh button | Passed |
| TC06 | Alt + R keyboard shortcut | Passed |
| TC07 | Last updated timestamp | Passed |
| TC08 | Payment overview layout | Passed |
| TC09 | Customer module navigation | Passed |
| TC10 | Room module navigation | Passed |
| TC11 | Reservation module navigation | Passed |
| TC12 | Payment module navigation | Passed |
| TC13 | Application exit functionality | Passed |

## Test Summary

- Total smoke tests: 13
- Passed: 13
- Failed: 0
- Smoke test pass rate: 100%

## Testing Environment

- Java
- Eclipse IDE
- Java Swing
- MySQL Database
- Windows

## Testing Limitations

Database failure scenarios, detailed transaction
validation and deployment on other computers
require further testing.

## Final Integration Testing

**Test Date:** December 14, 2026
**Branch:** gui_documentation
**IDE:** Eclipse
**Java Version:** Java 25
**Database:** MySQL

| Test Case | Result |
|---|---|
| GitHub project download and import | PASS |
| Java compilation | PASS |
| MySQL Connector configuration | PASS |
| Database connection | PASS |
| Dashboard statistics | PASS |
| Dashboard refresh functionality | PASS |
| Statistics card tooltips | PASS |
| Payment overview layout | PASS |
| Customers panel navigation | PASS |
| Rooms panel navigation | PASS |
| Reservations panel navigation | PASS |
| Payments panel navigation | PASS |
| Dashboard navigation | PASS |
| Application exit functionality | PASS |

### Final Test Summary

The integrated project was downloaded from GitHub
and tested in a separate Eclipse workspace.

The database connection was successfully established
after configuring the HOTEL_DB_PASSWORD environment
variable.

Compilation completed with 0 errors and 33 warnings.

All final smoke tests passed. Full CRUD testing and
detailed warning review are outside this smoke test.
