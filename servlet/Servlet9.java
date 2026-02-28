import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/SkillServlet")
public class Servlet9 extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String[] skills = request.getParameterValues("skill");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Your Selected Skills:</h2>");

        if (skills != null) {
            out.println("<ul>");
            for (String s : skills) {
                out.println("<li>" + s + "</li>");
            }
            out.println("</ul>");
        } else {
            out.println("<p>No skills selected.</p>");
        }

        out.println("</body></html>");
    }
}