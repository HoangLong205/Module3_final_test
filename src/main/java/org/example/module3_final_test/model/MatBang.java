package org.example.module3_final_test.model;

import java.util.Date;

public class MatBang {
    private String maMb;
    private double dienTich;
    private String trangThai;
    private int tang;
    private String loaiMb;
    private String moTa;
    private long gia;
    private java.sql.Date ngayBatDau;
    private java.sql.Date ngayKetThuc;

    public MatBang() {}

    // getters & setters
    public String getMaMb() { return maMb; }
    public void setMaMb(String maMb) { this.maMb = maMb; }
    public double getDienTich() { return dienTich; }
    public void setDienTich(double dienTich) { this.dienTich = dienTich; }
    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }
    public int getTang() { return tang; }
    public void setTang(int tang) { this.tang = tang; }
    public String getLoaiMb() { return loaiMb; }
    public void setLoaiMb(String loaiMb) { this.loaiMb = loaiMb; }
    public String getMoTa() { return moTa; }
    public void setMoTa(String moTa) { this.moTa = moTa; }
    public long getGia() { return gia; }
    public void setGia(long gia) { this.gia = gia; }
    public java.sql.Date getNgayBatDau() { return ngayBatDau; }
    public void setNgayBatDau(java.sql.Date ngayBatDau) { this.ngayBatDau = ngayBatDau; }
    public java.sql.Date getNgayKetThuc() { return ngayKetThuc; }
    public void setNgayKetThuc(java.sql.Date ngayKetThuc) { this.ngayKetThuc = ngayKetThuc; }
}
