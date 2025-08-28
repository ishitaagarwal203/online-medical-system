import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.*;

@WebServlet("/verify-otp")
public class VerifyOtpServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        String userOtp = request.getParameter("otp");

        // Don’t create new session if expired
        HttpSession session = request.getSession(false);

        if (session == null) {
            request.setAttribute("errorMessage", "Session expired. Please request a new OTP.");
            RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/views/passreset/otp.jsp");
            rd.forward(request, response);
            return;
        }

        String generatedOtp = (String) session.getAttribute("otp");

        if (generatedOtp != null && generatedOtp.equals(userOtp)) {
            // OTP correct ✅
            RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/views/pass reset/resetpass.html");
            rd.forward(request, response);
        } else {
            // OTP incorrect ❌
            request.setAttribute("errorMessage", "Invalid OTP, please try again.");
            RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/views/passreset/otp.jsp");
            rd.forward(request, response);
        }
    }
}