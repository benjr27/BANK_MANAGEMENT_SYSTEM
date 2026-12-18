# 🏦 Bank Management System

A console-based Bank Management System developed using Java, JDBC, and MySQL. This project allows users to create and manage bank accounts through a menu-driven application with database connectivity.

## 🚀 Features

- Create a new bank account
- Display all registered accounts
- Search for an account using account number
- Deposit money
- Withdraw money
- Check account balance
- Delete an account
- Input validation and exception handling
- MySQL database integration using JDBC

## 🛠️ Technologies Used

- **Programming Language:** Java
- **Database:** MySQL
- **Database Connectivity:** JDBC
- **IDE:** Visual Studio Code
- **Version Control:** Git and GitHub

## 📂 Project Structure

```text
BankManagementSystem/
│
├── src/
│   ├── app/
│   │   └── Main.java
│   │
│   ├── dao/
│   │   └── AccountDAO.java
│   │
│   ├── model/
│   │   └── Account.java
│   │
│   └── util/
│
├── lib/
├── db.properties
├── .gitignore
└── README.md
```

## 🗄️ Database Setup

Create a MySQL database:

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

## ⚙️ Configuration

Create a `db.properties` file in the project root:

```properties
db.url=jdbc:mysql://localhost:3306/bank_management
db.username=YOUR_MYSQL_USERNAME
db.password=your_password
```

**Important:** Replace the password with your local MySQL password. Never upload `db.properties` to GitHub.

## ▶️ How to Run

1. Clone this repository.
2. Install Java JDK and MySQL.
3. Create the database and accounts table.
4. Configure your local `db.properties` file.
5. Add MySQL Connector/J to your project libraries.
6. Open the project in VS Code.
7. Run `Main.java`.

## 📚 Concepts Practiced

- Object-Oriented Programming (OOP)
- Classes and Objects
- Encapsulation
- Constructors
- Java Packages
- Exception Handling
- JDBC
- PreparedStatement
- SQL CRUD Operations
- Database Connectivity
- Git and GitHub

## 🔮 Future Improvements

- Replace `double` with `BigDecimal` for monetary values.
- Add account activation and deactivation.
- Implement transaction history.
- Improve database connection management.
- Add user authentication.
- Develop a Spring Boot REST API.

## 👨‍💻 Author

**Benic Jeroshin B**

Java Backend Developer | Fresher

GitHub: [benjr27](https://github.com/benjr27)

---

⭐ If you find this project useful, feel free to explore the repository!