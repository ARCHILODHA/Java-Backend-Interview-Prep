import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import jakarta.servlet.ServletException;
import java.io.IOException;

public class ServletContextExample extends HttpServlet {

    @Override
    public void init() throws ServletException {

        ServletContext context = getServletContext();

        context.setAttribute("college", "Techno NJR");
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws IOException {

        ServletContext context = getServletContext();

        String college =
                (String) context.getAttribute("college");

        response.getWriter().println(college);
    }
}
