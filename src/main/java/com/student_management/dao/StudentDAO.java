package com.student_management.dao;

import com.student_management.dto.StudentDTO;
import com.student_management.util.DBConnection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    public void addStudent(StudentDTO student) throws Exception{
        String query = """
                    INSERT INTO students VALUES (?,?,?,?,?);
                """;
        PreparedStatement ps = DBConnection.getConnection().prepareStatement(query);
        ps.setInt(1,student.getId());
        ps.setString(2,student.getName());
        ps.setString(3,student.getEmail());
        ps.setString(4,student.getDepartment());
        ps.setDouble(5,student.getMarks());

        int row = ps.executeUpdate();
        System.out.println("Data Inserted Successfully" + row);

    }
    public void getAllStudents()  throws Exception {
        // JDBC SELECT query
        List<StudentDTO> lst = new ArrayList<>();
        String query = """
                SELECT * FROM students;
                """;
        Statement st = DBConnection.getConnection().createStatement();
        ResultSet rs = st.executeQuery(query);

        while(rs.next()){
            System.out.println(rs.getInt(1));
        }
//        return List.of();
    }
}
