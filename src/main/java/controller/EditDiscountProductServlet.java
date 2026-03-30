package controller;

import dao.DiscountProductDAO;
import dao.DiscountStatusDAO;
import dao.DiscountTypeDAO;
import dao.ProductDAO;
import domain.DiscountProduct;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Date;

@WebServlet("/editdiscountproduct")
public class EditDiscountProductServlet extends HttpServlet {

    private final DiscountProductDAO dao = new DiscountProductDAO();
    private final ProductDAO productDAO = new ProductDAO();
    private final DiscountTypeDAO typeDAO = new DiscountTypeDAO();
    private final DiscountStatusDAO statusDAO = new DiscountStatusDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            DiscountProduct item = dao.findById(id);

            req.setAttribute("discountProduct", item);
            req.setAttribute("products", productDAO.findAll());
            req.setAttribute("types", typeDAO.findAll());
            req.setAttribute("statuses", statusDAO.findAll());

            req.getRequestDispatcher("/views/editdiscountproduct.jsp").forward(req, resp);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        int productId = Integer.parseInt(req.getParameter("productId"));
        int typeId = Integer.parseInt(req.getParameter("typeId"));
        int statusId = Integer.parseInt(req.getParameter("statusId"));
        Date start = Date.valueOf(req.getParameter("startDate"));
        Date finish = Date.valueOf(req.getParameter("finishDate"));

        DiscountProduct item = new DiscountProduct(productId, typeId, statusId, start, finish);
        item.setDiscountProductId(id);

        dao.update(item);
        resp.sendRedirect("discountproduct");
    }
}