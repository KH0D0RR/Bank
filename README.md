# Banking App

A small console application written in Java that simulates a bank with savings and checking accounts. Built as a university course project to practice inheritance, polymorphism, abstract classes, custom exceptions, and file I/O.

## Features

- Open **savings** accounts (earn interest, balance can never go below zero)
- Open **checking** accounts (can go below zero up to an overdraft limit)
- Deposit, withdraw, and transfer money between accounts
- Add interest to all savings accounts
- View an account, list all accounts, and see transaction history
- Account balances are saved to a text file and loaded on the next start

## Project structure

```
banking-app/
├── src/
│   ├── Account.java                    (abstract base class)
│   ├── SavingsAccount.java
│   ├── CheckingAccount.java
│   ├── Bank.java
│   ├── InsufficientFundsException.java
│   └── Main.java
├── data/                               (accounts.txt is created here)
├── .gitignore
└── README.md
```

## Requirements

- Java 8 or newer (JDK)

## How to compile and run

From the project root:

```bash
javac -d out src/*.java
java -cp out Main
```

## Example session

```
Choose an option: 1
Owner name: Sara
Initial deposit: 500
Interest rate in % (e.g. 3): 3
Opened: [ACC1000] SAVINGS  owner: Sara            balance: 500.00

Choose an option: 4
Account number: ACC1000
Amount: 800
Error: Insufficient funds. Available: 500.00, requested: 800.00
```

## Concepts demonstrated

- Abstract class and inheritance (`Account` -> `SavingsAccount`, `CheckingAccount`)
- Polymorphism: each account type decides its own `availableFunds()`
- Custom checked exception (`InsufficientFundsException`)
- Collections (`LinkedHashMap`, `ArrayList`)
- File I/O with try-with-resources

## Possible improvements

- JUnit tests for deposits, withdrawals, and transfers
- Saving transaction history
- PIN codes or user login
- A JavaFX or Swing GUI

## Author

Khodor Al Zein - Lebanese International University , CSCI300
