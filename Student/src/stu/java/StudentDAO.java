package stu.java;

import java.sql.*;
import java.util.*;

public class StudentDAO {

    // Insert new student
    public void addStudent(Student s) throws SQLException {
        Connection con = DBConection.getConnection();
        String sql = "INSERT INTO students(rollNo, name, department, marks) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, s.getRollNo());
        ps.setString(2, s.getName());
        ps.setString(3, s.getDepartment());
        ps.setDouble(4, s.getMarks());
        ps.executeUpdate();
        con.close();
    }

    // Fetch all students
    public List<Student> getAllStudents() throws SQLException {
        Connection con = DBConection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM students");
        List<Student> list = new ArrayList<>();
        while(rs.next()) {
            list.add(new Student(
                rs.getInt("rollNo"),
                rs.getString("name"),
                rs.getString("department"),
                rs.getDouble("marks")
            ));
        }
        con.close();
        return list;
    }
}