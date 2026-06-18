package com.student.controller;

import com.student.dao.StudentDAO;
import com.student.model.Student;

import java.util.List;

public class StudentController {
    private final StudentDAO studentDAO;

    public StudentController(StudentDAO studentDAO) {
        this.studentDAO = studentDAO;
    }

    public void addStudent(int id, String name, String email, String course, double marks) {
        if (studentDAO.getStudentById(id) != null) {
            throw new IllegalArgumentException("Student ID " + id + " already exists.");
        }
        Student student = new Student(id, name, email, course, marks);
        studentDAO.addStudent(student);
    }

    public List<Student> getAllStudents() {
        return studentDAO.getAllStudents();
    }

    public Student getStudentById(int id) {
        Student student = studentDAO.getStudentById(id);
        if (student == null) {
            throw new IllegalArgumentException("Student with ID " + id + " not found.");
        }
        return student;
    }

    public boolean updateStudent(int id, String name, String email, String course, double marks) {
        Student existing = studentDAO.getStudentById(id);
        if (existing == null) {
            throw new IllegalArgumentException("Student with ID " + id + " not found.");
        }
        Student updated = new Student(id, name, email, course, marks);
        return studentDAO.updateStudent(updated);
    }

    public boolean deleteStudent(int id) {
        boolean deleted = studentDAO.deleteStudent(id);
        if (!deleted) {
            throw new IllegalArgumentException("Student with ID " + id + " not found.");
        }
        return true;
    }

    public List<Student> getStudentsSortedByMarks() {
        return studentDAO.getStudentsSortedByMarks();
    }

    public List<Student> getStudentsByCourse(String course) {
        return studentDAO.getStudentsByCourse(course);
    }

    public static boolean validateEmail(String email) {
        return email != null && email.contains("@");
    }

    public static boolean validateMarks(double marks) {
        return marks >= 0 && marks <= 100;
    }
}
