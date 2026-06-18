package com.student.dao;

import com.student.model.Student;
import java.util.List;

public interface StudentDAO {
    void addStudent(Student student);
    List<Student> getAllStudents();
    Student getStudentById(int id);
    boolean updateStudent(Student student);
    boolean deleteStudent(int id);
    List<Student> getStudentsByCourse(String course);
    List<Student> getStudentsSortedByMarks();
}
