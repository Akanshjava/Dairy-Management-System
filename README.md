# Dairy Management System 🥛

A Java-based application designed to manage dairy business operations, including customer records, daily milk collection, and billing.

## 🚀 Features

- Customer Management – Add and manage customer details.
- Milk Record Management – Maintain morning and evening milk collection records.
- Billing System – Calculate total milk, bill amount, amount paid, and remaining balance.
- Input Validation – Validate customer details and milk quantities.
- Exception Handling – Handle invalid milk quantities using custom exceptions.
- Database Integration – Store and retrieve records using MySQL.
- Menu-Driven Interface – Navigate through application operations.

## 🛠️ Tech Stack

- Java
- Core Java and Object-Oriented Programming
- JDBC
- MySQL
- IntelliJ IDEA
- Git and GitHub

## 📂 Project Structure

```text
Dairy Management System/
│
├── src/
│   ├── Main.java
│   ├── Menu.java
│   ├── DBConnection.java
│   ├── CustomerDAO.java
│   ├── MilkRecordDAO.java
│   ├── BillDAO.java
│   ├── Bill.java
│   ├── BillService.java
│   ├── MilkRecordService.java
│   ├── customerservice.java
│   ├── customer.java
│   ├── milkrecord.java
│   └── InvalidMilkQuantityException.java
│
├── .gitignore
└── README.md
```

## ⚙️ Setup and Installation

1. Clone this repository:

   ```bash
   https://github.com/Akanshjava/Dairy-Management-System.git
   ```

2. Open the project in IntelliJ IDEA.

3. Create a MySQL database named `DairySystem`.

4. Create a local `db.properties` file in the project root directory:

   ```properties
   db.url=jdbc:mysql://localhost:3306/DairySystem
   db.username=root
   db.password=YOUR_PASSWORD
   ```

5. Add MySQL Connector/J to the project dependencies.

6. Run `Main.java`.

**Note:** The `db.properties` file contains database credentials and should never be uploaded to GitHub.

## 💡 Key Concepts Implemented

- Object-Oriented Programming (OOP)
- Layered Architecture
- Data Access Object (DAO) Pattern
- JDBC and SQL Operations
- Java Collections Framework
- Exception Handling
- Input Validation

## 🔮 Future Enhancements

- Complete menu integration with all operations.
- Admin login and authentication.
- Monthly and custom-date billing.
- Convert the application into a Spring Boot backend.
- Develop REST APIs.

## 👨‍💻 Author

Akansh Pal
