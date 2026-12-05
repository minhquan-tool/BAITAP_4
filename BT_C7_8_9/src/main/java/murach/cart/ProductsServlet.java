package murach.cart;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import murach.business.Product;
import murach.data.ProductIO;

/** Loads products from WEB-INF/products.txt into the session for Chapter 9 Exercise 2. */
@WebServlet("/loadProducts")
public class ProductsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        ArrayList<Product> products = ProductIO.getProducts(getServletContext());
        HttpSession session = request.getSession();
        session.setAttribute("products", products);

        getServletContext().getRequestDispatcher("/WEB-INF/products.jsp").forward(request, response);
    }
}
