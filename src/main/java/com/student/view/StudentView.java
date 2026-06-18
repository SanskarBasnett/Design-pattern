package com.student.view;

import com.student.controller.StudentController;
import com.student.model.Student;

import java.util.List;
import java.util.Scanner;

public class StudentView {
    private final StudentController controller;
    private final Scanner scanner;

    public StudentView(StudentController controller) {
        this.controller = controller;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = getIntInput("Enter Choice: ");
            System.out.println();

            try {
                switch (choice) {
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        viewAllStudents();
                        break;
                    case 3:
                        searchStudent();
                        break;
                    case 4:
                        updateStudent();
                        break;
                    case 5:
                        deleteStudent();
                        break;
                    case 6:
                        running = false;
                        System.out.println("Exiting application. Goodbye!");
                        break;
                    case 7:
                        sortByMarks();
                        break;
                    case 8:
                        searchByCourse();
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
            System.out.println();
        }
        scanner.close();
    }

    private void printMenu() {
        System.out.println("===== STUDENT MANAGEMENT SYSTEM =====");
        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
        System.out.println("--- Bonus Features ---");
        System.out.println("7. Sort Students by Marks");
        System.out.println("8. Search Students by Course");
        System.out.println();
    }

    private void addStudent() {
        System.out.println("--- Add New Student ---");
        int id = getIntInput("Enter Student ID: ");
        scanner.nextLine();
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine().trim();

        String email;
        while (true) {
            System.out.print("Enter Email: ");
            email = scanner.nextLine().trim();
            if (StudentController.validateEmail(email)) {
                break;
            }
            System.out.println("Invalid email. Must contain '@'.");
        }

        System.out.print("Enter Course: ");
        String course = scanner.nextLine().trim();

        double marks;
        while (true) {
            marks = getDoubleInput("Enter Marks (0-100): ");
            if (StudentController.validateMarks(marks)) {
                break;
            }
            System.out.println("Invalid marks. Must be between 0 and 100.");
        }

        controller.addStudent(id, name, email, course, marks);
        System.out.println("Student added successfully!");
    }

    private void viewAllStudents() {
        System.out.println("--- All Students ---");
        List<Student> students = controller.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            printStudentTable(students);
        }
    }

    private void searchStudent() {
        System.out.println("--- Search Student ---");
        int id = getIntInput("Enter Student ID: ");
        Student student = controller.getStudentById(id);
        printStudentTable(List.of(student));
    }

    private void updateStudent() {
        System.out.println("--- Update Student ---");
        int id = getIntInput("Enter Student ID to update: ");
        Student existing = controller.getStudentById(id);
        System.out.println("Current details:");
        printStudentTable(List.of(existing));

        scanner.nextLine();
        System.out.print("Enter new Name (" + existing.getStudentName() + "): ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) name = existing.getStudentName();

        String email;
        while (true) {
            System.out.print("Enter new Email (" + existing.getEmail() + "): ");
            email = scanner.nextLine().trim();
            if (email.isEmpty()) {
                email = existing.getEmail();
                break;
            }
            if (StudentController.validateEmail(email)) {
                break;
            }
            System.out.println("Invalid email. Must contain '@'.");
        }

        System.out.print("Enter new Course (" + existing.getCourse() + "): ");
        String course = scanner.nextLine().trim();
        if (course.isEmpty()) course = existing.getCourse();

        double marks;
        while (true) {
            System.out.print("Enter new Marks (" + existing.getMarks() + "): ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                marks = existing.getMarks();
                break;
            }
            try {
                marks = Double.parseDouble(input);
                if (StudentController.validateMarks(marks)) {
                    break;
                }
                System.out.println("Invalid marks. Must be between 0 and 100.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a number.");
            }
        }

        controller.updateStudent(id, name, email, course, marks);
        System.out.println("Student updated successfully!");
    }

    private void deleteStudent() {
        System.out.println("--- Delete Student ---");
        int id = getIntInput("Enter Student ID to delete: ");
        controller.deleteStudent(id);
        System.out.println("Student deleted successfully!");
    }

    private void sortByMarks() {
        System.out.println("--- Students Sorted by Marks ---");
        List<Student> students = controller.getStudentsSortedByMarks();
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            printStudentTable(students);
        }
    }

    private void searchByCourse() {
        System.out.println("--- Search Students by Course ---");
        scanner.nextLine();
        System.out.print("Enter Course Name: ");
        String course = scanner.nextLine().trim();
        List<Student> students = controller.getStudentsByCourse(course);
        if (students.isEmpty()) {
            System.out.println("No students found for course: " + course);
        } else {
            printStudentTable(students);
        }
    }

    private void printStudentTable(List<Student> students) {
        System.out.println("+------------+----------------------+---------------------------+-----------------+--------+");
        System.out.println("| Student ID | Student Name         | Email                     | Course          | Marks  |");
        System.out.println("+------------+----------------------+---------------------------+-----------------+--------+");
        for (Student s : students) {
            System.out.println(s);
        }
        System.out.println("+------------+----------------------+---------------------------+-----------------+--------+");
    }

    private int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. " + prompt);
            scanner.next();
        }
        int value = scanner.nextInt();
        return value;
    }

    private double getDoubleInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid input. " + prompt);
            scanner.next();
        }
        return scanner.nextDouble();
    }
}
