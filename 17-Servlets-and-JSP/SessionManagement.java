import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import jakarta.servlet.ServletException;
import java.io.IOException;

public class SessionManagement extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        HttpSession session = request.getSession();

        session.setAttribute("username", "Rahul");

        String name =
                (String) session.getAttribute("username");

        response.getWriter().println("Welcome " + name);
    }
}
