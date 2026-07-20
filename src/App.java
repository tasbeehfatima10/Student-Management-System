import java.util.ArrayList;
import java.util.Scanner;

public class App {

    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    running = false;
                    System.out.println("Exiting program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select a number between 1 and 4.");
            }
            System.out.println();
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("===== Student Management System =====");
        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Exit");
        System.out.println("=======================================");
    }

    private static void addStudent() {
        System.out.println("--- Add Student ---");

        int id = readInt("Enter Student ID: ");

        if (findStudentById(id) != null) {
            System.out.println("A student with ID " + id + " already exists. Cannot add duplicate ID.");
            return;
        }

        String name = readNonEmptyString("Enter Student Name: ");
        double marks = readDouble("Enter Student Marks: ");

        Student student = new Student(id, name, marks);
        students.add(student);

        System.out.println("Student added successfully!");
    }

    private static void viewStudents() {
        System.out.println("--- All Students ---");

        if (students.isEmpty()) {
            System.out.println("No students found. The list is empty.");
            return;
        }

        for (Student s : students) {
            System.out.println(s);
        }
    }

    private static void searchStudent() {
        System.out.println("--- Search Student by ID ---");

        if (students.isEmpty()) {
            System.out.println("No students found. The list is empty.");
            return;
        }

        int id = readInt("Enter Student ID to search: ");
        Student found = findStudentById(id);

        if (found != null) {
            System.out.println("Student found:");
            System.out.println(found);
        } else {
            System.out.println("No student found with ID " + id);
        }
    }

    private static Student findStudentById(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    // ---------- Input helper methods ----------

    private static int readInt(String prompt) {
        int value;
        while (true) {
            try {
                System.out.print(prompt);
                value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        double value;
        while (true) {
            try {
                System.out.print(prompt);
                value = Double.parseDouble(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    private static String readNonEmptyString(String prompt) {
        String value;
        while (true) {
            System.out.print(prompt);
            value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Input cannot be empty. Please try again.");
        }
    }
}
