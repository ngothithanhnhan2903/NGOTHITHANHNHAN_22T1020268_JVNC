package modal;

import java.sql.Date;

public class DangKyCLB {
    private int maDangKy;
    private int maDon; // Thêm để khớp với ${dk.maDon} trên JSP
    private int maNguoiDung; 
    private String tenThanhVien; // Thêm để hiển thị tên người đăng ký trên trang quản lý
    private int maCLB; 
    private String lyDoDangKy;
    private Date thoiGianDangKy;
    private String trangThaiDuyet; 
    private Integer maNguoiDuyet;

    public DangKyCLB() {
        super();
    }

    // Getter và Setter cho các thuộc tính mới
    public int getMaDon() {
        return maDangKy; // Trả về maDangKy để dùng làm ID xử lý
    }
    public void setMaDon(int maDon) {
        this.maDon = maDon;
        this.maDangKy = maDon;
    }

    public String getTenThanhVien() {
        return tenThanhVien;
    }
    public void setTenThanhVien(String tenThanhVien) {
        this.tenThanhVien = tenThanhVien;
    }

    // --- Các Getter/Setter cũ của bạn giữ nguyên ---
    public int getMaDangKy() { return maDangKy; }
    public void setMaDangKy(int maDangKy) { this.maDangKy = maDangKy; this.maDon = maDangKy; }
    public int getMaNguoiDung() { return maNguoiDung; }
    public void setMaNguoiDung(int maNguoiDung) { this.maNguoiDung = maNguoiDung; }
    public int getMaCLB() { return maCLB; }
    public void setMaCLB(int maCLB) { this.maCLB = maCLB; }
    public String getLyDoDangKy() { return lyDoDangKy; }
    public void setLyDoDangKy(String lyDoDangKy) { this.lyDoDangKy = lyDoDangKy; }
    public Date getThoiGianDangKy() { return thoiGianDangKy; }
    public void setThoiGianDangKy(Date thoiGianDangKy) { this.thoiGianDangKy = thoiGianDangKy; }
    public String getTrangThaiDuyet() { return trangThaiDuyet; }
    public void setTrangThaiDuyet(String trangThaiDuyet) { this.trangThaiDuyet = trangThaiDuyet; }
    public Integer getMaNguoiDuyet() { return maNguoiDuyet; }
    public void setMaNguoiDuyet(Integer maNguoiDuyet) { this.maNguoiDuyet = maNguoiDuyet; }
}