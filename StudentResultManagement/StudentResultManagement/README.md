# Student Information and Result Management System

A console-based Java application for managing student records and academic results.
Built as a 4th Semester Java Programming Practical project for Rajasthan Technical University (RTU).

---

## What You Need to Install

If you only have VS Code right now, install the following in order.

### 1. Java Development Kit (JDK)

Download JDK 17 (recommended) or JDK 8 from Oracle or Adoptium:

- Oracle: https://www.oracle.com/java/technologies/downloads/
- Adoptium (free, open-source): https://adoptium.net/

After installing, verify it works by opening a terminal and running:

```
java -version
javac -version
```

Both commands should print a version number. If they do not, check that JDK is added to your system PATH.

### 2. VS Code Extension

Install the official Java extension pack from Microsoft.

Open VS Code, go to the Extensions panel (Ctrl+Shift+X), and search for:

```
Extension Pack for Java
```

Publisher: Microsoft  
This single pack includes everything you need: language support, debugging, project management, and Maven support.

That is all you need. No other software or build tools are required for this project.

---

## How to Run the Project

### Option A - Run directly from VS Code (easiest)

1. Open the project folder in VS Code:
   File > Open Folder > select the `StudentResultManagement` folder

2. Wait a moment for VS Code to detect the Java project and set up the classpath.

3. Open `src/Main.java`.

4. Click the "Run" button that appears above the `main` method, or press `F5`.

The terminal inside VS Code will open and the menu will appear.

### Option B - Run from the terminal manually

Open a terminal inside the project root folder (`StudentResultManagement/`).

Compile all source files:

```
javac -d out src/util/GradeCalculator.java src/model/Student.java src/service/FileService.java src/service/StudentService.java src/Main.java
```

Run the program:

```
java -cp out Main
```

On Windows PowerShell, the compile command is the same. Make sure you are inside the `StudentResultManagement` directory when you run these.

---

## Project Structure

```
StudentResultManagement/
|
|-- src/
|   |-- Main.java                      Entry point. Menu loop and all user input handling.
|   |
|   |-- model/
|   |   `-- Student.java               Student data class. Stores details and marks.
|   |
|   |-- service/
|   |   |-- StudentService.java        Business logic: add, view, search, update, delete.
|   |   `-- FileService.java           Saves and loads student data using file I/O.
|   |
|   `-- util/
|       `-- GradeCalculator.java       Maps percentage to letter grade (A+, A, B, C, D, F).
|
|-- data/
|   `-- students.dat                   Created automatically when you run the program.
|
|-- .gitignore
`-- README.md
```

---

## Features

- Add a student record with roll number, name, branch, and semester
- View all students in a formatted table
- Search a student by roll number
- Update student name, branch, or semester
- Delete a student record with a confirmation prompt
- Enter marks for 5 subjects (each out of 100)
- Automatically calculate total marks, percentage, and grade
- Save all data to a binary file on exit
- Load saved data automatically on the next run
- Input validation throughout (marks range, semester range, duplicate roll numbers)

---

## Grading Scale

| Percentage    | Grade           |
|---------------|-----------------|
| 90 and above  | A+ (Outstanding)|
| 75 to 89      | A  (Excellent)  |
| 60 to 74      | B  (Good)       |
| 50 to 59      | C  (Average)    |
| 40 to 49      | D  (Pass)       |
| Below 40      | F  (Fail)       |

---

## Data Storage

Student data is stored in `data/students.dat` using Java Object Serialization.
The file is created automatically on first exit. There is no database or internet connection required.

---

## Technology Used

- Core Java (JDK 8 or above)
- Object-Oriented Programming (classes, encapsulation, inheritance)
- ArrayList for runtime storage
- ObjectOutputStream / ObjectInputStream for file persistence
- Scanner for console input
- Exception Handling for invalid inputs

---

## University Details

- University  : Rajasthan Technical University (RTU)
- Subject     : Java Programming Practical
- Semester    : 4th Semester
- Project Type: Console-Based Application
