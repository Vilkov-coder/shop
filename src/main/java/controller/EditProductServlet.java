package controller;

import dao.ProductDAO;
import domain.Product;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/editproduct")
public class EditProductServlet extends HttpServlet {

    private ProductDAO dao = new ProductDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            Product p = dao.findById(id);

            req.setAttribute("product", p);
            req.getRequestDispatcher("/views/editproduct.jsp").forward(req, resp);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");
        String trademark = req.getParameter("trademark");
        int count = Integer.parseInt(req.getParameter("count"));
        double cost = Double.parseDouble(req.getParameter("cost"));

        Product p = new Product(name, trademark, count, cost);
        p.setProductId(id);

        dao.update(p);

        resp.sendRedirect("product");
    }
}