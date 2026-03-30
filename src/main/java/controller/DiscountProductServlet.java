package controller;

import dao.*;
import domain.*;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

@WebServlet("/discountproduct")
public class DiscountProductServlet extends HttpServlet {

    private DiscountProductDAO dao = new DiscountProductDAO();
    private ProductDAO productDAO = new ProductDAO();
    private DiscountTypeDAO typeDAO = new DiscountTypeDAO();
    private DiscountStatusDAO statusDAO = new DiscountStatusDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            req.setAttribute("discounts", dao.findAll());
            req.setAttribute("products", productDAO.findAll());
            req.setAttribute("types", typeDAO.findAll());
            req.setAttribute("statuses", statusDAO.findAll());

            req.getRequestDispatcher("/views/discountproducts.jsp").forward(req, resp);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        int productId = Integer.parseInt(req.getParameter("productId"));
        int typeId = Integer.parseInt(req.getParameter("typeId"));
        int statusId = Integer.parseInt(req.getParameter("statusId"));

        Date start = Date.valueOf(req.getParameter("startDate"));
        Date finish = Date.valueOf(req.getParameter("finishDate"));

        DiscountProduct d = new DiscountProduct(productId, typeId, statusId, start, finish);
        dao.insert(d);

        resp.sendRedirect("discountproduct");
    }
}