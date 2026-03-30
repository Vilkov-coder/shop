package controller;

import dao.DiscountTypeDAO;
import domain.DiscountType;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/discounttype")
public class DiscountTypeServlet extends HttpServlet {

    private DiscountTypeDAO dao = new DiscountTypeDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            List<DiscountType> list = dao.findAll();
            req.setAttribute("types", list);
            req.getRequestDispatcher("/views/discounttypes.jsp").forward(req, resp);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        String name = req.getParameter("name");
        int percent = Integer.parseInt(req.getParameter("percent"));
        String desc = req.getParameter("description");

        dao.insert(new DiscountType(name, percent, desc));

        resp.sendRedirect("discounttype");
    }
}