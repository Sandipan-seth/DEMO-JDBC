package com.student_management.bo;

import com.student_management.dto.StudentDTO;
import com.student_management.dao.StudentDAO;

public class StudentBO {
    private final StudentDAO studentDAO = new StudentDAO();

    public void addStudent(StudentDTO student) {

        if (student.getMarks() < 0 ||
                student.getMarks() > 100) {
            throw new IllegalArgumentException(
                    "Invalid marks"
            );
        }

        studentDAO.addStudent(student);
    }
}
