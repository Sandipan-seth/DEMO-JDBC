package com.student_management.dto;

public class StudentDTO {
    private int id;
    private String name;
    private String email;
    private String department;
    private double marks;

    public StudentDTO(int id, String name, String department, String email, double marks){
        this.id = id;
        this.name=name;
        this.email=email;
        this.department=department;
        this.marks=marks;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
