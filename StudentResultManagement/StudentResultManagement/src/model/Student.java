package model;

import java.io.Serializable;

/*
 * Student.java
 * Holds all data for a single student: personal details and subject marks.
 * Implements Serializable so the object can be written directly to a file.
 *
 * Project  : Student Information and Result Management System
 * Platform : Core Java (JDK 8+)
 * Author   : RTU 4th Semester
 */
public class Student implements Serializable {

    private static final long serialVersionUID = 1L;

    private String rollNumber;
    private String name;
    private String branch;
    private int semester;
    private int[] marks;         // marks for 5 subjects, index 0 to 4
    private int totalMarks;
    private double percentage;
    private String grade;

    public Student(String rollNumber, String name, String branch, int semester) {
        this.rollNumber = rollNumber.trim().toUpperCase();
        this.name       = name.trim();
        this.branch     = branch.trim().toUpperCase();
        this.semester   = semester;
        this.marks      = new int[5];
        this.totalMarks = 0;
        this.percentage = 0.0;
        this.grade      = "N/A";
    }

    /*
     * Recalculates total, percentage, and grade using current marks array.
     * Must be called after marks are updated.
     */
    public void calculateResult() {
        totalMarks = 0;
        for (int m : marks) {
            totalMarks += m;
        }
        percentage = (totalMarks / 500.0) * 100.0;
        grade = util.GradeCalculator.getGrade(percentage);
    }

    // ---------- Getters ----------

    public String getRollNumber() {
        return rollNumber;
    }

    public String getName() {
        return name;
    }

    public String getBranch() {
        return branch;
    }

    public int getSemester() {
        return semester;
    }

    public int[] getMarks() {
        return marks;
    }

    public int getTotalMarks() {
        return totalMarks;
    }

    public double getPercentage() {
        return percentage;
    }

    public String getGrade() {
        return grade;
    }

    // ---------- Setters ----------

    public void setName(String name) {
        this.name = name.trim();
    }

    public void setBranch(String branch) {
        this.branch = branch.trim().toUpperCase();
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    /*
     * Setting marks also triggers a fresh result calculation.
     */
    public void setMarks(int[] marks) {
        this.marks = marks;
        calculateResult();
    }
}
