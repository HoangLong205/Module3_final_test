package org.example.module3_final_test.servlet;

import org.example.module3_final_test.dao.MatBangDAO;
import org.example.module3_final_test.dao.MatBangDAOImpl;
import org.example.module3_final_test.model.MatBang;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/matbang")
public class MatBangListServlet extends HttpServlet {
    private final MatBangDAO dao = new MatBangDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        showList(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");
        if ("delete".equals(action)) {
            try {
                deleteMatBang(req, resp);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        } else {
            addMatBang(req, resp);
        }
    }

    private void addMatBang(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String maMb = req.getParameter("maMb");  // đồng bộ tên param
        String dienTichStr = req.getParameter("dienTich");
        String trangThai = req.getParameter("trangThai");
        String tangStr = req.getParameter("tang");
        String loai = req.getParameter("loai");
        String moTa = req.getParameter("moTa");
        String giaStr = req.getParameter("gia");
        String ngayBDStr = req.getParameter("ngayBD");
        String ngayKTStr = req.getParameter("ngayKT");

        try {
            MatBang mb = new MatBang();
            mb.setMaMb(maMb);
            mb.setDienTich(Double.parseDouble(dienTichStr));
            mb.setTrangThai(trangThai);
            mb.setTang(Integer.parseInt(tangStr));
            mb.setLoaiMb(loai);
            mb.setMoTa(moTa);
            mb.setGia(Long.parseLong(giaStr));
            mb.setNgayBatDau(java.sql.Date.valueOf(ngayBDStr));
            mb.setNgayKetThuc(java.sql.Date.valueOf(ngayKTStr));

            if (dao.existsById(maMb)) {
                req.setAttribute("error", "Mã mặt bằng đã tồn tại!");
                req.getRequestDispatcher("/add-matbang.jsp").forward(req, resp);
                return;
            }

            if (dao.insert(mb)) {
                resp.sendRedirect(req.getContextPath() + "/matbang");
            } else {
                req.setAttribute("error", "Thêm mới thất bại!");
                req.getRequestDispatcher("/add-matbang.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Lỗi khi thêm mặt bằng: " + e.getMessage());
            req.getRequestDispatcher("/add-matbang.jsp").forward(req, resp);
        }
    }

    private void showList(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String loai = req.getParameter("loai");
        String tangStr = req.getParameter("tang");
        String giaStr = req.getParameter("gia");

        Integer tang = null;
        Long giaMax = null;
        try {
            if (tangStr != null && !tangStr.isEmpty()) tang = Integer.parseInt(tangStr);
            if (giaStr != null && !giaStr.isEmpty()) giaMax = Long.parseLong(giaStr);
        } catch (NumberFormatException ignored) {}

        try {
            List<MatBang> list = dao.findAllSortedByDienTichAsc(loai, tang, giaMax);
            req.setAttribute("list", list);
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "Lỗi khi lấy danh sách: " + e.getMessage());
        }
        req.getRequestDispatcher("/list-matbang.jsp").forward(req, resp);
    }

    private void deleteMatBang(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String maMb = req.getParameter("maMb"); // sửa lại cho đúng với JSP
        if (maMb != null && !maMb.isEmpty()) {
            boolean ok = dao.deleteById(maMb);
            if (!ok) {
                req.getSession().setAttribute("error", "Xóa thất bại cho mã: " + maMb);
            }
        }
        resp.sendRedirect(req.getContextPath() + "/matbang");
    }
}