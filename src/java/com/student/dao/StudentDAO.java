
package com.student.dao;

import com.student.model.Student;
import com.student.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    // READ: Fetch all students from database
    public List<Student> getAllStudents() throws SQLException {

        List<Student> list = new ArrayList<>();

        String sql = "SELECT id, matric_no, name, email, program FROM students ORDER BY id DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Student s = new Student(
                    rs.getInt("id"),
                    rs.getString("matric_no"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("program")
                );

                list.add(s);
            }
        }

        return list;
    }

    // CREATE: Add a new student to database
    public void addStudent(Student student) throws SQLException {

        String sql = "INSERT INTO students (matric_no, name, email, program) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, student.getMatricNo());
            stmt.setString(2, student.getName());
            stmt.setString(3, student.getEmail());
            stmt.setString(4, student.getProgram());

            stmt.executeUpdate();
        }
    }
}
