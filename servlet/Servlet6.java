import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/SimpleInterestServlet")
public class Servlet6 extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        double p = Double.parseDouble(req.getParameter("p"));
        double r = Double.parseDouble(req.getParameter("r"));
        double t = Double.parseDouble(req.getParameter("t"));

        double si = (p * r * t) / 100;

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.println("<h2>Simple Interest = " + si + "</h2>");
    }
}


