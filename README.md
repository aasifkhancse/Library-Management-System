
# 📚 Library Management System | Java Console Application

A console-based Library Management System developed using Java and Object-Oriented Programming (OOP). This application helps manage library book records efficiently through CRUD (Create, Read, Update, Delete) operations.

Users can add new books, display all available books, update existing book details, delete books, and search for books using their unique Book ID.

This project demonstrates the practical implementation of Java fundamentals, OOP concepts, ArrayList, constructors, methods, and menu-driven programming.

---

## 📌 Project Overview

The Library Management System is designed to simplify basic library record management.

The application provides an interactive menu-driven interface that allows users to perform different operations on book records.

It uses Java's `ArrayList` to store and manage book information dynamically.

The project is suitable for understanding Java programming fundamentals and developing practical problem-solving skills.

---

## 🚀 Features

- ➕ **Add New Book:** Add book details to the library.
- 📖 **Display All Books:** View all available book records.
- ✏️ **Update Book Details:** Modify existing book information.
- 🗑️ **Delete Book:** Remove a book using its unique Book ID.
- 🔍 **Search Book:** Find a book using Book ID.
- 🔐 **Duplicate ID Prevention:** Prevent adding books with an existing Book ID.
- 📋 **Menu-Driven Interface:** Interactive console-based application.
- 📚 **Dynamic Book Storage:** Manage records using ArrayList.

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| OOP | Classes, objects, and encapsulation |
| ArrayList | Dynamic book record storage |
| Scanner | Taking user input |
| Constructors | Initializing book objects |
| Methods | Organizing application operations |
| CRUD Operations | Managing book records |
| Loops | Repeating menu operations |
| Switch Statement | Handling user choices |
| Conditional Statements | Validating book records |
| VS Code / IntelliJ IDEA / Eclipse | Development environment |

---

## 📚 Java Concepts Used

### 1. Classes and Objects

The project uses separate classes to organize book information and library operations.

### 2. Encapsulation

Book information is managed through class members and methods.

### 3. Constructors

Constructors initialize book objects with their respective details.

### 4. ArrayList

`ArrayList` dynamically stores multiple book records.

### 5. CRUD Operations

The application implements four fundamental data management operations:

- Create – Add new books.
- Read – Display and search books.
- Update – Modify existing book details.
- Delete – Remove book records.

---

## 📂 Project Structure

```text
Library-Management-System/
│
├── Book.java
├── LibraryManagementSystem.java
├── README.md
└── LICENSE
```

### 📄 File Description

| File | Description |
|---|---|
| `Book.java` | Defines the Book class and book information |
| `LibraryManagementSystem.java` | Main application containing library operations |
| `README.md` | Project documentation |
| `LICENSE` | MIT License information |

---

## ⚙️ Installation and Setup

### 📋 Prerequisites

Make sure the following software is installed:

- Java Development Kit (JDK).
- Java Compiler (`javac`).
- Java Runtime Environment (JRE).
- VS Code, IntelliJ IDEA, or Eclipse.
- Git (optional).

### 1️⃣ Clone the Repository

```bash
git clone https://github.com/aasifkhancse/Library-Management-System.git
```

### 2️⃣ Navigate to Project Folder

```bash
cd Library-Management-System
```

### 3️⃣ Compile Java Files

```bash
javac Book.java LibraryManagementSystem.java
```

### 4️⃣ Run the Project

```bash
java LibraryManagementSystem
```

---

## 📋 Available Operations

The application provides the following operations:

| Choice | Operation | Description |
|---|---|---|
| 1 | Add Book | Add a new book to the library |
| 2 | Display Books | Display all available books |
| 3 | Update Book | Update existing book details |
| 4 | Delete Book | Delete a book using Book ID |
| 5 | Search Book | Search for a book using Book ID |
| 6 | Exit | Close the application |

---

## 💻 Sample Output

```text
========================================
       📚 LIBRARY MANAGEMENT SYSTEM
========================================

1. Add Book
2. Display Book
3. Update Book
4. Delete Book
5. Search Book
6. Exit

========================================
Enter Your Choice: 1

Enter Book ID: 101
Enter Book Name: Java Programming
Enter Author Name: James Gosling
Enter Price: 500

Book Added Successfully!
```

---

## 🔄 Application Workflow

```text
          Start Application
                  |
                  v
              Main Menu
                  |
       +----------+----------+
       |          |          |
       v          v          v
    Add Book  Display Book  Search Book
       |          |          |
       v          v          v
  Enter Details Show Records Find Book ID
       |          |          |
       v          |          |
  Validate ID     |          |
       |          |          |
       v          |          |
  Save Book       |          |
       |          |          |
       +----------+----------+
                  |
                  v
            Update / Delete
                  |
                  v
          Continue Application?
                  |
             +----+----+
             |         |
            Yes        No
             |         |
             v         v
          Main Menu    Exit
```

---

## 🎯 Learning Objectives

This project helps develop practical knowledge of:

- Understanding Java Classes and Objects.
- Working with Constructors.
- Understanding ArrayList.
- Implementing CRUD Operations.
- Using Java Methods.
- Practicing Loops and Switch Statements.
- Managing Multiple Java Files.
- Implementing Encapsulation.
- Handling User Input using Scanner.
- Developing Menu-Driven Applications.
- Building basic record management systems.

---

## 🔮 Future Improvements

The application can be enhanced with additional features:

- 🗄️ MySQL Database Connectivity using JDBC.
- 🔐 Admin Login System.
- 👨‍🎓 Student Management Module.
- 📤 Book Issue and Return Functionality.
- 💰 Fine Calculation System.
- 🖥️ Graphical User Interface using Java Swing.
- 📅 Book Issue and Return Date Management.
- 🔍 Advanced Search and Filtering.
- 📊 Library Reports and Analytics.
- 💾 Permanent Book Record Storage using File Handling.

---

## 👨‍💻 Author

**Aasif Khan**

- GitHub Profile: [@aasifkhancse](https://github.com/aasifkhancse)
- Project Repository: [Library Management System](https://github.com/aasifkhancse/Library-Management-System)

---

## 📜 License

This project is licensed under the **MIT License**.

See the [LICENSE](LICENSE) file for details.

---

## ⭐ Support

If you find this project useful, please consider giving the repository a ⭐ star on GitHub.

Your support is appreciated!

**Thank you for visiting my project!** 📚
