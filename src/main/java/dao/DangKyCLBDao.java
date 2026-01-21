package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import modal.CLBCuaToi;
import modal.DangKyCLB;
import modal.KetNoiCSDL;

public class DangKyCLBDao {
	// 1. Gửi đơn đăng ký (Sinh viên bấm nút đăng ký)
    public boolean guiDonDangKy(int maNguoiDung, int maCLB, String lyDo) {
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            // Kiểm tra xem đã gửi đơn chưa để tránh spam
            String checkSql = "SELECT * FROM DANGKYCLB WHERE MaNguoiDung=? AND MaCLB=? AND TrangThaiDuyet=N'ChoDuyet'";
            PreparedStatement psCheck = kn.cn.prepareStatement(checkSql);
            psCheck.setInt(1, maNguoiDung);
            psCheck.setInt(2, maCLB);
            if(psCheck.executeQuery().next()) {
                return false; // Đã có đơn đang chờ, không cho gửi nữa
            }

            // Insert đơn mới
            String sql = "INSERT INTO DANGKYCLB (MaNguoiDung, MaCLB, LyDoDangKy, ThoiGianDangKy, TrangThaiDuyet) VALUES (?, ?, ?, GETDATE(), N'ChoDuyet')";
            PreparedStatement ps = kn.cn.prepareStatement(sql);
            ps.setInt(1, maNguoiDung);
            ps.setInt(2, maCLB);
            ps.setNString(3, lyDo);
            
            int kq = ps.executeUpdate();
            kn.cn.close();
            return kq > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean taoDonDangKy(int maUser, int maCLB, String loiNhan) {
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            

            String sql = "INSERT INTO DANGKYCLB (MaNguoiDung, MaCLB, LyDoDangKy, ThoiGianDangKy, TrangThaiDuyet) "
                       + "VALUES (?, ?, ?, GETDATE(), N'ChoDuyet')";
            
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            cmd.setInt(1, maUser);
            cmd.setInt(2, maCLB);
            cmd.setNString(3, loiNhan); 
            
            int row = cmd.executeUpdate();
            kn.cn.close();
            
            return row > 0; // Trả về true nếu chèn dữ liệu thành công
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public boolean kiemTraDaGuiDon(int maUser, int maCLB) {
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            
            // Truy vấn đếm số đơn đang ở trạng thái Chờ duyệt của User tại CLB này
            String sql = "SELECT COUNT(*) FROM DANGKYCLB WHERE MaNguoiDung = ? AND MaCLB = ? AND TrangThaiDuyet = N'ChoDuyet'";
            
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            cmd.setInt(1, maUser);
            cmd.setInt(2, maCLB);
            
            ResultSet rs = cmd.executeQuery();
            if (rs.next()) {
                int count = rs.getInt(1);
                kn.cn.close();
                return count > 0; // Trả về true nếu đã có ít nhất 1 đơn đang chờ
            }
            kn.cn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public ArrayList<DangKyCLB> getDanhSachChoDuyet(int maCLB) {
        ArrayList<DangKyCLB> list = new ArrayList<>();
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            
            // Truy vấn lấy dữ liệu đăng ký kèm tên người dùng
            String sql = "SELECT d.*, n.HoTen FROM DANGKYCLB d " + 
                         "JOIN NGUOIDUNG n ON d.MaNguoiDung = n.MaNguoiDung " +
                         "WHERE d.MaCLB = ? AND d.TrangThaiDuyet = N'ChoDuyet'";
            
            PreparedStatement ps = kn.cn.prepareStatement(sql);
            ps.setInt(1, maCLB);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                DangKyCLB dk = new DangKyCLB();
                dk.setMaDangKy(rs.getInt("MaDangKy"));
                
                // Đảm bảo gán cho cả 2 biến để JSP gọi cái nào cũng được
                dk.setMaDon(rs.getInt("MaDangKy")); 
                dk.setTenThanhVien(rs.getNString("HoTen")); 
                
                dk.setMaNguoiDung(rs.getInt("MaNguoiDung"));
                dk.setLyDoDangKy(rs.getNString("LyDoDangKy"));
                dk.setThoiGianDangKy(rs.getDate("ThoiGianDangKy"));
                
                list.add(dk);
            }
            kn.cn.close();
        } catch (Exception e) { 
            e.printStackTrace(); 
        }
        return list;
    }

    // 3. Duyệt hoặc Từ chối đơn (Chủ nhiệm CLB thao tác)
    public void xuLyDonDangKy(int maDangKy, String trangThaiMoi, int maNguoiDuyet) {
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            String sql = "UPDATE DANGKY_CLB SET TrangThaiDuyet = ?, MaNguoiDuyet = ? WHERE MaDangKy = ?";
            PreparedStatement ps = kn.cn.prepareStatement(sql);
            ps.setString(1, trangThaiMoi); // 'DaDuyet' hoặc 'TuChoi'
            ps.setInt(2, maNguoiDuyet);
            ps.setInt(3, maDangKy);
            ps.executeUpdate();
            
            // LƯU Ý: Nếu duyệt thành công ('DaDuyet'), bạn nên có thêm code để INSERT người này vào bảng THANHVIEN_CLB chính thức luôn.
            
            kn.cn.close();
        } catch (Exception e) { e.printStackTrace(); }
    }
    
 // Trong file dao/DangKyCLBDao.java

 // Hàm 1: Duyệt đơn (Update trạng thái đơn + Insert vào bảng ThanhVien)
 public void duyetDonThamGia(int maDangKy) {
     try {
    	 KetNoiCSDL kn = new KetNoiCSDL();
         kn.ketnoi();
         
         // BƯỚC 1: Lấy thông tin người dùng và CLB từ đơn đăng ký
         String sqlGet = "SELECT MaNguoiDung, MaCLB FROM DANGKYCLB WHERE MaDangKy = ?";
         PreparedStatement cmdGet = kn.cn.prepareStatement(sqlGet);
         cmdGet.setInt(1, maDangKy);
         ResultSet rs = cmdGet.executeQuery();
         
         int maNguoiDung = 0;
         int maCLB = 0;
         if (rs.next()) {
             maNguoiDung = rs.getInt("MaNguoiDung");
             maCLB = rs.getInt("MaCLB");
         }
         rs.close();
         cmdGet.close();
         
         // Nếu tìm thấy đơn, thực hiện duyệt
         if (maNguoiDung != 0 && maCLB != 0) {
             
             // BƯỚC 2: Cập nhật trạng thái đơn thành 'Đã duyệt'
             String sqlUpdate = "UPDATE DANGKYCLB SET TrangThaiDuyet = N'Đã duyệt', MaNguoiDuyet = 1 WHERE MaDangKy = ?"; 
             // Lưu ý: MaNguoiDuyet nên lấy từ session người đang login, ở đây tạm để 1 hoặc NULL
             PreparedStatement cmdUpdate = kn.cn.prepareStatement(sqlUpdate);
             cmdUpdate.setInt(1, maDangKy);
             cmdUpdate.executeUpdate();
             cmdUpdate.close();
             
             // BƯỚC 3: Thêm vào bảng THANHVIEN (Quan trọng)
             // Kiểm tra xem đã tồn tại trong bảng THANHVIEN chưa để tránh lỗi trùng khóa chính
             String sqlCheckExist = "SELECT COUNT(*) FROM THANHVIEN WHERE MaNguoiDung = ? AND MaCLB = ?";
             PreparedStatement cmdCheck = kn.cn.prepareStatement(sqlCheckExist);
             cmdCheck.setInt(1, maNguoiDung);
             cmdCheck.setInt(2, maCLB);
             ResultSet rsCheck = cmdCheck.executeQuery();
             rsCheck.next();
             int count = rsCheck.getInt(1);
             rsCheck.close();
             cmdCheck.close();

             if (count == 0) {
                 String sqlInsert = "INSERT INTO THANHVIEN (MaNguoiDung, MaCLB, NgayThamGia, VaiTro, TrangThai, LoiNhan) VALUES (?, ?, GETDATE(), N'Thành viên', N'Đã duyệt', N'Chào mừng bạn gia nhập!')";
                 PreparedStatement cmdInsert = kn.cn.prepareStatement(sqlInsert);
                 cmdInsert.setInt(1, maNguoiDung);
                 cmdInsert.setInt(2, maCLB);
                 cmdInsert.executeUpdate();
                 cmdInsert.close();
             }
         }
         
         kn.cn.close();
     } catch (Exception e) {
         e.printStackTrace();
     }
 }

 // Hàm 2: Từ chối đơn (Chỉ update trạng thái)
 public void tuChoiDon(int maDangKy) {
     try {
         KetNoiCSDL kn = new KetNoiCSDL();
         kn.ketnoi();
         
         String sql = "UPDATE DANGKYCLB SET TrangThaiDuyet = N'Từ chối' WHERE MaDangKy = ?";
         PreparedStatement cmd = kn.cn.prepareStatement(sql);
         cmd.setInt(1, maDangKy);
         
         cmd.executeUpdate();
         
         cmd.close();
         kn.cn.close();
     } catch (Exception e) {
         e.printStackTrace();
     }
 }
 public ArrayList<CLBCuaToi> getDanhSachChoDuyetCuaUser(int maUser) {
	    ArrayList<CLBCuaToi> list = new ArrayList<>();
	    try {
	        KetNoiCSDL kn = new KetNoiCSDL();
	        kn.ketnoi();
	        // Lấy từ bảng DANGKYCLB nối với CAULACBO
	        String sql = "SELECT c.MaCLB, c.TenCLB, c.Logo, c.AnhBia, d.ThoiGianDangKy " +
	                     "FROM DANGKYCLB d JOIN CAULACBO c ON d.MaCLB = c.MaCLB " +
	                     "WHERE d.MaNguoiDung = ? AND d.TrangThaiDuyet = N'ChoDuyet'";
	        
	        PreparedStatement ps = kn.cn.prepareStatement(sql);
	        ps.setInt(1, maUser);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            CLBCuaToi clb = new CLBCuaToi();
	            clb.setMaCLB(rs.getInt("MaCLB"));
	            clb.setTenCLB(rs.getNString("TenCLB"));
	            clb.setLogo(rs.getString("Logo"));
	            clb.setAnhBia(rs.getString("AnhBia"));
	            clb.setNgayThamGia(rs.getDate("ThoiGianDangKy"));
	            clb.setTrangThai("ChoDuyet");
	            list.add(clb);
	        }
	        kn.cn.close();
	    } catch (Exception e) { e.printStackTrace(); }
	    return list;
	}
}
