package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;

import modal.CLBCuaToi;
import modal.KetNoiCSDL;
import modal.ThanhVien;
import modal.ThanhVienCLB;

public class ThanhVienDao {


    public boolean kienTraDaThamGia(int maUser, int maCLB) {
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            
            String sql = "SELECT * FROM THANHVIEN WHERE MaNguoiDung = ? AND MaCLB = ?";
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            cmd.setInt(1, maUser);
            cmd.setInt(2, maCLB);
            
            ResultSet rs = cmd.executeQuery();
            boolean ketQua = rs.next(); // Nếu có dữ liệu -> Đã tham gia
            
            rs.close();
            kn.cn.close();
            return ketQua;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    public boolean dangKyThamGia(int maUser, int maCLB, String loiNhan) {
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            

            String sql = "INSERT INTO THANHVIEN (MaNguoiDung, MaCLB, NgayThamGia, VaiTro, TrangThai, LoiNhan) " +
                         "VALUES (?, ?, GETDATE(), N'Thành viên', N'ChoDuyet', ?)";
            
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            cmd.setInt(1, maUser);
            cmd.setInt(2, maCLB);
            cmd.setNString(3, loiNhan); // TV có dấu
            
            int row = cmd.executeUpdate();
            kn.cn.close();
            return row > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
//-------------------------------------------------------------QL-------------------------------------------------

    public ArrayList<ThanhVien> getDanhSachThanhVien(int maCLB) {
        ArrayList<ThanhVien> ds = new ArrayList<>();
        
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            
            String sql = "SELECT T.MaNguoiDung, T.MaCLB, T.VaiTro, T.TrangThai, T.NgayThamGia, T.LoiNhan, " +
                         "       N.HoTen, N.Avatar, N.Email " +
                         "FROM THANHVIEN T " +  
                         "JOIN NGUOIDUNG N ON T.MaNguoiDung = N.MaNguoiDung " +
                         "WHERE T.MaCLB = ?"; 

            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            cmd.setInt(1, maCLB);
            
            ResultSet rs = cmd.executeQuery();
            
            while (rs.next()) {
                ThanhVien tv = new ThanhVien(
                    rs.getInt("MaNguoiDung"),
                    rs.getInt("MaCLB"),
                    rs.getString("VaiTro"),
                    rs.getString("TrangThai"),
                    rs.getDate("NgayThamGia"),
                    rs.getString("LoiNhan"),
                    rs.getString("HoTen"),    
                    rs.getString("Avatar"),
                    rs.getString("Email")
                );
                
                ds.add(tv);
            }
            
            rs.close();
            kn.cn.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return ds;
    }
	// --- BỔ SUNG VÀO CUỐI FILE ThanhVienDao.java ---
	// Nhớ import thêm: import java.util.HashMap;

	public HashMap<Integer, String> getTrangThaiThamGiaCuaUser(int maUser) {
	    HashMap<Integer, String> map = new HashMap<>();
	    try {
	        KetNoiCSDL kn = new KetNoiCSDL();
	        kn.ketnoi();
	        
	        // Chỉ lấy những CLB mà user này có dính dáng (đã tham gia hoặc đang chờ)
	        String sql = "SELECT MaCLB, TrangThai FROM THANHVIEN WHERE MaNguoiDung = ?";
	        
	        PreparedStatement cmd = kn.cn.prepareStatement(sql);
	        cmd.setInt(1, maUser);
	        
	        ResultSet rs = cmd.executeQuery();
	        while (rs.next()) {
	            // Lưu vào Map: Key là Mã CLB, Value là Trạng thái (ChoDuyet/DaDuyet)
	            map.put(rs.getInt("MaCLB"), rs.getString("TrangThai"));
	        }
	        
	        rs.close();
	        kn.cn.close();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return map;
	}
	
	// Hàm 3: Xóa thành viên khỏi CLB (Kick)

	// 4. Hàm DUYỆT thành viên (Chuyển trạng thái từ Chờ duyệt -> Đã duyệt)
    public boolean duyetThanhVien(int maUser, int maCLB) {
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            
            // Cập nhật trạng thái thành 'Đã duyệt'
            String sql = "UPDATE THANHVIEN SET TrangThai = N'Đã duyệt' WHERE MaNguoiDung = ? AND MaCLB = ?";
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            cmd.setInt(1, maUser);
            cmd.setInt(2, maCLB);
            
            int row = cmd.executeUpdate();
            kn.cn.close();
            return row > 0; // Trả về true nếu update thành công
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // 5. Hàm XÓA thành viên (Dùng cho chức năng Kick hoặc Từ chối)
    public boolean xoaThanhVien(int maUser, int maCLB) {
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            
            // Xóa dòng dữ liệu dựa trên User ID và Club ID
            String sql = "DELETE FROM THANHVIEN WHERE MaNguoiDung = ? AND MaCLB = ?";
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            cmd.setInt(1, maUser);
            cmd.setInt(2, maCLB);
            
            int row = cmd.executeUpdate();
            kn.cn.close();
            return row > 0; // Trả về true nếu xóa thành công
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }





//Trong file dao/ThanhVienDao.java

public ArrayList<CLBCuaToi> getHoatDongCuaUser(int maND) {
 ArrayList<CLBCuaToi> ds = new ArrayList<>();
 try {
     KetNoiCSDL kn = new KetNoiCSDL();
     kn.ketnoi();
     
     // CÂU LỆNH SQL QUAN TRỌNG:
     // Join bảng THANHVIEN với CAULACBO để lấy tên CLB
     String sql = "SELECT T.MaCLB, C.TenCLB, C.AnhBia, C.Logo, T.VaiTro, T.NgayThamGia, T.TrangThai " +
             "FROM THANHVIEN T " +
             "JOIN CAULACBO C ON T.MaCLB = C.MaCLB " +
             "WHERE T.MaNguoiDung = ?";
     
     PreparedStatement cmd = kn.cn.prepareStatement(sql);
     cmd.setInt(1, maND);
     
     ResultSet rs = cmd.executeQuery();
     while (rs.next()) {
         ds.add(new CLBCuaToi(
             rs.getInt("MaCLB"),
             rs.getString("TenCLB"),
             rs.getString("VaiTro"),      // Đây là nơi lấy "Chủ nhiệm" hoặc "Thành viên"
             rs.getDate("NgayThamGia"),
             rs.getString("TrangThai"),
             rs.getString("AnhBia"), // <-- Thêm cái này
             rs.getString("Logo")
         ));
     }
     
     rs.close();
     kn.cn.close();
 } catch (Exception e) {
     e.printStackTrace();
 }
 return ds;
}

//Trong file dao/ThanhVienDao.java

//Hàm kiểm tra xem User có phải là Ban Quản Lý (Chủ nhiệm/Phó CN) của bất kỳ CLB nào không
public boolean checkLaQuanLy(int maND) {
 try {
     KetNoiCSDL kn = new KetNoiCSDL();
     kn.ketnoi();
     
     // Đếm xem người này có bao nhiêu dòng là Chủ nhiệm hoặc Phó CN
     String sql = "SELECT COUNT(*) FROM THANHVIEN " +
                  "WHERE MaNguoiDung = ? AND (VaiTro = N'Chủ nhiệm' OR VaiTro = N'Phó chủ nhiệm') AND TrangThai = N'Đã duyệt'";
     
     PreparedStatement cmd = kn.cn.prepareStatement(sql);
     cmd.setInt(1, maND);
     
     ResultSet rs = cmd.executeQuery();
     boolean laQuanLy = false;
     if (rs.next()) {
         // Nếu số lượng > 0 thì đích thị là cán bộ quản lý
         laQuanLy = rs.getInt(1) > 0;
     }
     
     rs.close();
     kn.cn.close();
     return laQuanLy;
     
 } catch (Exception e) {
     e.printStackTrace();
     return false;
 }
}

}