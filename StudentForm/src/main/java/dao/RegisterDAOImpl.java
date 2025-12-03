package dao;

import beans.Register;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import factory.DBConn; // your DB connection factory

public class RegisterDAOImpl implements RegisterDAO {

    private static RegisterDAOImpl instance; // singleton instance
    private Connection conn;

    // Private constructor
    private RegisterDAOImpl() {
        try {
            conn = DBConn.getConn(); // get connection from factory
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Public method to get singleton instance
    public static RegisterDAOImpl getInstance() {
        if (instance == null) {
            instance = new RegisterDAOImpl();
        }
        return instance;
    }

    @Override
    public int registerStudent(Register register) {
        int status = 0;
        String sql = "INSERT INTO student_details (name, roll_number, gender, branch, year_semester, contact_number) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, register.getName());
            ps.setString(2, register.getRollNumber());
            ps.setString(3, register.getGender());
            ps.setString(4, register.getBranch());
            ps.setString(5, register.getYearSemester());
            ps.setString(6, register.getContactNumber());

            status = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return status;
    }

    @Override
    public List<Register> getAllStudents() {
        List<Register> students = new ArrayList<>();
        String sql = "SELECT * FROM student_details";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Register r = new Register(
                    rs.getString("name"),
                    rs.getString("roll_number"),
                    rs.getString("gender"),
                    rs.getString("branch"),
                    rs.getString("year_semester"),
                    rs.getString("contact_number")
                );
                students.add(r);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }

    @Override
    public Register getStudentByRollNumber(String rollNumber) {
        Register student = null;
        String sql = "SELECT * FROM student_details WHERE roll_number = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, rollNumber);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                student = new Register(
                    rs.getString("name"),
                    rs.getString("roll_number"),
                    rs.getString("gender"),
                    rs.getString("branch"),
                    rs.getString("year_semester"),
                    rs.getString("contact_number")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return student;
    }
}
