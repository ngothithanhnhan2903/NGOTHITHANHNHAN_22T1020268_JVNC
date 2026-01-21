package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;

import modal.KetNoiCSDL;
import modal.ThongBao;

public class ThongBaoDao {

	public ArrayList<ThongBao> getThongBaoCuaToi(int maUser) {
        ArrayList<ThongBao> ds = new ArrayList<>();
        KetNoiCSDL kn = new KetNoiCSDL();
        
        try {
 
            kn.ketnoi();
            
            if (kn.cn == null) {
                System.out.println("DEBUG DAO: Connection failed (kn.cn is null)");
                return ds;
            }
            
            Connection conn = kn.cn;

            String sql = "SELECT * FROM THONGBAO WHERE MaNguoiNhan = ? ORDER BY ThoiGian DESC";
            
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, maUser);
            
            ResultSet rs = ps.executeQuery();


            while (rs.next()) {
                int maThongBao = rs.getInt("MaThongBao");
                String noiDung = rs.getString("NoiDung");
                Timestamp thoiGian = rs.getTimestamp("ThoiGian");
                int maNguoiNhan = rs.getInt("MaNguoiNhan");
                String maLienKet = rs.getString("MaLienKet"); 
                String loaiThongBao = rs.getString("LoaiThongBao");
                boolean daXem = rs.getBoolean("DaXem");

                ds.add(new ThongBao(maThongBao, noiDung, thoiGian, maNguoiNhan, maLienKet, loaiThongBao, daXem));
            }
            
            System.out.println("DEBUG DAO: Found " + ds.size() + " notifications for User ID " + maUser);

            rs.close();
            ps.close();
            conn.close();
            
        } catch (Exception e) {
            System.out.println("DEBUG DAO: Lỗi ở ThongBaoDao!");
            e.printStackTrace();
        } finally {

            try {
                if(kn.cn != null) kn.cn.close();
            } catch (Exception e) { e.printStackTrace(); }
        }
        return ds;
    }
}