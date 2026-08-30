# E-Commerce Backend System

A Java-based Command Line Interface (CLI) e-commerce backend system. It uses JDBC to manage users, products, carts, and orders in a MySQL database.

## File Structure & Component Roles

### Core Application

- **ecommercebackendmenusystem.java**: The main entry point. It controls the command-line interface menus and user navigation.

### Models (Data Objects)

- **user.java**: Represents a system user with properties like ID, username, password, and role.
- **product.java**: Represents an item for sale with properties like ID, name, price, and stock.
- **cart.java**: Tracks items selected by a user before checkout.
- **orders.java**: Represents a finalized purchase containing user details, items, and status.

### Data Access Objects (Database Logic)

- **DBConnection.java**: Handles the database connection lifecycle using JDBC.
- **userDAO.java**: Executes SQL operations for user registration and authentication.
- **ProductDAO.java**: Executes SQL operations to add, view, update, or remove inventory.
- **cartDAO.java**: Executes SQL operations to manage items inside user shopping carts.
- **orderDAO.java**: Executes SQL operations to process checkout transactions and view order history.

## Prerequisites

- Java Development Kit (JDK) 8 or higher installed.
- MySQL Server installed and running.
- MySQL Connector/J driver `.jar` file.

## Database Setup

1. Open your MySQL terminal or client.
2. Create the e-commerce database:
   ```sql
   CREATE DATABASE ecommercedatabase;
   ```
3. Update the connection credentials inside `DBConnection.java` with your actual MySQL username and password.

## Compilation and Execution

1. Open your terminal in the directory containing the `.java` files.
2. Compile all Java source files (include your MySQL connector path if not using a build tool):
   ```bash
   javac *.java
   ```
3. Run the application:
   ```bash
   java ecommercebackendmenusystem
   ```
