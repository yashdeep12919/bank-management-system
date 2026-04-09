\# 🏦 Bank Management System



A desktop-based \*\*Bank Management System\*\* built in \*\*Java\*\* using \*\*Swing\*\* for the GUI. This application simulates core banking operations including account creation, secure login, deposits, withdrawals, and transaction history tracking.



\---



\## ✨ Features



\- 🔐 \*\*Secure PIN-based Authentication\*\* — Account-specific 4-digit PIN login

\- 👤 \*\*Account Registration\*\* — Create new bank accounts with initial balance

\- 💰 \*\*Deposit \& Withdrawal\*\* — With real-time balance updates and input validation

\- 📋 \*\*Transaction History\*\* — View all past transactions with timestamps in a table view

\- 🔄 \*\*PIN Change\*\* — Securely update account PIN with old PIN verification

\- 🏦 \*\*Multi-Account Support\*\* — Multiple accounts managed through a centralized service

\- ⚠️ \*\*Exception Handling\*\* — Robust error handling for invalid inputs and edge cases



\---



\## 🛠️ Tech Stack



| Technology | Usage |

|---|---|

| Java | Core programming language |

| Java Swing | GUI framework |

| OOP Principles | Encapsulation, Separation of Concerns |

| Java Collections | ArrayList for account \& transaction management |

| Java Time API | Timestamps for transaction history |



\---



\## 🏗️ Project Structure



```

BankApp.java

│

├── Transaction       # Model: stores transaction type, amount, timestamp

├── Account           # Model: account data + business logic (deposit, withdraw, PIN)

├── BankService       # Service: manages all accounts, handles login

├── UIHelper          # Utility: reusable UI components and color constants

└── BankApp           # Main: all Swing screens (Login, Register, Dashboard, History)

```



\---



\## 🚀 How to Run



\### Prerequisites

\- Java JDK 8 or above installed

\- Any Java IDE (IntelliJ IDEA, Eclipse, VS Code) or command line



\### Run via Command Line



```bash

\# Clone the repository

git clone https://github.com/yashdeep12919/bank-management-system.git



\# Navigate to project folder

cd bank-management-system



\# Compile

javac BankApp.java



\# Run

java BankApp

```



\### Run via IntelliJ IDEA

1\. Open IntelliJ → `File` → `Open` → select the project folder

2\. Open `BankApp.java`

3\. Click the ▶ \*\*Run\*\* button



\---



\## 🖥️ Demo Accounts



Two accounts are pre-loaded for testing:



| Account Number | Account Holder | PIN | Balance |

|---|---|---|---|

| ACC001 | Yashdeep Rathore | 1234 | ₹50,000 |

| ACC002 | Aryan Nautiyal | 5678 | ₹30,000 |



\---



\## 📸 Screens



| Screen | Description |

|---|---|

| Login | PIN-based secure login with account number |

| Register | Create a new account with initial balance |

| Dashboard | View balance, access all features |

| Transaction History | Table view of all past transactions with timestamps |

| Change PIN | Secure PIN update with old PIN verification |



\---



\## 🎯 Key Concepts Demonstrated



\- \*\*Object-Oriented Programming\*\* — Separate classes for Account, Transaction, and BankService

\- \*\*Encapsulation\*\* — Private fields with controlled access via methods

\- \*\*Exception Handling\*\* — Try-catch blocks for invalid inputs

\- \*\*Java Collections\*\* — ArrayList for dynamic account and transaction management

\- \*\*Java Time API\*\* — `LocalDateTime` and `DateTimeFormatter` for timestamps

\- \*\*Swing GUI\*\* — Panels, layouts, tables, dialogs, and event listeners



\---



\## 👨‍💻 Author



\*\*Yashdeep Rathore\*\*  

B.Tech CSE-AIML | Oriental College of Technology, Bhopal  

\[GitHub](https://github.com/yashdeep12919) • \[LinkedIn](https://linkedin.com/in/your-linkedin)



\---



\## 📄 License



This project is licensed under the \[MIT License](LICENSE).

