package murach.email;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Date;
import murach.business.User;
import murach.data.UserDB;
import murach.data.UserIO;

/** Controller for Chapter 8 Exercise 1 (Email List using EL and scopes). */
@WebServlet("/emailList")
public class EmailListServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        if (action == null || action.isBlank()) {
            action = "join";
        }

        String url = "/WEB-INF/c8ex1/index.jsp";
        if ("add".equals(action)) {
            String firstName = trimParam(request.getParameter("firstName"));
            String lastName = trimParam(request.getParameter("lastName"));
            String email = trimParam(request.getParameter("email"));

            User user = new User(firstName, lastName, email);
            if (email.isEmpty() || !email.contains("@") || firstName.isEmpty() || lastName.isEmpty()) {
                request.setAttribute("user", user);
                request.setAttribute("error", "Please enter a valid email address, first name, and last name.");
            } else {
                Path storagePath = UserIO.resolveStoragePath(getServletContext());
                UserDB.insert(user);
                UserIO.add(user, storagePath);

                ArrayList<User> users = UserIO.getUsers(storagePath);
                HttpSession session = request.getSession();
                session.setAttribute("users", users);

                request.setAttribute("user", user);
                request.setAttribute("currentDate", new Date());
                url = "/WEB-INF/c8ex1/thanks.jsp";
            }
        } else if (!"join".equals(action)) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Unknown action.");
            return;
        }

        getServletContext().getRequestDispatcher(url).forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }

    private static String trimParam(String value) {
        return value == null ? "" : value.trim();
    }
}
