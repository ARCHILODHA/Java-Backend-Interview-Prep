import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import jakarta.servlet.ServletException;
import java.io.IOException;

public class RequestDispatcherExample extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        request.setAttribute("message", "Welcome to Java!");

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("/welcome.jsp");

        dispatcher.forward(request, response);
    }
}
