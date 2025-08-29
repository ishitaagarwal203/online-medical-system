import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;
import javax.mail.*;
import javax.mail.internet.*;

public class SendOtpServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException ,ServletException{
        String email = request.getParameter("email");

        // Generate OTP
        String otp = String.valueOf(new Random().nextInt(900000) + 100000);

        // Store OTP in session
        HttpSession session = request.getSession();
        session.setAttribute("otp", otp);
        session.setAttribute("email", email);

        // Send email using JavaMail
        final String fromEmail = "medicalservicescura@gmail.com"; // your email
        final String password = "vdzlwzbjsyjeclus";   // use App Password (not normal Gmail pwd)

         // Gmail SMTP server settings
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true"); // enable STARTTLS
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.ssl.protocols", "TLSv1.2");
        Session mailSession = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(fromEmail, password);
            }
        });

        try {
            Message msg = new MimeMessage(mailSession);
            msg.setFrom(new InternetAddress(fromEmail));
            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(email));
//            msg.setSubject("Your OTP Code");
//            msg.setText("Your OTP is: " + otp);

msg.setSubject("CURA - OTP Verification for Password Reset");

msg.setText("Dear User,\n\n"
        + "We received a request to reset your CURA Online Medical Services account password.\n"
        + "Your One-Time Password (OTP) is: " + otp + "\n\n"
        + "Please enter this OTP on the verification page to proceed with resetting your password.\n"
        + "This OTP is valid for 5 minutes.\n\n"
        + "If you did not request this, please ignore this email.\n\n"
        + "Regards,\n"
        + "Team CURA - Online Medical Services");

            Transport.send(msg);
    
            
            PrintWriter pw=response.getWriter();
            pw.println("<!DOCTYPE html>\n" +
"<html lang=\"en\">\n" +
"\n" +
"<head>\n" +
"    <meta charset=\"UTF-8\">\n" +
"    <title>Verify OTP</title>\n" +
"    <style>\n" +
"        body {\n" +
"            font-family: Arial, sans-serif;\n" +
"            display: flex;\n" +
"            justify-content: center;\n" +
"            align-items: center;\n" +
"            height: 100vh;\n" +
"            background: #f5f5f5;\n" +
"        }\n" +
"\n" +
"        .container {\n" +
"            background: white;\n" +
"            padding: 30px;\n" +
"            border-radius: 12px;\n" +
"            box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);\n" +
"            width: 320px;\n" +
"            text-align: center;\n" +
"        }\n" +
"\n" +
"        input,\n" +
"        button {\n" +
"            width: 100%;\n" +
"            padding: 10px;\n" +
"            margin: 8px 0;\n" +
"            border: 1px solid #ccc;\n" +
"            border-radius: 6px;\n" +
"        }\n" +
"\n" +
"        button {\n" +
"            background: #2196F3;\n" +
"            color: white;\n" +
"            border: none;\n" +
"            cursor: pointer;\n" +
"        }\n" +
"\n" +
"        button:hover {\n" +
"            background: #1976D2;\n" +
"        }\n" +
"    </style>\n" +
"</head>\n" +
"\n" +
"<body>\n" +
"    <div class=\"container\">\n" +
"        <h2>Verify OTP</h2>\n" +
"        <form action=\"VerifyOtpServlet\" method=\"post\">\n" +
"            <input type=\"text\" name=\"otp\" placeholder=\"Enter OTP\" maxlength=\"6\" required>\n" +
"            <button type=\"submit\">Verify</button>\n" +
"        </form>\n" +
"        <p><a href=\"resetpass.html\">Go to Reset Password</a></p>\n" +
"    </div>\n" +
"</body>\n" +
"\n" +
"</html>");
            
        // Forward to OTP page
//       getRequestDispatcher("/WEB-INF/views/passreset/otp.html");
//         rd.forward(request, response);
           } catch (MessagingException e) {
            e.printStackTrace();
            
        }

    }
}