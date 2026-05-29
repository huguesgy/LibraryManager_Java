# Library Management System (Console App) 📚

Welcome to this repository! This is **one of my very first programs written in Java**. 
It is a learning project designed to practice the fundamentals of Object-Oriented Programming (OOP) and console input/output handling in Java.

## 🎯 Project Objectives
This application allows managing a library's daily tasks directly from the console (command line). It was built to understand:
* **OOP Concepts** (encapsulation, classes, objects, constructors).
* Working with in-memory data collections using `ArrayList`.
* Securing user input through `Scanner` and exception handling.

## ⚙️ Features
The application offers an interactive menu to:
1. **List** all books in the library.
2. **List** active loans with their status.
3. **Register** a new book with a unique ID, title, author, and publication date.
4. **Search** for a book by title (case-insensitive partial search).
5. **Borrow** a book using its unique ID.
6. **Return** a borrowed book using its unique ID.

---

## 🛠️ Project Structure
The project is structured into several Java classes under the `Biblio` package:
* **`Livre`** (Book): Models a book (ID, title, author, date, availability).
* **`Emprunt`** (Loan): Models a borrow record (associated book, borrower's name, date, returned/not returned status).
* **`Bibliotheque`** (Library): Manages the core logic (in-memory lists, searching, borrowing/returning).
* **`Main`**: The entry point of the application that manages the console loop and secures user inputs.

---

## 🚀 How to Run the Project

### Prerequisites
* **JDK** (Java Development Kit) 8 or higher installed.

### Execution
1. Clone the repository or download the files.
2. Open your terminal in the project directory.
3. Compile the Java source files:
   ```bash
   javac -d . *.java
   ```
4. Run the application:
   ```bash
   java Biblio.Main
   ```
