package servlets;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import beans.Register;
import dao.RegisterDAO;
import dao.RegisterDAOImpl;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Change this path to a folder on your PC for testing
    // Later you can move it to WEB-INF
    private static final String CSV_FILE_PATH = "C:\\Temp\\student_data.csv";

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // 1. Read form data
        String name = request.getParameter("name").trim();
        String rollNumber = request.getParameter("rollNumber").trim();
        String gender = request.getParameter("gender").trim();
        String branch = request.getParameter("branch").trim();
        String yearSemester = request.getParameter("yearSemester").trim();
        String contactNumber = request.getParameter("contactNumber").trim();

        System.out.println("Form data received: " + name + ", " + rollNumber);

        // 2. Save in database
        Register student = new Register(name, rollNumber, gender, branch, yearSemester, contactNumber);
        RegisterDAO dao = RegisterDAOImpl.getInstance();
        int status = dao.registerStudent(student);

        if (status > 0) {
            System.out.println("Database save successful!");

            // 3. Append data to CSV
            File csvFile = new File(CSV_FILE_PATH);
            boolean isNewFile = !csvFile.exists();

            try (FileWriter fw = new FileWriter(csvFile, true);
                 BufferedWriter bw = new BufferedWriter(fw);
                 PrintWriter pw = new PrintWriter(bw)) {

                if (isNewFile || csvFile.length() == 0) {
                    // write headers if file is new or empty
                    pw.println("Name,Roll Number,Gender,Branch,Year/Sem,Contact Number");
                    System.out.println("CSV headers written.");
                }

                // write student data
                pw.println(String.join(",", name, rollNumber, gender, branch, yearSemester, contactNumber));
                System.out.println("Data written to CSV successfully!");

            } catch (IOException e) {
                System.out.println("Error writing to CSV:");
                e.printStackTrace();
            }

            // 4. Redirect to success page
            response.sendRedirect("Success.jsp");

        } else {
            out.println("<h3>Registration Failed</h3>");
        }
    }
}
