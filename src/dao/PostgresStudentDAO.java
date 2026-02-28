package dao;

import model.Student;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PostgresStudentDAO implements StudentDAO {

    private final String url = "jdbc:postgresql://localhost:5432/studentdb";
    private final String username = "postgres";
    private final String password = "Ricky@0603"; 

    private Connection getConnection() throws Exception {
        Class.forName("org.postgresql.Driver");
        return DriverManager.getConnection(url, username, password);
    }

    @Override
    public void addStudent(Student student) throws Exception {

        String sql = "INSERT INTO student(name, age, email, mobile) VALUES (?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getName());
            ps.setInt(2, student.getAge());
            ps.setString(3, student.getEmail());
            ps.setString(4, student.getMobile());

            ps.executeUpdate();
            System.out.println("Student added successfully.");
        }
    }

    @Override
    public List<Student> getAllStudents() throws Exception {

        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM student";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Student s = new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getInt("age"),
                        rs.getString("mobile")
                );
                list.add(s);
            }
        }

        return list;
    }

    @Override
    public void updateStudent(Student student) throws Exception {

        String sql = "UPDATE student SET name=?, age=?, email=?, mobile=? WHERE id=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getName());
            ps.setInt(2, student.getAge());
            ps.setString(3, student.getEmail());
            ps.setString(4, student.getMobile());
            ps.setInt(5, student.getId());

            ps.executeUpdate();
            System.out.println("Student updated successfully.");
        }
    }

    @Override
    public void deleteStudent(int id) throws Exception {

        String sql = "DELETE FROM student WHERE id=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Student deleted successfully.");
        }
    }
}