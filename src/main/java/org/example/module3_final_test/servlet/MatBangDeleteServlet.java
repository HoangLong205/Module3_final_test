package org.example.module3_final_test.servlet;

import org.example.module3_final_test.dao.MatBangDAO;
import org.example.module3_final_test.dao.MatBangDAOImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/matbang/delete")
public class MatBangDeleteServlet extends HttpServlet {
    private MatBangDAO dao = new MatBangDAOImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String ma = req.getParameter("ma_mb");
        if (ma != null && !ma.isEmpty()) {
            try {
                dao.deleteById(ma);
            } catch (Exception e) {
                e.printStackTrace();
                req.setAttribute("error", "Lỗi khi xóa: " + e.getMessage());
            }
        }
        resp.sendRedirect(req.getContextPath() + "/matbang");
    }
}