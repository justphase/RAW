package service;

import model.Student;

import java.util.ArrayList;

/*
 * StudentService.java
 * Contains all business logic for managing student records.
 *
 * Operations covered:
 *   - Add a new student (with duplicate roll number check)
 *   - View all students
 *   - Search by roll number
 *   - Update name, branch, or semester
 *   - Delete a student record
 *   - Enter or update subject marks
 *   - Save all records to file
 */
public class StudentService {

    private ArrayList<Student> students;

    public StudentService() {
        this.students = FileService.loadStudents();

        if (students.isEmpty()) {
            System.out.println("No existing records found. Starting with an empty database.");
        } else {
            System.out.println(students.size() + " student record(s) loaded from file.");
        }
    }

    /*
     * Checks whether a roll number already exists in the list.
     * Roll numbers are stored in uppercase, so comparison is case-insensitive.
     */
    private boolean rollExists(String roll) {
        String normalized = roll.trim().toUpperCase();
        for (Student s : students) {
            if (s.getRollNumber().equals(normalized)) {
                return true;
            }
        }
        return false;
    }

    /*
     * Finds a student by roll number.
     * Returns null if no match is found.
     */
    public Student findByRoll(String roll) {
        String normalized = roll.trim().toUpperCase();
        for (Student s : students) {
            if (s.getRollNumber().equals(normalized)) {
                return s;
            }
        }
        return null;
    }

    /*
     * Adds a new student record.
     * Returns false if the roll number is already taken.
     */
    public boolean addStudent(String roll, String name, String branch, int semester) {
        if (rollExists(roll)) {
            return false;
        }
        students.add(new Student(roll, name, branch, semester));
        return true;
    }

    /*
     * Returns the full list of students.
     */
    public ArrayList<Student> getAllStudents() {
        return students;
    }

    /*
     * Updates a student's name, branch, and semester.
     * Fields with empty strings or invalid semester are left unchanged.
     * Returns false if the student is not found.
     */
    public boolean updateStudent(String roll, String newName, String newBranch, int newSemester) {
        Student s = findByRoll(roll);
        if (s == null) {
            return false;
        }

        if (newName != null && !newName.isEmpty()) {
            s.setName(newName);
        }
        if (newBranch != null && !newBranch.isEmpty()) {
            s.setBranch(newBranch);
        }
        if (newSemester >= 1 && newSemester <= 8) {
            s.setSemester(newSemester);
        }

        return true;
    }

    /*
     * Deletes a student record permanently.
     * Returns false if the student is not found.
     */
    public boolean deleteStudent(String roll) {
        Student s = findByRoll(roll);
        if (s == null) {
            return false;
        }
        students.remove(s);
        return true;
    }

    /*
     * Assigns subject marks to a student.
     * Marks must already be validated (0-100) before calling this method.
     * Returns false if the student is not found.
     */
    public boolean enterMarks(String roll, int[] marks) {
        Student s = findByRoll(roll);
        if (s == null) {
            return false;
        }
        s.setMarks(marks);  // setMarks() also triggers calculateResult() inside Student
        return true;
    }

    /*
     * Triggers a save to file. Called when the user exits the program.
     */
    public void saveAll() {
        FileService.saveStudents(students);
    }

    /*
     * Returns the total number of student records currently in memory.
     */
    public int count() {
        return students.size();
    }
}
