package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import modal.BinhLuan;
import modal.KetNoiCSDL;

	public class BinhLuanDao {
	public ArrayList<BinhLuan> getBinhLuan(int maBaiViet) {
        ArrayList<BinhLuan> list = new ArrayList<>();
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            
            // Join với bảng NGUOIDUNG để lấy tên người bình luận
            String sql = "SELECT bl.*, sv.HoTen FROM BINHLUAN bl " +
                         "JOIN NGUOIDUNG sv ON bl.MaNguoiDung = sv.MaNguoiDung " +
                         "WHERE bl.MaBaiViet=? ORDER BY bl.NgayBinhLuan ASC";
            PreparedStatement ps = kn.cn.prepareStatement(sql);
            ps.setInt(1, maBaiViet);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                BinhLuan bl = new BinhLuan();
                bl.setMaBinhLuan(rs.getInt("MaBinhLuan")); 
                bl.setMaNguoiDung(rs.getInt("MaNguoiDung"));
                bl.setNoiDung(rs.getNString("NoiDung"));
                bl.setTenNguoiBinhLuan(rs.getNString("HoTen"));
                bl.setNgayBinhLuan(rs.getTimestamp("NgayBinhLuan"));
                list.add(bl);
            }
            rs.close(); ps.close(); kn.cn.close();
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
	public boolean suaBinhLuan(int maBinhLuan, String noiDungMoi) {
	    try {
	        KetNoiCSDL kn = new KetNoiCSDL();
	        kn.ketnoi();
	        String sql = "UPDATE BINHLUAN SET NoiDung = ? WHERE MaBinhLuan = ?";
	        PreparedStatement cmd = kn.cn.prepareStatement(sql);
	        cmd.setString(1, noiDungMoi);
	        cmd.setInt(2, maBinhLuan);
	        
	        int row = cmd.executeUpdate();
	        kn.cn.close();
	        return row > 0;
	    } catch (Exception e) {
	        e.printStackTrace();
	        return false;
	    }
	}
	public void xoaBinhLuan(int maBinhLuan) {
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            String sql = "DELETE FROM BINHLUAN WHERE MaBinhLuan = ?";
            PreparedStatement ps = kn.cn.prepareStatement(sql);
            ps.setInt(1, maBinhLuan);
            ps.executeUpdate();
            kn.cn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	
    public void themBinhLuan(int maBaiViet, int maNguoiDung, String noiDung) {
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            String sql = "INSERT INTO BINHLUAN (MaBaiViet, MaNguoiDung, NoiDung, NgayBinhLuan) VALUES (?, ?, ?, GETDATE())";
            PreparedStatement ps = kn.cn.prepareStatement(sql);
            ps.setInt(1, maBaiViet);
            ps.setInt(2, maNguoiDung);
            ps.setNString(3, noiDung);
            ps.executeUpdate();
            kn.cn.close();
        } catch (Exception e) { e.printStackTrace(); }
    }
}
