import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class StackTraceServlet_Test04 extends HttpServlet {
    private static final Logger logger = LoggerFactory.getLogger(StackTraceServlet_Test04.class);

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        response.setContentType("text/plain");
        try {
            int result = 1 / 0;
        } catch (Exception e) {
            // Log the full exception details securely on the server side
            logger.error("An error occurred while processing the request", e);
            // Return a generic error message to the user without exposing sensitive details
            response.getWriter().println("An error occurred while processing your request. Please contact support.");
        }
    }
}
