# 💰 Daily Expense Tracker — Java OOP Project

**☕ Language: Java | 🧠 Paradigm: Object-Oriented Programming (OOP) | 🎓 Semester: 2nd Semester | 🏛️ University of Sindh, Jamshoro**

**A simple, console-based Daily Expense Tracker application developed in Core Java, demonstrating fundamental Object-Oriented Programming concepts through practical expense management operations.**

---

## 🎓 Academic & Team Details

- **👨‍💻 Developed By:**
  - **Abdul Rehman** — Roll No: `2k26/CSM/08`
  - **Safeer Hussain** — Roll No: `2k26/CSM/103`
- **📚 Course:** Object-Oriented Programming (Java) — 2nd Semester
- **🏛️ Institution:** University of Sindh, Jamshoro

---

## 📌 Project Overview

**Daily Expense Tracker** is a menu-driven Java application designed to help users record, manage, and monitor their daily expenses.

The system allows users to add new expenses, view all recorded transactions, calculate total spending, filter expenses by category, and delete records using their unique IDs.

This project demonstrates how Java classes, objects, encapsulation, ArrayList collections, and modular methods can be used to build a practical real-world application.

---

## ✨ Key Features

- **➕ Add New Expense:** Enter expense title, amount, category, and date to create a new expense record.
- **📋 View All Expenses:** Display all recorded expenses in a structured tabular format with unique IDs and total spending.
- **💵 Total Spending Calculation:** Automatically calculate the total amount spent across all recorded expenses.
- **🔍 Filter by Category:** Find expenses belonging to specific categories such as Food, Transport, Bills, and more.
- **🗑️ Delete Expense by ID:** Remove a particular expense record using its unique numeric ID.
- **📦 Dynamic Expense Storage:** Uses Java's `ArrayList` to store and manage expense objects dynamically.
- **🖥️ Interactive Console Menu:** Provides a simple menu-driven interface for performing expense management operations.

---

## 🧠 Object-Oriented Programming (OOP) Concepts Implemented

| **OOP Concept** | **Implementation in Daily Expense Tracker** |
|---|---|
| **Classes & Objects** | `Expense` represents individual expense records, `ExpenseTracker` manages expense operations, and `Main` handles the application interface. |
| **Encapsulation** | Private attributes (`id`, `title`, `amount`, `category`, `date`) in the `Expense` class are accessed and modified through public getters and setters. |
| **Data Collections** | `ArrayList<Expense>` dynamically stores and manages multiple expense objects. |
| **Modular Programming** | Dedicated methods such as `addExpense()`, `viewAllExpenses()`, `calculateTotal()`, `filterByCategory()`, and `deleteExpense()` separate application operations. |

---

## 📂 Project Structure

```text
Daily_Expense_Tracker/
│
├── src/
│   ├── Expense.java          # Model class (Expense properties & encapsulation)
│   ├── ExpenseTracker.java   # Manager class (Expense operations & logic)
│   └── Main.java             # Main entry point (Menu & user interaction)
│
├── compile.bat               # Windows batch script to compile the project
├── run.bat                   # Windows batch script to execute the project
└── README.md                 # Project documentation
```

---

## 🚀 How to Run

### 💻 Method 1: Using Windows Batch Files

**Requirements:** Java JDK must be installed and configured on your computer.

1. Download or clone this repository.
2. Open the project folder.
3. Double-click `compile.bat` to compile the Java source files.
4. Double-click `run.bat` to launch the application.
5. Follow the console menu instructions to manage your expenses.


## 🎯 Project Objectives

- Understand fundamental Java programming concepts.
- Apply Object-Oriented Programming principles in a practical application.
- Learn how to create and manage classes and objects.
- Implement encapsulation using private attributes and public methods.
- Understand dynamic data storage using `ArrayList`.
- Develop problem-solving skills through modular programming.
- Build a simple real-world expense management application.