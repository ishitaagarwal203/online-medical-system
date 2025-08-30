
import java.io.IOException;
import java.io.PrintWriter;
import javax.mail.*;
import javax.mail.internet.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.util.Properties;

@WebServlet("/EmergencyRequestServlet")
public class EmergencyRequestServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String fullName = request.getParameter("fullName");
        String forWhom = request.getParameter("forWhom");
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");
        String address = request.getParameter("address");
        String reason = request.getParameter("reason");

        final String fromEmail = "medicalservicescura@gmail.com";
        final String password = "vdzlwzbjsyjeclus";

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props, new javax.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(fromEmail, password);
            }
        });

        try {
            Message msg = new MimeMessage(session);
            msg.setFrom(new InternetAddress(fromEmail));
            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(email));
            msg.setSubject("Ambulance Request Confirmation");

            String htmlMessage = "<!DOCTYPE html>"
                    + "<html lang='en'>"
                    + "<head>"
                    + "<meta charset='UTF-8'>"
                    + "<meta name='viewport' content='width=device-width, initial-scale=1.0'>"
                    + "<title>Emergency Request Confirmation</title>"
                    + "</head>"
                    + "<body style='font-family: Arial, sans-serif; background-color: #f9fafb; margin: 0; padding: 0;'>"
                    + "<table width='100%' cellpadding='0' cellspacing='0'>"
                    + "<tr>"
                    + "<td align='center'>"
                    + "<table width='600' cellpadding='0' cellspacing='0' style='background-color: #ffffff; border-radius: 12px; padding: 20px; box-shadow: 0 4px 15px rgba(0,0,0,0.1);'>"
                    + "<tr>"
                    + "<td style='text-align: center;'>"
                    + "<h2 style='color: #1a797f;'>CURA Online Medical Services</h2>"
                    + "<p style='color: #475467; font-size: 16px;'>Your emergency ambulance request has been received successfully.</p>"
                    + "</td>"
                    + "</tr>"
                    + "<tr>"
                    + "<td>"
                    + "<table width='100%' cellpadding='0' cellspacing='0'>"
                    + "<tr><td style='padding: 8px 0;'><strong>Name:</strong> " + fullName + "</td></tr>"
                    + "<tr><td style='padding: 8px 0;'><strong>For:</strong> " + forWhom + "</td></tr>"
                    + "<tr><td style='padding: 8px 0;'><strong>Phone:</strong> " + phone + "</td></tr>"
                    + "<tr><td style='padding: 8px 0;'><strong>Pickup Address:</strong> " + address + "</td></tr>"
                    + "<tr><td style='padding: 8px 0;'><strong>Reason:</strong> " + reason + "</td></tr>"
                    + "</table>"
                    + "</td>"
                    + "</tr>"
                    + "<tr>"
                    + "<td style='text-align: center; padding-top: 20px;'>"
                    + "<a href='https://cura-medical-services.com' style='display: inline-block; padding: 10px 20px; background-color: #1a797f; color: #ffffff; border-radius: 8px; text-decoration: none; font-weight: 600;'>Visit CURA</a>"
                    + "</td>"
                    + "</tr>"
                    + "<tr>"
                    + "<td style='padding-top: 16px; text-align: center; color: #667085; font-size: 12px;'>"
                    + "© 2025 CURA Online Medical Services. All rights reserved."
                    + "</td>"
                    + "</tr>"
                    + "</table>"
                    + "</td>"
                    + "</tr>"
                    + "</table>"
                    + "</body>"
                    + "</html>";

// send the email
            msg.setContent(htmlMessage, "text/html; charset=utf-8");
            Transport.send(msg);

            response.setContentType("text/html");
            PrintWriter out = response.getWriter();
            out.println("<!DOCTYPE html>");
            out.println("<html lang='en'>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
            out.println("<title>Ambulance Request Confirmation</title>");
            out.println("<style>");
            out.println("body { font-family: 'Poppins', sans-serif; background-color: #e6f7f6; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }");
            out.println(".card { background: #ffffff; padding: 50px 35px; border-radius: 20px; box-shadow: 0 15px 40px rgba(16, 24, 40, 0.12); text-align: center; max-width: 500px; width: 90%; position: relative; }");
            out.println(".card::before { content: '\\2714'; font-size: 50px; color: #1a797f; position: absolute; top: -25px; left: 50%; transform: translateX(-50%); background: #ffffff; border-radius: 50%; padding: 10px; box-shadow: 0 5px 15px rgba(0,0,0,0.1); }");
            out.println("h1 { color: #1a797f; margin-bottom: 20px; font-size: 28px; }");
            out.println("p { color: #475467; margin-bottom: 20px; font-size: 16px; line-height: 1.5; }");
            out.println(".btn { display: inline-block; padding: 14px 28px; background: #1a797f; color: #ffffff; border-radius: 14px; text-decoration: none; font-weight: 600; font-size: 16px; transition: all 0.2s ease; box-shadow: 0 4px 12px rgba(26, 121, 127, 0.3); }");
            out.println(".btn:hover { background: #16686d; transform: translateY(-3px); box-shadow: 0 6px 18px rgba(26, 121, 127, 0.4); }");
            out.println("</style>");
            out.println("</head>");
            out.println("<body>");
            out.println("<div class='card'>");
            out.println("<h1>Ambulance on the Way!</h1>");
            out.println("<p>Thank you, <strong>" + fullName + "</strong>. Your ambulance request has been successfully received.</p>");
            out.println("<p>Check your email: <strong>" + email + "</strong> for confirmation and estimated arrival details.</p>");
            out.println("<a class='btn' href='homepage.html'>Go to Home Page</a>");
            out.println("</div>");
            out.println("</body>");
            out.println("</html>");

        } catch (Exception e) {
            throw new ServletException("Email sending failed: " + e.getMessage());
        }
    }
}
