# OrangeHRM Automation Testing

## Tech Stack
- Java
- Selenium WebDriver
- TestNG
- Maven
- WebDriverManager

## Design Pattern
- Page Object Model (POM)

## Pages Covered
- Login Page
- Admin Management Page
- Add New User Page

## Test Scenarios

### Login Test
The Login Test covers six scenarios:
- Valid Login
- Invalid Username
- Invalid Password
- Empty Username
- Empty Password
- Empty Username and Password

### Add New User Test
The Add New User Test verifies that an admin can successfully create a new user with Admin access.

The test verifies:
- The success message is displayed after saving the user.
- The newly created user can log in successfully.
- The Admin option is displayed in the orange header bar.

## Synchronization
- Explicit Waits are used to handle timing and synchronization issues.
