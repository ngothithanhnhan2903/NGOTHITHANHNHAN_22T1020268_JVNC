package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import modal.KetNoiCSDL;

public class LuotThichDao {

    // 1. Đếm số lượt like của 1 bài viết
    public int demSoLuotLike(int maBaiViet) {
        int count = 0;
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            String sql = "SELECT COUNT(*) FROM LUOTTHICH WHERE MaBaiViet=?";
            PreparedStatement ps = kn.cn.prepareStatement(sql);
            ps.setInt(1, maBaiViet);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) count = rs.getInt(1);
            rs.close(); ps.close(); kn.cn.close();
        } catch (Exception e) { e.printStackTrace(); }
        return count;
    }

    // 2. Kiểm tra user đã like chưa
    public boolean checkDaLike(int maBaiViet, int maNguoiDung) {
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            String sql = "SELECT * FROM LUOTTHICH WHERE MaBaiViet=? AND MaNguoiDung=?";
            PreparedStatement ps = kn.cn.prepareStatement(sql);
            ps.setInt(1, maBaiViet);
            ps.setInt(2, maNguoiDung);
            ResultSet rs = ps.executeQuery();
            boolean kq = rs.next();
            rs.close(); ps.close(); kn.cn.close();
            return kq;
        } catch (Exception e) { return false; }
    }

    // 3. Thêm Like
    public void themLike(int maBaiViet, int maNguoiDung) {
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            String sql = "INSERT INTO LUOTTHICH (MaBaiViet, MaNguoiDung, ThoiGianThich) VALUES (?, ?, GETDATE())";
            PreparedStatement ps = kn.cn.prepareStatement(sql);
            ps.setInt(1, maBaiViet);
            ps.setInt(2, maNguoiDung);
            ps.executeUpdate();
            kn.cn.close();
        } catch (Exception e) { e.printStackTrace(); }
    }

    // 4. Xóa Like (Unlike)
    public void xoaLike(int maBaiViet, int maNguoiDung) {
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            String sql = "DELETE FROM LUOTTHICH WHERE MaBaiViet=? AND MaNguoiDung=?";
            PreparedStatement ps = kn.cn.prepareStatement(sql);
            ps.setInt(1, maBaiViet);
            ps.setInt(2, maNguoiDung);
            ps.executeUpdate();
            kn.cn.close();
        } catch (Exception e) { e.printStackTrace(); }
    }
}