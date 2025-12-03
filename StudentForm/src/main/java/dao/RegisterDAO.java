package dao;

import beans.Register;
import java.util.List;

public interface RegisterDAO {
    
    // Register a new student
    public abstract int registerStudent(Register register);
    
    // Optional: get all students
    public abstract List<Register> getAllStudents();
    
    // Optional: get student by roll number
    public abstract Register getStudentByRollNumber(String rollNumber);
    
}
