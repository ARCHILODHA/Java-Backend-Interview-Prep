import jakarta.servlet.Servlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class ServletIntroduction implements Servlet {

    @Override
    public void init(
            jakarta.servlet.ServletConfig config
    ) throws ServletException {
        System.out.println("Servlet initialized");
    }

    @Override
    public void service(
            ServletRequest request,
            ServletResponse response
    ) throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<h1>Hello from Java Servlet!</h1>");
    }

    @Override
    public void destroy() {
        System.out.println("Servlet destroyed");
    }

    @Override
    public jakarta.servlet.ServletConfig getServletConfig() {
        return null;
    }

    @Override
    public String getServletInfo() {
        return "My First Servlet";
    }
}
