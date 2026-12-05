package com.student_management.bo;

import java.util.*;


import com.student_management.dto.StudentDTO;
import com.student_management.dao.StudentDAO;

public class StudentBO {
    private final StudentDAO studentDAO = new StudentDAO();
    Scanner sc = new Scanner(System.in);

    public void addStudent(StudentDTO student) throws Exception {

        if (student.getMarks() < 0 ||
                student.getMarks() > 100) {
            throw new IllegalArgumentException(
                    "Invalid marks"
            );
        }

        if(!student.getEmail().contains("@")){
            throw new IllegalArgumentException(
                    "Invalid email"
            );
        }

        studentDAO.addStudent(student);
    }

    public void getAllStudents() throws Exception {
        studentDAO.getAllStudents();
    }

    public StudentDTO getStudentByID(int id) throws Exception{
        return studentDAO.getStudentByID(id);
    }

    public void updateStudent(StudentDTO updatedStudent) throws Exception {
        if (updatedStudent.getMarks() < 0 ||
                updatedStudent.getMarks() > 100) {
            throw new IllegalArgumentException(
                    "Invalid marks"
            );
        }

        if(!updatedStudent.getEmail().contains("@")){
            throw new IllegalArgumentException(
                    "Invalid email"
            );
        }

        studentDAO.updateStudent(updatedStudent);
    }

    public void deleteStudent(int id) throws Exception {
        System.out.println("Are You Sure??? Y or N");
        String confirmation = sc.nextLine();
        if(!(confirmation.equalsIgnoreCase("Y") || confirmation.equalsIgnoreCase("Yes"))){
            System.out.println("Thank you for Confirming....");
            return;
        }
        System.out.println("Thank you for Confirming....");
        studentDAO.deleteStudent(id);
    }
}
