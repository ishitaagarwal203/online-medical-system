
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/CheckDiseaseServ")
public class CheckDiseaseServ extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String[] symptoms = request.getParameterValues("symptoms");
        String doctor = "General Physician";
        String condition = "General check-up recommended.";
        String urgency = "Depends on the severity of symptoms";

        if (symptoms != null) {
            String combined = String.join(" ", symptoms).toLowerCase();

            // Cardiovascular & Respiratory
            if (combined.contains("chest pain") || combined.contains("palpitations")) {
                doctor = "Cardiologist / Pulmonologist";
                condition = "Possible heart attack, angina, asthma, or pneumonia.";
                urgency = "Emergency if chest pain is severe or sudden, or breathing is difficult.";
            } // Neurological
            else if (combined.contains("seizure") || combined.contains("headache") || combined.contains("dizziness")) {
                doctor = "Neurologist";
                condition = "Possible epilepsy, migraine, or neurological disorder.";
                urgency = "Emergency if seizure occurs or headache is severe and sudden.";
            } // Gastrointestinal
            else if ((combined.contains("abdominal pain") && combined.contains("vomiting")) || combined.contains("diarrhea")) {
                doctor = "Gastroenterologist";
                condition = "Could indicate ulcer, gastritis, food poisoning, or gallstones.";
                urgency = "Urgent if pain is severe, persistent, or accompanied by vomiting/blood.";
            } // Dermatological
            else if (combined.contains("rash") || combined.contains("itching") || combined.contains("swelling")) {
                doctor = "Dermatologist";
                condition = "Allergy, eczema, skin infection, or insect bite.";
                urgency = "Seek immediate help if rash spreads rapidly or there is swelling.";
            } // Gynecological
            else if (combined.contains("pregnancy") || combined.contains("period") || combined.contains("bleeding")) {
                doctor = "Gynecologist";
                condition = "Possible pregnancy complications, PCOS, or menstrual disorders.";
                urgency = "Urgent if severe bleeding, pain, or pregnancy-related emergency.";
            } // ENT
            else if (combined.contains("ear pain") || combined.contains("hearing loss") || combined.contains("sore throat")) {
                doctor = "ENT Specialist";
                condition = "Could indicate infection, sinusitis, or tonsillitis.";
                urgency = "Urgent if symptoms are persistent or severe.";
            } // Ophthalmology
            else if (combined.contains("blurred vision") || combined.contains("eye pain") || combined.contains("red eyes")) {
                doctor = "Ophthalmologist";
                condition = "Possible eye infection, glaucoma, or vision issues.";
                urgency = "Seek urgent care if vision suddenly changes or pain is severe.";
            } // Musculoskeletal
            else if (combined.contains("joint pain") || combined.contains("muscle pain") || combined.contains("back pain")) {
                doctor = "Orthopedic / Physiotherapist";
                condition = "Could indicate arthritis, sprain, strain, or back problems.";
                urgency = "Normal unless pain is severe or swelling occurs.";
            }

            response.setContentType("text/html");
            PrintWriter out = response.getWriter();

            out.println("<!DOCTYPE html>");
            out.println("<html lang='en'>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
            out.println("<title>Symptom Analysis Result</title>");
            out.println("<style>");
            out.println("body { font-family: 'Poppins', sans-serif; background: #f5f7fa; margin: 0; padding: 0; }");
            out.println(".container { max-width: 700px; margin: 50px auto; background: #fff; padding: 30px; border-radius: 12px; box-shadow: 0px 6px 18px rgba(0,0,0,0.1); }");
            out.println("h1 { text-align: center; color: #2c3e50; }");
            out.println(".section { margin-bottom: 20px; padding: 15px; border-radius: 10px; background: #f9f9f9; }");
            out.println(".doctor { font-size: 20px; font-weight: 600; color: #1a73e8; }");
            out.println(".condition { font-size: 16px; color: #333; margin-top: 5px; }");
            out.println(".urgency { display: inline-block; padding: 8px 14px; border-radius: 20px; font-weight: 600; }");
            out.println(".urgent { background: #ff4d4d; color: white; }");
            out.println(".warning { background: #ffcc00; color: black; }");
            out.println(".normal { background: #28a745; color: white; }");
            out.println(".btn { display: inline-block; margin-top: 20px; padding: 12px 25px; border-radius: 8px; background: #1a73e8; color: white; text-decoration: none; font-weight: 600; transition: 0.3s; }");
            out.println(".btn:hover { background: #0d47a1; }");
            out.println("</style>");
            out.println("</head>");
            out.println("<body>");
            out.println("<div class='container'>");
            out.println("<h1> Symptom Analysis Report</h1>");
            out.println("<div class='section'>");
            out.println("<p class='doctor'>Recommended Doctor: " + doctor + "</p>");
            out.println("<p class='condition'>Possible Conditions: " + condition + "</p>");

            if (urgency.toLowerCase().contains("emergency")) {
                out.println("<p class='urgency urgent'>" + urgency + "</p>");
            } else if (urgency.toLowerCase().contains("urgent")) {
                out.println("<p class='urgency warning'>" + urgency + "</p>");
            } else {
                out.println("<p class='urgency normal'>" + urgency + "</p>");
            }
            out.println("<div style='margin-top: 20px; padding: 15px; border-left: 5px solid #ffcc00; background: #fff8e1; border-radius: 8px;'>");
            out.println("<p style='margin:0; font-size:14px; color:#555;'> <b>Disclaimer:</b> If you have multiple symptoms or different types of problems at once, the result may vary. Please consult a nearby doctor first for an accurate diagnosis.</p>");
            out.println("</div>");
            out.println("</div>");
            out.println("<a href='homepage.html' class='btn'>Go to Home</a>");
            out.println("<a href='appointment.html' class='btn'>Book Appointment</a>");
            out.println("</div>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}
