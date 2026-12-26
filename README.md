# bank-account-system-
Bank Account Management System using Java OOP
Project Overview

The Bank Account Management System is a menu-driven Java application developed using Object-Oriented Programming (OOP) concepts. It allows users to create bank accounts, deposit money, withdraw money, transfer funds between accounts and view transaction statements.

The system supports two types of accounts: Savings Account and Current Account.

Features
Open a Savings Account.
Open a Current Account.
Deposit money into an account.
Withdraw money from an account.
Transfer money between accounts.
Check account details.
Print transaction statements.
Calculate savings account interest.
Maintain transaction history with date, transaction type, amount and balance.
Handle insufficient funds using a custom exception.
Reject zero and negative transaction amounts.
Support overdraft limits for Current Accounts.
Object-Oriented Programming Concepts Used
1. Encapsulation
Account number, holder name and balance are declared as private.
Balance can only be modified through deposit, withdrawal and transfer methods.
2. Inheritance
SavingsAccount and CurrentAccount inherit from the abstract Account class.
3. Abstraction
Account is an abstract class.
The canWithdraw() method is implemented differently by each account type.
4. Polymorphism
SavingsAccount and CurrentAccount provide their own withdrawal rules.
The overridden display() method displays account-specific information.
5. Exception Handling
A custom InsufficientFundsException handles withdrawals and transfers that exceed the permitted balance.
IllegalArgumentException handles invalid transaction amounts and account details.
Technologies Used
Programming Language: Java
Java Version: 8 or later
IDE: Visual Studio Code
Data Structure: HashMap and ArrayList
Date and Time: Java Time API
Project Structure
text
BankAccountSystem/
│
├── Main.java
└── README.md

How to Run the Project
Step 1: Install Java

Install JDK 8 or later on your computer.

Step 2: Open the Project

Open the project folder in Visual Studio Code.

Step 3: Compile the Program

Open the terminal and execute:

bash
javac Main.java

Step 4: Run the Program
bash
java Main

Application Menu
text
===== BANK ACCOUNT SYSTEM =====

1. Open Account
2. Deposit
3. Withdraw
4. Transfer
5. Print Statement
6. Display Account Details
7. Add Savings Interest
8. Exit

Enter your choice:

Sample Input
Create Savings Account
text
Choose account type: 1
Enter account number: 101
Enter holder name: Rahul
Enter initial balance: 10000
Enter minimum balance: 2000
Enter interest rate: 5

Deposit Money
text
Enter your choice: 2
Enter account number: 101
Enter amount: 3000

Withdraw Money
text
Enter your choice: 3
Enter account number: 101
Enter amount: 2000

Transfer Money
text
Enter your choice: 4
Enter sender account number: 101
Enter receiver account number: 102
Enter transfer amount: 3000

Sample Output
text
Account created successfully!

Deposit successful!
Balance: 13000.0

Withdrawal successful!
Balance: 11000.0

Transfer successful!
Sender Balance: 8000.0
Receiver Balance: 18000.0

Validation and Exception Handling
Test condition	Expected result
Positive deposit	Deposit successful
Positive withdrawal within limit	Withdrawal successful
Insufficient funds	Custom exception
Zero deposit	Rejected
Negative withdrawal	Rejected
Invalid account number	Account not found
Transfer exceeding withdrawal limit	Transfer rejected
Duplicate account number	Account creation rejected
Transaction History

Each account maintains its own transaction history containing:

Transaction date and time.
Transaction type.
Transaction amount.
Balance after the transaction.
Future Enhancements
Add JUnit 5 automated test cases.
Use BigDecimal for accurate financial calculations.
Add database connectivity using MySQL.
Add user authentication.
Generate downloadable account statements.
Author

kuruva vedavathi

License

This project is developed for educational purposes as part of a Java Object-Oriented Programming assignment.
