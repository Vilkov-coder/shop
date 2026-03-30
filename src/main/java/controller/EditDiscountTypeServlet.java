package controller;

import dao.DiscountTypeDAO;
import domain.DiscountType;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/editdiscounttype")
public class EditDiscountTypeServlet extends HttpServlet {

    private final DiscountTypeDAO dao = new DiscountTypeDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            DiscountType item = dao.findById(id);
            req.setAttribute("discountType", item);
            req.getRequestDispatcher("/views/editdiscounttype.jsp").forward(req, resp);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");
        int percent = Integer.parseInt(req.getParameter("percent"));
        String description = req.getParameter("description");

        DiscountType item = new DiscountType(name, percent, description);
        item.setDiscountTypeId(id);

        dao.update(item);
        resp.sendRedirect("discounttype");
    }
}