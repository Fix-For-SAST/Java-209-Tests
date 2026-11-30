import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class StackTraceServlet_Test01 extends HttpServlet {
    private static final Logger logger = LoggerFactory.getLogger(StackTraceServlet_Test01.class);

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            String num = req.getParameter("num");
            int result = 100 / Integer.parseInt(num);
            resp.getWriter().println("Result: " + result);
        } catch (Exception e) {
            logger.error("Error processing request", e);
            resp.getWriter().println("An error occurred while processing your request.");
        }
    }
}
