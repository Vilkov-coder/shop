package controller;

import dao.DiscountStatusDAO;
import domain.DiscountStatus;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.ServletException;

import java.io.IOException;

@WebServlet("/editdiscountstatus")
public class EditDiscountStatusServlet extends HttpServlet {

    private final DiscountStatusDAO dao = new DiscountStatusDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(req.getParameter("id"));

            DiscountStatus item = dao.findById(id);

            req.setAttribute("discountStatus", item);

            req.getRequestDispatcher("/views/editdiscountstatus.jsp")
               .forward(req, resp);

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect("discountstatus");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        try {
            int id = Integer.parseInt(req.getParameter("id"));
            String name = req.getParameter("name");

            DiscountStatus item = new DiscountStatus(name);
            item.setDiscountStatusId(id);

            dao.update(item);

            resp.sendRedirect("discountstatus");

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect("discountstatus");
        }
    }
}