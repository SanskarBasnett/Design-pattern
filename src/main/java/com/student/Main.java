package com.student;

import com.student.controller.StudentController;
import com.student.dao.StudentDAOImpl;
import com.student.view.StudentView;

public class Main {
    public static void main(String[] args) {
        StudentDAOImpl studentDAO = new StudentDAOImpl();
        StudentController controller = new StudentController(studentDAO);
        StudentView view = new StudentView(controller);
        view.start();
    }
}
