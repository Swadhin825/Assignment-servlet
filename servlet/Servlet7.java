import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
@WebServlet("/hidden")
public class Servlet7 extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        String userId = req.getParameter("userid");
        String name = req.getParameter("name");
        out.println("User ID (hidden): " + userId + "<br>");
        out.println("Name (entered): " + name + "<br>");
    }
}