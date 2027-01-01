import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import jakarta.servlet.ServletException;
import java.io.IOException;

public class CookieExample extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        Cookie cookie = new Cookie("username", "Rahul");

        cookie.setMaxAge(60 * 60);

        cookie.setHttpOnly(true);
        cookie.setSecure(true);

        response.addCookie(cookie);

        response.getWriter().println("Cookie created");
    }
}
