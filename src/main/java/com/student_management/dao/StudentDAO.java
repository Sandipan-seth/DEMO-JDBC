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
    public void addStudent(StudentDTO student) throws Exception {
        String query = """
                    INSERT INTO students VALUES (?,?,?,?,?);
                """;
        PreparedStatement ps = DBConnection.getConnection().prepareStatement(query);
        ps.setInt(1, student.getId());
        ps.setString(2, student.getName());
        ps.setString(3, student.getDepartment());
        ps.setString(4, student.getEmail());
        ps.setDouble(5, student.getMarks());

        int row = ps.executeUpdate();
        System.out.println("Data Inserted Successfully" + row);

    }


    public void getAllStudents() throws Exception {
        List<StudentDTO> lst = new ArrayList<>();
        String query = """
                SELECT * FROM students;
                """;
        Statement st = DBConnection.getConnection().createStatement();
        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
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

    public StudentDTO getStudentByID(int id) throws Exception {
        String pquery = """
                SELECT * FROM students
                WHERE id=?;
                """;
        PreparedStatement st = DBConnection.getConnection().prepareStatement(pquery);
        st.setInt(1, id);
        ResultSet rs = st.executeQuery();
        if (!rs.next()) {
            System.out.println("No such id...");
            return null;
        }
        return new StudentDTO(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("department"),
                rs.getString("email"),
                rs.getDouble("marks")
        );
    }

    public void updateStudent(StudentDTO updatedStudent) throws Exception{
        String pquery = """
                 UPDATE students
                 SET name = ?, department = ?, email = ?, marks = ?
                 WHERE id = ?;
                """;
        PreparedStatement st = DBConnection.getConnection().prepareStatement(pquery);
        st.setString(1, updatedStudent.getName());
        st.setString(2,updatedStudent.getDepartment());
        st.setString(3,updatedStudent.getEmail());
        st.setDouble(4,updatedStudent.getMarks());
        st.setInt(5,updatedStudent.getId());
        int rs = st.executeUpdate();
        System.out.println("Updated Successfully.....");

    }

    public void deleteStudent(int id) throws Exception{
        String pquery = """
                 DELETE FROM students
                 WHERE id = ?;
                """;
        PreparedStatement st = DBConnection.getConnection().prepareStatement(pquery);
        st.setInt(1,id);
        int rs = st.executeUpdate();
        System.out.println("Deleted Successfully.....");

    }
}
