package controller;

import dao.DiscountStatusDAO;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/deletediscountstatus")
public class DeleteDiscountStatusServlet extends HttpServlet {

    private final DiscountStatusDAO dao = new DiscountStatusDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        try {
            int id = Integer.parseInt(req.getParameter("id"));

            dao.delete(id);

        } catch (Exception e) {
            e.printStackTrace();
        }

        resp.sendRedirect("discountstatus");
    }
}