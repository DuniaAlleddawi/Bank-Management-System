# 🏦 Bank System (Java Console Application)

![Java](https://img.shields.io/badge/Java-8%2B-orange?logo=openjdk&logoColor=white)
![Type](https://img.shields.io/badge/Type-Console%20App-blue)
![Status](https://img.shields.io/badge/Status-Educational%20Project-yellow)
[![License: MIT](https://img.shields.io/badge/License-MIT-green.svg)](LICENSE)

A menu-driven **banking management system** written in pure Java. It lets an administrator manage customer accounts, and lets customers view their data and perform deposits and withdrawals, all from the command line, with no external libraries.

This project is a practical exercise in Java fundamentals: arrays, methods, control flow, and user input handling with `Scanner`.

---

## ✨ Features

### 👨‍💼 Admin panel
| Feature | Description |
|---|---|
| **Add User** | Create an account with account number, name, ID, address, and opening balance |
| **Show Users** | List all registered accounts |
| **Search for User** | Find an account by its account number |
| **Modify User Data** | Update name, ID, address, and balance |
| **Delete User** | Remove an account by its account number |

### 👤 User panel
| Feature | Description |
|---|---|
| **Show my data** | Display account details |
| **Withdraw money** | Subtract an amount from the balance |
| **Deposit money** | Add an amount to the balance |

---

## 🖥️ Screenshots

### Main menu, admin login, and adding a user
![Main menu and add user](01-main-menu-and-add-user.jpg)

### Showing all users
![Show users](02-show-users.jpg)

### Searching for a user by account number
![Search user](03-search-user.jpg)

### Modifying user data
![Modify user](04-modify-user.jpg)

### Error handling (account not found)
![Delete user error](05-delete-user-error-handling.jpg)

### Exiting the program
![Exit](06-exit.jpg)

---

## 🚀 Getting Started

### Prerequisites
- **JDK 8 or later** ([download](https://adoptium.net/))
- Any IDE (NetBeans, IntelliJ IDEA, VS Code) or just a terminal

### Run from the terminal

```bash
# 1. Clone the repository
git clone https://github.com/DuniaAlleddawi/Bank-Management-System.git
cd Bank-Management-System/Bank_System

# 2. Compile (the file declares the package com.mycompany.bank_system)
javac -d out src/main/java/com/mycompany/bank_system/Bank_System.java

# 3. Run
java -cp out com.mycompany.bank_system.Bank_System
```

> The project also includes a `pom.xml`, so it can be opened directly as a **Maven** project in NetBeans / IntelliJ.

### Run from an IDE
Open the project in NetBeans / IntelliJ, then run the `Bank_System` class.

---

## 🔐 Default Admin Credentials

| Username | Password |
|---|---|
| `admin` | `123456` |

> ⚠️ These are hard-coded for learning purposes only. Never use hard-coded credentials in a real application.

---

## 📖 Usage Example

```
*---------------Main Lest----------------------*
1- Log in as Admin
2- Log in as a User
3- Exit.
Enter your choice : 1
```

1. Log in as **Admin** (`admin` / `123456`).
2. Choose **Add User** and enter the account data.
3. Return to the main menu and log in as a **User** with the account number to deposit or withdraw.

---

## 🧱 Project Structure

```
Bank-Management-System/
├── Bank_System/
│   ├── pom.xml
│   └── src/main/java/com/mycompany/bank_system/
│       └── Bank_System.java     # Entire application (menus + business logic)
├── 01-main-menu-and-add-user.jpg
├── 02-show-users.jpg
├── ...                          # Screenshots used in this README
└── README.md
```

---

## 🛠️ How It Works

- Account data is stored in **parallel arrays** (capacity: 100 accounts): `accountNum`, `usernam`, `addres`, `idNum`, `amoun`, `running`.
- Navigation between menus is done through **method calls** (`Mainlest`, `Adminlest`, `TheUsers`, `UserList`, ...).
- Input is read with `java.util.Scanner`.
- Menus are printed through `System.err`, so some IDE consoles show them in red. This is expected.

---

## ⚠️ Known Limitations

This is an educational project, and these points are documented openly so contributors can pick them up:

- **No persistence:** all data is lost when the program exits.
- **Withdraw / Deposit** operate on the first matching slot in the array rather than on the logged-in account. The selected account number should be passed through to these methods.
- **Modify User Data** reads the balance twice (duplicate `nextInt()` call) and truncates decimals.
- **Delete User** does not clear the account number, so the slot is not truly freed.
- **No input validation:** non-numeric input throws `InputMismatchException`.
- **Menu navigation via recursion** can grow the call stack in long sessions.
- **Admin password** is hard-coded and stored as an `int`.

---

## 🗺️ Roadmap

- [ ] Refactor into classes (`Account`, `Bank`, `AdminService`, ...) using OOP
- [ ] Replace parallel arrays with `ArrayList<Account>` or `HashMap`
- [ ] Add input validation and exception handling
- [ ] Persist data to a file (CSV / JSON) or a database (SQLite)
- [ ] Hash passwords and support user login with PIN
- [ ] Transaction history
- [ ] Unit tests with JUnit
- [ ] GUI version (JavaFX / Swing)

---

## 🤝 Contributing

Contributions, issues, and suggestions are welcome.

1. Fork the repository
2. Create a branch: `git checkout -b feature/your-feature`
3. Commit your changes: `git commit -m "Add your feature"`
4. Push: `git push origin feature/your-feature`
5. Open a Pull Request

---

## 📄 License

This project is licensed under the [MIT License](LICENSE).

---

## 👤 Author

**Dunia Alleddawi**
GitHub: [@DuniaAlleddawi](https://github.com/DuniaAlleddawi)
