# Bank Management System

A console-based Bank Management System developed using **Java, JDBC, and MySQL**. This project demonstrates basic banking operations and database connectivity using Java.

## Features

- Create a new bank account
- Display all accounts
- Search for an account
- Deposit money
- Withdraw money
- Check account balance
- Delete an account
- Input validation
- MySQL database connectivity using JDBC

## Technologies Used

- Java
- JDBC
- MySQL
- MySQL Connector/J
- Visual Studio Code
- Git and GitHub

## Project Structure

```text
BankManagementSystem/
│
├── src/
│   ├── Account.java
│   ├── AccountDAO.java
│   └── Main.java
│
├── lib/
│   └── MySQL Connector JAR
│
├── db.properties
├── .gitignore
├── accounts.txt
├── transactions.txt
└── README.md
```

## Database Setup

Create the database:

```sql
CREATE DATABASE bank_management;

USE bank_management;
```

Create the accounts table:

```sql
CREATE TABLE accounts (
    account_number INT PRIMARY KEY,
    account_holder_name VARCHAR(100) NOT NULL,
    balance DECIMAL(10,2) NOT NULL
);
```

## Database Configuration

Create a `db.properties` file in the project root directory.

Add your own database credentials:

```properties
db.url=jdbc:mysql://localhost:3306/bank_management
db.username=YOUR_MYSQL_USERNAME
db.password=YOUR_MYSQL_PASSWORD
```

**Security:** Never upload your actual database credentials or `db.properties` file to GitHub.

## How to Run

1. Clone this repository.
2. Open the project in Visual Studio Code.
3. Install Java and MySQL.
4. Add the MySQL Connector/J library to the project.
5. Create the database and accounts table.
6. Configure your database credentials in `db.properties`.
7. Run `Main.java`.

## Concepts Practiced

- Object-Oriented Programming (OOP)
- Java classes and objects
- Constructors and encapsulation
- Exception handling
- JDBC connectivity
- SQL queries
- PreparedStatement
- CRUD operations
- Git and GitHub

## Future Improvements

- Implement transaction history.
- Improve database connection management.
- Add user authentication.
- Introduce a graphical user interface.
- Migrate to Spring Boot.

## Author

**Benic Jeroshin B**

GitHub: [benjr27](https://github.com/benjr27)