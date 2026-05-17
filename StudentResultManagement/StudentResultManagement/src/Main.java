import model.Student;
import service.StudentService;

import java.util.ArrayList;
import java.util.Scanner;

/*
 * Main.java
 * Entry point for the Student Information and Result Management System.
 *
 * Displays a numbered menu and routes each choice to the appropriate method.
 * Data is loaded from file on startup and saved back to file on exit.
 *
 * Project    : Student Information and Result Management System
 * University : Rajasthan Technical University (RTU)
 * Semester   : 4th Semester – Java Programming Practical
 * Language   : Core Java (JDK 8+)
 */
public class Main {

    static Scanner sc      = new Scanner(System.in);
    static StudentService service = new StudentService();

    public static void main(String[] args) {
        printHeader();

        int choice = -1;
        while (choice != 0) {
            printMenu();
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                choice = -1;
            }
            System.out.println();
            handleChoice(choice);
        }

        sc.close();
    }

    // -----------------------------------------------------------------------
    // Menu display
    // -----------------------------------------------------------------------

    static void printHeader() {
        System.out.println();
        System.out.println("======================================================");
        System.out.println("  STUDENT INFORMATION AND RESULT MANAGEMENT SYSTEM   ");
        System.out.println("  Rajasthan Technical University  |  4th Semester     ");
        System.out.println("======================================================");
        System.out.println();
    }

    static void printMenu() {
        System.out.println("\n--------- MAIN MENU ---------");
        System.out.println("1. Add Student Record");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by Roll Number");
        System.out.println("4. Update Student Details");
        System.out.println("5. Delete Student Record");
        System.out.println("6. Enter / Update Subject Marks");
        System.out.println("7. Display Result of a Student");
        System.out.println("0. Exit");
        System.out.println("-----------------------------");
        System.out.print("Enter your choice: ");
    }

    static void handleChoice(int choice) {
        switch (choice) {
            case 1:  addStudent();    break;
            case 2:  viewAll();       break;
            case 3:  searchStudent(); break;
            case 4:  updateStudent(); break;
            case 5:  deleteStudent(); break;
            case 6:  enterMarks();    break;
            case 7:  displayResult(); break;
            case 0:
                service.saveAll();
                System.out.println("Exiting system. All data has been saved. Goodbye.");
                break;
            default:
                System.out.println("Invalid choice. Please enter a number shown in the menu.");
        }
    }

    // -----------------------------------------------------------------------
    // 1. Add Student
    // -----------------------------------------------------------------------

    static void addStudent() {
        System.out.println("--- ADD STUDENT RECORD ---");

        System.out.print("Enter Roll Number        : ");
        String roll = sc.nextLine().trim();
        if (roll.isEmpty()) {
            System.out.println("Roll number cannot be empty. Operation cancelled.");
            return;
        }

        System.out.print("Enter Full Name          : ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty. Operation cancelled.");
            return;
        }

        System.out.print("Enter Branch (CSE/IT/ECE): ");
        String branch = sc.nextLine().trim();

        int semester = readSemester();

        boolean added = service.addStudent(roll, name, branch, semester);
        if (added) {
            System.out.println("Student record added successfully.");
        } else {
            System.out.println("A record with roll number '" + roll.toUpperCase() + "' already exists.");
        }
    }

    // -----------------------------------------------------------------------
    // 2. View All Students
    // -----------------------------------------------------------------------

    static void viewAll() {
        System.out.println("--- ALL STUDENT RECORDS ---");
        ArrayList<Student> list = service.getAllStudents();

        if (list.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println();
        System.out.printf("%-12s  %-25s  %-6s  %-9s  %-6s  %-10s  %s%n",
                "Roll No", "Name", "Branch", "Semester", "Total", "Percentage", "Grade");
        System.out.println("-".repeat(90));

        for (Student s : list) {
            System.out.printf("%-12s  %-25s  %-6s  %-9d  %-6d  %-10s  %s%n",
                    s.getRollNumber(),
                    s.getName(),
                    s.getBranch(),
                    s.getSemester(),
                    s.getTotalMarks(),
                    String.format("%.2f%%", s.getPercentage()),
                    s.getGrade());
        }

        System.out.println("-".repeat(90));
        System.out.println("Total records: " + list.size());
    }

    // -----------------------------------------------------------------------
    // 3. Search Student
    // -----------------------------------------------------------------------

    static void searchStudent() {
        System.out.println("--- SEARCH STUDENT ---");
        System.out.print("Enter Roll Number: ");
        String roll = sc.nextLine().trim();

        Student s = service.findByRoll(roll);
        if (s == null) {
            System.out.println("No record found for roll number: " + roll.toUpperCase());
        } else {
            printStudentDetails(s);
        }
    }

    // -----------------------------------------------------------------------
    // 4. Update Student Details
    // -----------------------------------------------------------------------

    static void updateStudent() {
        System.out.println("--- UPDATE STUDENT DETAILS ---");
        System.out.print("Enter Roll Number to update: ");
        String roll = sc.nextLine().trim();

        Student s = service.findByRoll(roll);
        if (s == null) {
            System.out.println("No record found for roll number: " + roll.toUpperCase());
            return;
        }

        System.out.println("Current Name     : " + s.getName());
        System.out.print("New Name         (press Enter to keep): ");
        String name = sc.nextLine().trim();

        System.out.println("Current Branch   : " + s.getBranch());
        System.out.print("New Branch       (press Enter to keep): ");
        String branch = sc.nextLine().trim();

        System.out.println("Current Semester : " + s.getSemester());
        System.out.print("New Semester 1-8 (press Enter to keep): ");
        String semInput = sc.nextLine().trim();

        int semester = s.getSemester();   // default: keep existing
        if (!semInput.isEmpty()) {
            try {
                int parsed = Integer.parseInt(semInput);
                if (parsed >= 1 && parsed <= 8) {
                    semester = parsed;
                } else {
                    System.out.println("Invalid semester value. Keeping existing semester.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Keeping existing semester.");
            }
        }

        service.updateStudent(roll, name, branch, semester);
        System.out.println("Student record updated successfully.");
    }

    // -----------------------------------------------------------------------
    // 5. Delete Student
    // -----------------------------------------------------------------------

    static void deleteStudent() {
        System.out.println("--- DELETE STUDENT RECORD ---");
        System.out.print("Enter Roll Number to delete: ");
        String roll = sc.nextLine().trim();

        Student s = service.findByRoll(roll);
        if (s == null) {
            System.out.println("No record found for roll number: " + roll.toUpperCase());
            return;
        }

        printStudentDetails(s);

        System.out.print("\nAre you sure you want to delete this record? (yes/no): ");
        String confirm = sc.nextLine().trim().toLowerCase();

        if (confirm.equals("yes") || confirm.equals("y")) {
            service.deleteStudent(roll);
            System.out.println("Record deleted successfully.");
        } else {
            System.out.println("Deletion cancelled. No changes made.");
        }
    }

    // -----------------------------------------------------------------------
    // 6. Enter / Update Marks
    // -----------------------------------------------------------------------

    static void enterMarks() {
        System.out.println("--- ENTER / UPDATE SUBJECT MARKS ---");
        System.out.print("Enter Roll Number: ");
        String roll = sc.nextLine().trim();

        Student s = service.findByRoll(roll);
        if (s == null) {
            System.out.println("No record found for roll number: " + roll.toUpperCase());
            return;
        }

        System.out.println("Entering marks for: " + s.getName() + " (" + s.getRollNumber() + ")");
        System.out.println("Each subject is out of 100. Total: 500.");

        int[] marks     = new int[5];
        String[] labels = {"Subject 1", "Subject 2", "Subject 3", "Subject 4", "Subject 5"};

        for (int i = 0; i < 5; i++) {
            int mark = -1;
            while (mark < 0 || mark > 100) {
                System.out.print("Marks for " + labels[i] + " (0-100): ");
                try {
                    mark = Integer.parseInt(sc.nextLine().trim());
                    if (mark < 0 || mark > 100) {
                        System.out.println("Invalid. Marks must be between 0 and 100.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid whole number.");
                    mark = -1;
                }
            }
            marks[i] = mark;
        }

        service.enterMarks(roll, marks);
        System.out.println("Marks saved. Result calculated successfully.");
    }

    // -----------------------------------------------------------------------
    // 7. Display Result
    // -----------------------------------------------------------------------

    static void displayResult() {
        System.out.println("--- STUDENT RESULT ---");
        System.out.print("Enter Roll Number: ");
        String roll = sc.nextLine().trim();

        Student s = service.findByRoll(roll);
        if (s == null) {
            System.out.println("No record found for roll number: " + roll.toUpperCase());
        } else {
            printResult(s);
        }
    }

    // -----------------------------------------------------------------------
    // Helper methods for formatted output
    // -----------------------------------------------------------------------

    static void printStudentDetails(Student s) {
        System.out.println();
        System.out.println("  Roll Number : " + s.getRollNumber());
        System.out.println("  Name        : " + s.getName());
        System.out.println("  Branch      : " + s.getBranch());
        System.out.println("  Semester    : " + s.getSemester());
    }

    static void printResult(Student s) {
        int[] marks     = s.getMarks();
        String[] labels = {"Subject 1", "Subject 2", "Subject 3", "Subject 4", "Subject 5"};

        System.out.println();
        System.out.println("  ----------- STUDENT RESULT -----------");
        System.out.printf ("  Roll Number : %s%n",  s.getRollNumber());
        System.out.printf ("  Name        : %s%n",  s.getName());
        System.out.printf ("  Branch      : %s   Semester: %d%n", s.getBranch(), s.getSemester());
        System.out.println("  --------------------------------------");

        for (int i = 0; i < 5; i++) {
            System.out.printf("  %-12s : %d%n", labels[i], marks[i]);
        }

        System.out.println("  --------------------------------------");
        System.out.printf ("  Total Marks  : %d / 500%n",        s.getTotalMarks());
        System.out.printf ("  Percentage   : %.2f%%%n",           s.getPercentage());
        System.out.printf ("  Grade        : %s%n",               s.getGrade());
        System.out.println("  --------------------------------------");
    }

    // -----------------------------------------------------------------------
    // Input helpers
    // -----------------------------------------------------------------------

    /*
     * Prompts until the user enters a valid semester number (1 to 8).
     */
    static int readSemester() {
        int semester = -1;
        while (semester < 1 || semester > 8) {
            System.out.print("Enter Semester (1-8)     : ");
            try {
                semester = Integer.parseInt(sc.nextLine().trim());
                if (semester < 1 || semester > 8) {
                    System.out.println("Semester must be between 1 and 8.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
        return semester;
    }
}
