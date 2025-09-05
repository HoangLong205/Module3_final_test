package org.example.module3_final_test.dao;

import org.example.module3_final_test.utils.DBConnection;
import org.example.module3_final_test.model.MatBang;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import static org.example.module3_final_test.utils.DBConnection.getConnection;

public class MatBangDAOImpl implements MatBangDAO {

    @Override
    public boolean insert(MatBang mb) throws Exception {
        String sql = "INSERT INTO matbang (ma_mb, dien_tich, trang_thai, tang, loai_mb, mo_ta, gia, ngay_bat_dau, ngay_ket_thuc) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, mb.getMaMb());
            ps.setDouble(2, mb.getDienTich());
            ps.setString(3, mb.getTrangThai());
            ps.setInt(4, mb.getTang());
            ps.setString(5, mb.getLoaiMb());
            ps.setString(6, mb.getMoTa());
            ps.setLong(7, mb.getGia());
            ps.setDate(8, mb.getNgayBatDau());
            ps.setDate(9, mb.getNgayKetThuc());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean existsById(String maMb) throws Exception {
        String sql = "SELECT ma_mb FROM matbang WHERE ma_mb = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maMb);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    @Override
    public List<MatBang> findAllSortedByDienTichAsc(String loai, Integer tang, Long maxGia) throws Exception {
        List<MatBang> list = new ArrayList<>();
        StringBuilder sb = new StringBuilder("SELECT * FROM matbang WHERE 1=1 ");
        if (loai != null && !loai.isEmpty()) sb.append(" AND loai_mb = ? ");
        if (tang != null) sb.append(" AND tang = ? ");
        if (maxGia != null) sb.append(" AND gia <= ? ");
        sb.append(" ORDER BY dien_tich ASC ");
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sb.toString())) {
            int idx = 1;
            if (loai != null && !loai.isEmpty()) ps.setString(idx++, loai);
            if (tang != null) ps.setInt(idx++, tang);
            if (maxGia != null) ps.setLong(idx++, maxGia);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    MatBang mb = new MatBang();
                    mb.setMaMb(rs.getString("ma_mb"));
                    mb.setDienTich(rs.getDouble("dien_tich"));
                    mb.setTrangThai(rs.getString("trang_thai"));
                    mb.setTang(rs.getInt("tang"));
                    mb.setLoaiMb(rs.getString("loai_mb"));
                    mb.setMoTa(rs.getString("mo_ta"));
                    mb.setGia(rs.getLong("gia"));
                    mb.setNgayBatDau(rs.getDate("ngay_bat_dau"));
                    mb.setNgayKetThuc(rs.getDate("ngay_ket_thuc"));
                    list.add(mb);
                }
            }
        }
        return list;
    }

    @Override
//    public boolean deleteById(String maMb) throws Exception {
//        String sql = "DELETE FROM matbang WHERE ma_mb = ?";
//        try (Connection conn = DBConnection.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql)) {
//            ps.setString(1, maMb);
//            return ps.executeUpdate() > 0;
//        } catch (SQLException e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
    public boolean deleteById(String maMb) {
        String sql = "DELETE FROM matbang WHERE ma_mb = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maMb);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}