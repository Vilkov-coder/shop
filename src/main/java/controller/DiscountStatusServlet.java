package controller;

import dao.DiscountStatusDAO;
import domain.DiscountStatus;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/discountstatus")
public class DiscountStatusServlet extends HttpServlet {

    private DiscountStatusDAO dao = new DiscountStatusDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            List<DiscountStatus> list = dao.findAll();
            req.setAttribute("statuses", list);
            req.getRequestDispatcher("/views/discountstatuses.jsp").forward(req, resp);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        String name = req.getParameter("name");
        dao.insert(new DiscountStatus(name));

        resp.sendRedirect("discountstatus");
    }
}