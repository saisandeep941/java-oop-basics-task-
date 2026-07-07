import java.util.ArrayList;
import java.util.Scanner;

/**
 * StudentManagementSystem.java
 * A menu-driven console application demonstrating:
 *  - Scanner for user input
 *  - Loops (while, for)
 *  - Conditional logic (if-else, switch)
 *  - A simple in-memory data store (ArrayList) for CRUD operations
 */
public class StudentManagementSystem {

    private static final ArrayList<Student> students = new ArrayList<>();
    private static final Scanner sc = new Scanner(System.in);
    private static int nextId = 1;

    public static void main(String[] args) {
        boolean running = true;

        // Main loop keeps showing the menu until the user chooses to exit
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewAllStudents();
                case 3 -> searchStudent();
                case 4 -> updateStudent();
                case 5 -> deleteStudent();
                case 6 -> {
                    System.out.println("Exiting... Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Please enter a number between 1 and 6.");
            }
            System.out.println();
        }
        sc.close();
    }

    private static void printMenu() {
        System.out.println("===== Student Management System =====");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Update Student Marks");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
    }

    private static void addStudent() {
        System.out.print("Enter student name: ");
        String name = sc.nextLine();
        int marks = readInt("Enter marks (0-100): ");

        // Conditional validation
        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks. Marks must be between 0 and 100. Student not added.");
            return;
        }

        Student student = new Student(nextId++, name, marks);
        students.add(student);
        System.out.println("Student added successfully: " + student);
    }

    private static void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println("---- All Students ----");
        // for-each loop over the list
        for (Student s : students) {
            System.out.println(s);
        }

        // Extra: compute and display class average using a simple for loop
        int total = 0;
        for (int i = 0; i < students.size(); i++) {
            total += students.get(i).getMarks();
        }
        double average = (double) total / students.size();
        System.out.printf("Class average: %.2f%n", average);
    }

    private static void searchStudent() {
        int id = readInt("Enter student ID to search: ");
        Student found = findById(id);

        if (found != null) {
            System.out.println("Found: " + found);
        } else {
            System.out.println("No student found with ID " + id);
        }
    }

    private static void updateStudent() {
        int id = readInt("Enter student ID to update: ");
        Student student = findById(id);

        if (student == null) {
            System.out.println("No student found with ID " + id);
            return;
        }

        int newMarks = readInt("Enter new marks (0-100): ");
        if (newMarks < 0 || newMarks > 100) {
            System.out.println("Invalid marks. Update cancelled.");
            return;
        }

        student.setMarks(newMarks);
        System.out.println("Updated: " + student);
    }

    private static void deleteStudent() {
        int id = readInt("Enter student ID to delete: ");
        Student student = findById(id);

        if (student == null) {
            System.out.println("No student found with ID " + id);
            return;
        }

        students.remove(student);
        System.out.println("Deleted student with ID " + id);
    }

    // Helper: linear search through the list
    private static Student findById(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    // Helper: safely read an integer, re-prompting on invalid input
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine();
            try {
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
