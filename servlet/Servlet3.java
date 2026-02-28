import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/Temperature")
public class Servlet3 extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
            int cel=Integer.parseInt(req.getParameter("temp"));
            int f=((9/5)*cel)+32;
            PrintWriter out=resp.getWriter();
            out.println("Fahrenheit: .F"+f);
    }
}
