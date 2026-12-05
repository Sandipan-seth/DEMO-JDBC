package com.student_management.main;

import com.student_management.dto.StudentDTO;
import com.student_management.bo.StudentBO;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        StudentBO studentBO = new StudentBO();

        while (true) {

            System.out.println("\n========== STUDENT MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student By ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("\n--- Add Student ---");

                    System.out.print("Enter Id: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    StudentDTO student = new StudentDTO(
                            id, name, email, department, marks
                    );

                    studentBO.addStudent(student);

                    break;

                case 2:
                    System.out.println("\n--- All Students ---");
                    studentBO.getAllStudents();
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    int idd = sc.nextInt();

                    StudentDTO studentt = studentBO.getStudentByID(idd);
                    System.out.print(studentt.getId()+" ");
                    System.out.print(studentt.getName()+" ");
                    System.out.print(studentt.getEmail()+" ");
                    System.out.print(studentt.getDepartment()+" ");
                    System.out.print(studentt.getMarks()+" ");
                    System.out.println();
                    break;

                case 4:
                    System.out.print("Enter the ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Email: ");
                    String newEmail = sc.nextLine();

                    System.out.print("Enter New Department: ");
                    String newDepartment = sc.nextLine();

                    System.out.print("Enter New Marks: ");
                    double newMarks = sc.nextDouble();

                    StudentDTO updatedStudent = new StudentDTO(
                            updateId, newName, newEmail,
                            newDepartment, newMarks
                    );

                    studentBO.updateStudent(updatedStudent);
                    break;

                case 5:
                    System.out.print("Enter Student ID: ");
                    int deleteId = sc.nextInt();

//                    studentBO.deleteStudent(deleteId);
                    break;

                case 6:
                    System.out.println("Thank you for using Student Management System!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice! Try Again.");
            }
        }
    }
}