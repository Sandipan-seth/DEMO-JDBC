package com.student_management.dao;

import com.student_management.dto.StudentDTO;
import com.student_management.util.DBConnection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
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
        ps.setString(3,student.getDepartment());
        ps.setString(4,student.getEmail());
        ps.setDouble(5,student.getMarks());

        int row = ps.executeUpdate();
        System.out.println("Data Inserted Successfully" + row);

    }


    public void getAllStudents()  throws Exception {
        List<StudentDTO> lst = new ArrayList<>();
        String query = """
                SELECT * FROM students;
                """;
        Statement st = DBConnection.getConnection().createStatement();
        ResultSet rs = st.executeQuery(query);

        while(rs.next()){
            ResultSetMetaData rsmd = rs.getMetaData();

            int columnCount = rsmd.getColumnCount();
            for (int i = 1; i <= columnCount; i++) {
                System.out.print(rs.getString(i) + " ");
                StudentDTO student = new StudentDTO(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("department"),
                        rs.getString("email"),
                        rs.getDouble("marks")
                );

                lst.add(student);
            }

            System.out.println();
        }
//        return List.of();
    }
}
