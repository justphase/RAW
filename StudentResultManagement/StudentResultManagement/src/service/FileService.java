package service;

import model.Student;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

/*
 * FileService.java
 * Handles reading and writing student data to a binary file.
 *
 * Uses Java Object Serialization:
 *   - ObjectOutputStream to save the ArrayList<Student> to disk.
 *   - ObjectInputStream to load it back at program startup.
 *
 * Data file location: data/students.dat
 * The file is created automatically if it does not exist.
 */
public class FileService {

    private static final String DATA_FILE = "data/students.dat";

    private FileService() {
        // utility class
    }

    /*
     * Saves all student records to the data file.
     * Overwrites any previously saved file.
     */
    public static void saveStudents(ArrayList<Student> students) {
        try {
            File file = new File(DATA_FILE);
            file.getParentFile().mkdirs();   // create data/ folder if it is not there

            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file));
            out.writeObject(students);
            out.close();

            System.out.println("Data saved successfully. (" + students.size() + " record(s))");
        } catch (IOException e) {
            System.out.println("Error while saving data: " + e.getMessage());
        }
    }

    /*
     * Loads student records from the data file.
     * Returns an empty list if the file does not exist or cannot be read.
     */
    @SuppressWarnings("unchecked")
    public static ArrayList<Student> loadStudents() {
        ArrayList<Student> students = new ArrayList<>();
        File file = new File(DATA_FILE);

        if (!file.exists()) {
            return students;
        }

        try {
            ObjectInputStream in = new ObjectInputStream(new FileInputStream(file));
            students = (ArrayList<Student>) in.readObject();
            in.close();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Warning: Could not load saved data. Starting with empty records.");
            System.out.println("Reason: " + e.getMessage());
        }

        return students;
    }
}
