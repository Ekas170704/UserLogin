import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.*;

public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
        throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Hardcoded validation for demo (replace with DB validation for real use)
        if("admin".equals(username) && "admin123".equals(password)) {
            out.println("<h3>Welcome, " + username + "!</h3>");
        } else {
            out.println("<h3>Invalid credentials. Please try again.</h3>");
        }
    }
}
