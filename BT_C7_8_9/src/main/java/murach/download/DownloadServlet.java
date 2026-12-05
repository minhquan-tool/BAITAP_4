package murach.download;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Set;
import murach.business.User;
import murach.data.UserIO;
import murach.util.CookieUtil;

/** Controller for Chapter 9 Exercise 1 (Music Download using JSTL and cookies). */
@WebServlet("/download")
public class DownloadServlet extends HttpServlet {
    private static final Set<String> VALID_PRODUCT_CODES = Set.of("8601", "pf01", "pf02", "jr01");
    private static final int TWO_YEARS_SECONDS = 60 * 60 * 24 * 365 * 2;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        String action = request.getParameter("action");
        if (action == null || action.isBlank()) {
            action = "viewAlbums";
        }

        String url;
        switch (action) {
            case "viewAlbums":
                String welcomeName = CookieUtil.getCookieValue(request.getCookies(), "firstNameCookie");
                if (!welcomeName.isEmpty()) {
                    request.setAttribute("welcomeName", welcomeName);
                }
                url = "/WEB-INF/c9ex1/index.jsp";
                break;
            case "checkUser":
                url = checkUser(request);
                break;
            case "viewCookies":
                url = "/WEB-INF/c9ex1/view_cookies.jsp";
                break;
            case "deleteCookies":
                url = deleteCookies(request, response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Unknown action.");
                return;
        }

        getServletContext().getRequestDispatcher(url).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");

        if ("registerUser".equals(action)) {
            String url = registerUser(request, response);
            getServletContext().getRequestDispatcher(url).forward(request, response);
            return;
        }
        response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Unknown action.");
    }

    private String checkUser(HttpServletRequest request) throws IOException {
        String productCode = request.getParameter("productCode");
        if (!isValidProductCode(productCode)) {
            request.setAttribute("error", "Unknown album selected.");
            return "/WEB-INF/c9ex1/index.jsp";
        }

        HttpSession session = request.getSession();
        session.setAttribute("productCode", productCode);
        User user = (User) session.getAttribute("user");

        if (user == null) {
            String emailAddress = CookieUtil.getCookieValue(request.getCookies(), "emailCookie");
            if (emailAddress.isEmpty()) {
                return "/WEB-INF/c9ex1/register.jsp";
            }
            Path storagePath = UserIO.resolveStoragePath(getServletContext());
            user = UserIO.getUser(emailAddress, storagePath);
            if (user == null) {
                return "/WEB-INF/c9ex1/register.jsp";
            }
            session.setAttribute("user", user);
        }

        return "/WEB-INF/c9ex1/" + productCode + "_download.jsp";
    }

    private String registerUser(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String email = trimParam(request.getParameter("email"));
        String firstName = trimParam(request.getParameter("firstName"));
        String lastName = trimParam(request.getParameter("lastName"));

        User user = new User(firstName, lastName, email);
        if (email.isEmpty() || !email.contains("@") || firstName.isEmpty() || lastName.isEmpty()) {
            request.setAttribute("user", user);
            request.setAttribute("error", "Please enter a valid email address, first name, and last name.");
            return "/WEB-INF/c9ex1/register.jsp";
        }

        Path storagePath = UserIO.resolveStoragePath(getServletContext());
        UserIO.add(user, storagePath);

        HttpSession session = request.getSession();
        session.setAttribute("user", user);

        addPersistentCookie(response, "emailCookie", email);
        addPersistentCookie(response, "firstNameCookie", firstName);

        String productCode = (String) session.getAttribute("productCode");
        if (!isValidProductCode(productCode)) {
            String welcomeName = firstName;
            request.setAttribute("welcomeName", welcomeName);
            return "/WEB-INF/c9ex1/index.jsp";
        }
        return "/WEB-INF/c9ex1/" + productCode + "_download.jsp";
    }

    private String deleteCookies(HttpServletRequest request, HttpServletResponse response) {
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (!"JSESSIONID".equals(cookie.getName())) {
                    Cookie cleared = new Cookie(cookie.getName(), "");
                    cleared.setMaxAge(0);
                    cleared.setPath("/");
                    response.addCookie(cleared);
                }
            }
        }
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.removeAttribute("user");
        }
        return "/WEB-INF/c9ex1/delete_cookies.jsp";
    }

    private static void addPersistentCookie(HttpServletResponse response, String name, String rawValue) {
        String encoded = URLEncoder.encode(rawValue, StandardCharsets.UTF_8);
        Cookie cookie = new Cookie(name, encoded);
        cookie.setMaxAge(TWO_YEARS_SECONDS);
        cookie.setPath("/");
        cookie.setHttpOnly(true);
        response.addCookie(cookie);
    }

    private static boolean isValidProductCode(String productCode) {
        return productCode != null && VALID_PRODUCT_CODES.contains(productCode);
    }

    private static String trimParam(String value) {
        return value == null ? "" : value.trim();
    }
}
