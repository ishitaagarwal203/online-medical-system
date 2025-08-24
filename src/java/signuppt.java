import java.io.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.Statement;
import javax.servlet.annotation.WebServlet;

@WebServlet("/signuppt")
public class signuppt extends HttpServlet
{
    public void doPost(HttpServletRequest req,
                       HttpServletResponse res) throws IOException,
                                                      ServletException
    {
        res.setContentType("text/html");
        PrintWriter pwl = res.getWriter();
        String em = req.getParameter("email");
        String pwd = req.getParameter("password");
        String nm = req.getParameter("name");
        String co = req.getParameter("contactNo");
        String add = req.getParameter("address");

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:XE", "system", "manager");
            
            // Check if email already exists
            String checkQuery = "SELECT email FROM signin_patients WHERE email = ?";
            PreparedStatement checkStmt = con.prepareStatement(checkQuery);
            checkStmt.setString(1, em);
            ResultSet rs = checkStmt.executeQuery();

            if(rs.next()) {
                // Email already exists
                pwl.println("<html><body>Email already registered.<br>"
                        + "<a href='signup-p.html'>Go back to registration</a></body></html>");
            } else {
                // Insert new patient
                String q1 = "insert into signin_patients values('"
                            + em + "','" + pwd + "','" + nm + "','" + co + "','" + add + "')";
                Statement stmt = con.createStatement();
                int x = stmt.executeUpdate(q1);
                
                if(x > 0) {
                    pwl.println("<html><body>Registration success<br>"
                                + "<a href='login-p.html'>Go to LogIn Page</a></body></html>");
                } else {
                    pwl.println("Registration unsuccess");
                }
            }

            con.close();
        } catch(Exception e) {
            pwl.println(e);
        }
    }
}
