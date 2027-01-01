import jakarta.servlet.ServletConfig;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import jakarta.servlet.ServletException;
import java.io.IOException;

public class ServletConfigExample extends HttpServlet {

    @Override
    public void init() throws ServletException {

        ServletConfig config = getServletConfig();

        String value = config.getInitParameter("adminName");

        System.out.println("Admin: " + value);
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws IOException {

        response.getWriter().println("ServletConfig Example");
    }
}
