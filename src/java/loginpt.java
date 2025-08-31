import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class loginpt extends HttpServlet {

    public void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {
        res.setContentType("text/html");
        PrintWriter pw1 = res.getWriter();
        String uid = req.getParameter("email");
        String pass = req.getParameter("password");
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "system", "manager");
            Statement stmt = con.createStatement();
            String q1 = "select * from signin_patients where email='" + uid + "' and password='"+pass+"'";
            ResultSet rs = stmt.executeQuery(q1);
            if (rs.next()) {
               res.sendRedirect("homepage.html");
            } else {
                 pw1.println("<script type='text/javascript'>");
                pw1.println("alert('Login failed. Invalid email or password.');");
                pw1.println("window.location='login-p.html';");
                pw1.println("</script>");
            }
            con.close();
        } catch (Exception e) {
            pw1.println(e);
        }
    }
}
