package org.example.module3_final_test.servlet;

import org.example.module3_final_test.dao.MatBangDAO;
import org.example.module3_final_test.dao.MatBangDAOImpl;
import org.example.module3_final_test.model.MatBang;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;

@WebServlet("/matbang/create")
public class MatBangCreateServlet extends HttpServlet {
    private MatBangDAO dao = new MatBangDAOImpl();
    private final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/add-matbang.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String ma = req.getParameter("ma_mb");
        String dienTichStr = req.getParameter("dien_tich");
        String trangThai = req.getParameter("trang_thai");
        String tangStr = req.getParameter("tang");
        String loai = req.getParameter("loai_mb");
        String moTa = req.getParameter("mo_ta");
        String giaStr = req.getParameter("gia");
        String ngayBDStr = req.getParameter("ngay_bat_dau");
        String ngayKTStr = req.getParameter("ngay_ket_thuc");

        // server-side validation basic
        String error = null;
        try {
            // mã hợp lệ
            if (ma == null || !ma.matches("^[A-Z0-9]{3}-[A-Z0-9]{2}-[A-Z0-9]{2}$")) {
                error = "Mã mặt bằng không đúng định dạng XXX-XX-XX";
                throw new Exception(error);
            }
            if (dao.existsById(ma)) {
                error = "Mã mặt bằng vừa thêm đã tồn tại";
                throw new Exception(error);
            }

            double dienTich = Double.parseDouble(dienTichStr);
            if (dienTich <= 20) throw new Exception("Diện tích phải > 20 m2");

            int tang = Integer.parseInt(tangStr);
            if (tang < 1 || tang > 15) throw new Exception("Tầng phải trong khoảng 1..15");

            long gia = Long.parseLong(giaStr);
            if (gia <= 1000000L) throw new Exception("Giá phải lớn hơn 1.000.000 VNĐ");

            Date bd = sdf.parse(ngayBDStr);
            Date kt = sdf.parse(ngayKTStr);
            if (!bd.before(kt)) throw new Exception("Ngày bắt đầu phải nhỏ hơn ngày kết thúc");

            // check >= 6 months difference -> dùng 180 ngày làm đơn giản
            long diff = kt.getTime() - bd.getTime();
            long days = TimeUnit.MILLISECONDS.toDays(diff);
            if (days < 180) throw new Exception("Thời gian thuê phải ít nhất 6 tháng");

            // nếu ok thì insert
            MatBang mb = new MatBang();
            mb.setMaMb(ma);
            mb.setDienTich(dienTich);
            mb.setTrangThai(trangThai);
            mb.setTang(tang);
            mb.setLoaiMb(loai);
            mb.setMoTa(moTa);
            mb.setGia(gia);
            mb.setNgayBatDau(new java.sql.Date(bd.getTime()));
            mb.setNgayKetThuc(new java.sql.Date(kt.getTime()));

            boolean ok = dao.insert(mb);
            if (ok) {
                resp.sendRedirect(req.getContextPath() + "/matbang");
                return;
            } else {
                throw new Exception("Không thể thêm mới, thử lại.");
            }
        } catch (Exception e) {
            if (error == null) error = e.getMessage();
            req.setAttribute("error", error);
            req.getRequestDispatcher("/add-matbang.jsp").forward(req, resp);
        }
    }
}