package controller;

import dao.ProductDAO;
import domain.Product;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/product")
public class ProductServlet extends HttpServlet {

    private ProductDAO dao = new ProductDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            List<Product> list = dao.findAll();
            req.setAttribute("products", list);
            req.getRequestDispatcher("/views/product.jsp").forward(req, resp);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        String name = req.getParameter("name");
        String trademark = req.getParameter("trademark");
        int count = Integer.parseInt(req.getParameter("count"));
        double cost = Double.parseDouble(req.getParameter("cost"));

        Product p = new Product(name, trademark, count, cost);
        dao.insert(p);

        resp.sendRedirect("product");
    }
}