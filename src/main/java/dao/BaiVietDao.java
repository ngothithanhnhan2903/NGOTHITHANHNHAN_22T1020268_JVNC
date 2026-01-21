package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import modal.BaiViet;
import modal.BinhLuan;
import modal.KetNoiCSDL;

public class BaiVietDao {
	LuotThichDao likeDao = new LuotThichDao();
    BinhLuanDao cmtDao = new BinhLuanDao();

    // Lấy danh sách ảnh của bài viết
    public ArrayList<String> getAnhCuaBaiViet(int maBaiViet) {
        ArrayList<String> listAnh = new ArrayList<>();
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            String sql = "SELECT DuongDan FROM HINHANH_BAIVIET WHERE MaBaiViet = ?";
            PreparedStatement ps = kn.cn.prepareStatement(sql);
            ps.setInt(1, maBaiViet);
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                listAnh.add(rs.getString("DuongDan"));
            }
            rs.close(); ps.close(); kn.cn.close();
        } catch (Exception e) { e.printStackTrace(); }
        return listAnh;
    }


    // Lấy tất cả bài viết (Đã Duyệt) để hiển thị lên Trang Chủ
    public ArrayList<BaiViet> getAllBaiViet(int maNguoiDungHienTai) {
        ArrayList<BaiViet> list = new ArrayList<>();
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi(); 
            String query = "SELECT bv.MaBaiViet, c.TenCLB, bv.TieuDe, bv.NoiDung, bv.NgayDang, bv.TrangThai, bv.MaCLB " +
                           "FROM BAIVIET bv " +
                           "JOIN CAULACBO c ON bv.MaCLB = c.MaCLB " +
                           "WHERE bv.TrangThai = N'Đã duyệt' " +
                           "ORDER BY bv.NgayDang DESC";

            PreparedStatement ps = kn.cn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                BaiViet p = new BaiViet();
                int idBaiViet = rs.getInt("MaBaiViet");

                // Map dữ liệu cơ bản
                p.setMaBaiViet(idBaiViet);
                p.setTenCLB(rs.getNString("TenCLB"));
                p.setTieuDe(rs.getNString("TieuDe")); 
                p.setNoiDung(rs.getNString("NoiDung"));
                p.setMaCLB(rs.getInt("MaCLB"));
                if (rs.getTimestamp("NgayDang") != null) {
                    p.setNgayDang(rs.getTimestamp("NgayDang").toLocalDateTime());
                }
                
                // --- GỌI CÁC DAO KHÁC ĐỂ LẤY DỮ LIỆU PHỤ ---
                p.setDanhSachAnh(getAnhCuaBaiViet(idBaiViet)); 
                p.setSoLuongLike(likeDao.demSoLuotLike(idBaiViet)); // Gọi LuotThichDao
                p.setDaLike(likeDao.checkDaLike(idBaiViet, maNguoiDungHienTai)); // Gọi LuotThichDao
                p.setDanhSachBinhLuan(cmtDao.getBinhLuan(idBaiViet)); // Gọi BinhLuanDao
                
                list.add(p);
            }
            rs.close(); ps.close(); kn.cn.close();
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    // Thêm bài viết mới (Transaction)
    public boolean themBaiViet(int maCLB, String tieuDe, String noiDung, ArrayList<String> dsAnh) {
        KetNoiCSDL kn = new KetNoiCSDL();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        boolean isSuccess = false;

        try {
            kn.ketnoi();
            conn = kn.cn;
            conn.setAutoCommit(false); // Bắt đầu Transaction

            // B1: Insert Bài Viết - SỬA 'ChoDuyet' THÀNH 'Đã duyệt'
            String sqlBaiViet = "INSERT INTO BAIVIET (MaCLB, TieuDe, NoiDung, NgayDang, TrangThai) VALUES (?, ?, ?, GETDATE(), N'Đã duyệt')";
            ps = conn.prepareStatement(sqlBaiViet, java.sql.Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, maCLB);
            ps.setNString(2, tieuDe);
            ps.setNString(3, noiDung);

            int rowAffected = ps.executeUpdate();
            int maBaiVietMoi = 0;

            // B2: Lấy ID vừa tạo (không thay đổi)
            if (rowAffected > 0) {
                rs = ps.getGeneratedKeys();
                if (rs.next()) maBaiVietMoi = rs.getInt(1);
            }

            // B3: Insert Ảnh (không thay đổi)
            if (maBaiVietMoi > 0 && dsAnh != null && !dsAnh.isEmpty()) {
                ps.close(); 
                String sqlAnh = "INSERT INTO HINHANH_BAIVIET (MaBaiViet, DuongDan) VALUES (?, ?)";
                ps = conn.prepareStatement(sqlAnh);
                for (String tenAnh : dsAnh) {
                    ps.setInt(1, maBaiVietMoi);
                    ps.setString(2, tenAnh);
                    ps.executeUpdate();
                }
            }

            conn.commit(); // Xác nhận lưu vào Database
            isSuccess = true;

        } catch (Exception e) {
            e.printStackTrace();
            try { if (conn != null) conn.rollback(); } catch (Exception ex) {}
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (Exception e) {}
        }
        return isSuccess;
    }


 // --- HÀM MỚI: Lấy danh sách bài viết của 1 CLB cụ thể ---
    // (Dùng cho trang Chi Tiết CLB)
    public ArrayList<BaiViet> getDSBaiVietCuaCLB(int maCLB) {
        ArrayList<BaiViet> list = new ArrayList<>();
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            String sql = "SELECT * FROM BAIVIET WHERE MaCLB = ? AND TrangThai = N'DaDuyet' ORDER BY NgayDang DESC";
            PreparedStatement ps = kn.cn.prepareStatement(sql);
            ps.setInt(1, maCLB);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                BaiViet p = new BaiViet();
                int idBaiViet = rs.getInt("MaBaiViet");
                
                p.setMaBaiViet(idBaiViet);
                p.setTieuDe(rs.getNString("TieuDe"));
                p.setNoiDung(rs.getNString("NoiDung"));
                p.setMaCLB(rs.getInt("MaCLB"));
                if (rs.getTimestamp("NgayDang") != null) {
                    p.setNgayDang(rs.getTimestamp("NgayDang").toLocalDateTime());
                }

                // Gọi DAO phụ
                p.setDanhSachAnh(getAnhCuaBaiViet(idBaiViet));
                p.setSoLuongLike(likeDao.demSoLuotLike(idBaiViet));
                p.setDanhSachBinhLuan(cmtDao.getBinhLuan(idBaiViet));
                p.setDaLike(false); // Mặc định false

                list.add(p);
            }
            rs.close(); ps.close(); kn.cn.close();
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
 // Thêm bài viết mới (Có Transaction)
    public boolean themBaiViet(int maCLB, int maNguoiDang, String tieuDe, String noiDung, ArrayList<String> dsAnh) {
        KetNoiCSDL kn = new KetNoiCSDL();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        boolean isSuccess = false;

        try {
            kn.ketnoi();
            conn = kn.cn;
            
            // 1. BẮT ĐẦU TRANSACTION (Tắt chế độ tự động lưu)
            conn.setAutoCommit(false); 

            // ---------------------------------------------------------
            // BƯỚC 1: INSERT BÀI VIẾT VÀO BẢNG 'BAIVIET'
            // ---------------------------------------------------------
            String sqlBaiViet = "INSERT INTO BAIVIET (MaCLB, MaNguoiDang, TieuDe, NoiDung, NgayDang, TrangThai) VALUES (?, ?, ?, ?, GETDATE(), N'ChoDuyet')";
            
            // Tham số RETURN_GENERATED_KEYS rất quan trọng để lấy được ID bài vừa tạo
            ps = conn.prepareStatement(sqlBaiViet, java.sql.Statement.RETURN_GENERATED_KEYS);
            
            ps.setInt(1, maCLB);
            ps.setInt(2, maNguoiDang);
            ps.setNString(3, tieuDe);
            ps.setNString(4, noiDung);

            int rowAffected = ps.executeUpdate();
            int maBaiVietMoi = 0;

            // ---------------------------------------------------------
            // BƯỚC 2: LẤY ID BÀI VIẾT VỪA TẠO (MaBaiViet)
            // ---------------------------------------------------------
            if (rowAffected > 0) {
                rs = ps.getGeneratedKeys(); // Lấy khóa chính tự tăng
                if (rs.next()) {
                    maBaiVietMoi = rs.getInt(1); // Cột đầu tiên trả về chính là ID
                }
            }

            // ---------------------------------------------------------
            // BƯỚC 3: INSERT ẢNH VÀO BẢNG 'HINHANH_BAIVIET'
            // ---------------------------------------------------------
            if (maBaiVietMoi > 0 && dsAnh != null && !dsAnh.isEmpty()) {
                // Đóng PreparedStatement cũ để dùng cái mới
                ps.close(); 
                
                String sqlAnh = "INSERT INTO HINHANH_BAIVIET (MaBaiViet, DuongDan) VALUES (?, ?)";
                ps = conn.prepareStatement(sqlAnh);
                
                for (String tenAnh : dsAnh) {
                    ps.setInt(1, maBaiVietMoi); // ID bài viết vừa lấy được
                    ps.setString(2, tenAnh);    // Tên file ảnh
                    ps.executeUpdate();         // Thực thi lệnh insert ảnh
                }
            }

            // 2. CAM KẾT GIAO DỊCH (Lưu tất cả thay đổi vào Database)
            conn.commit(); 
            isSuccess = true;

        } catch (Exception e) {
            e.printStackTrace();
            // Nếu có lỗi, quay ngược lại trạng thái ban đầu (Không lưu gì cả)
            try { 
                if (conn != null) conn.rollback(); 
            } catch (Exception ex) {}
            
        } finally {
            // 3. ĐÓNG KẾT NỐI
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (Exception e) {}
        }
        
        return isSuccess;
    }
 // Thêm vào trong class BaiVietDao

    public ArrayList<BaiViet> getBaiVietChoDuyet(int maCLB) {
        ArrayList<BaiViet> list = new ArrayList<>();
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            
            // Lấy các bài viết của CLB này có trạng thái là 'ChoDuyet'
            String sql = "SELECT * FROM BAIVIET WHERE MaCLB = ? AND TrangThai = N'ChoDuyet' ORDER BY NgayDang DESC";
            
            PreparedStatement ps = kn.cn.prepareStatement(sql);
            ps.setInt(1, maCLB);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                BaiViet b = new BaiViet();
                b.setMaBaiViet(rs.getInt("MaBaiViet"));
                b.setTieuDe(rs.getNString("TieuDe"));
                b.setNoiDung(rs.getNString("NoiDung"));
                b.setMaCLB(rs.getInt("MaCLB"));
                
                if (rs.getTimestamp("NgayDang") != null) {
                    b.setNgayDang(rs.getTimestamp("NgayDang").toLocalDateTime());
                }
                // (Nếu cần lấy thêm ảnh thì gọi hàm getAnhCuaBaiViet ở đây)
                
                list.add(b);
            }
            rs.close();
            kn.cn.close();
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
	 // Lấy danh sách bài viết ĐÃ DUYỆT của 1 CLB cụ thể
	 // Tham số: maCLB (để lọc bài), maNguoiDungHienTai (để check xem user đã like chưa)
	 public ArrayList<BaiViet> getDSBaiVietDaDuyetCuaCLB(int maCLB, int maNguoiDungHienTai) {
	     ArrayList<BaiViet> list = new ArrayList<>();
	     try {
	         KetNoiCSDL kn = new KetNoiCSDL();
	         kn.ketnoi();
	         
	         // 1. Câu lệnh SQL: Chỉ lấy bài của CLB này (MaCLB = ?) và Đã Duyệt
	         String sql = "SELECT bv.MaBaiViet, c.TenCLB, bv.TieuDe, bv.NoiDung, bv.NgayDang, bv.TrangThai, bv.MaCLB, bv.MaNguoiDang " +
	                      "FROM BAIVIET bv " +
	                      "JOIN CAULACBO c ON bv.MaCLB = c.MaCLB " +
	                      "WHERE bv.MaCLB = ? AND bv.TrangThai = N'DaDuyet' " +
	                      "ORDER BY bv.NgayDang DESC";
	
	         PreparedStatement ps = kn.cn.prepareStatement(sql);
	         ps.setInt(1, maCLB);
	         ResultSet rs = ps.executeQuery();
	         
	         while (rs.next()) {
	             BaiViet p = new BaiViet();
	             int idBaiViet = rs.getInt("MaBaiViet");
	
	             // 2. Map dữ liệu cơ bản
	             p.setMaBaiViet(idBaiViet);
	             p.setTenCLB(rs.getNString("TenCLB"));
	             p.setTieuDe(rs.getNString("TieuDe"));
	             p.setNoiDung(rs.getNString("NoiDung"));
	             p.setMaCLB(rs.getInt("MaCLB"));
	             p.setMaNguoiDang(rs.getInt("MaNguoiDang"));
	             
	             if (rs.getTimestamp("NgayDang") != null) {
	                 p.setNgayDang(rs.getTimestamp("NgayDang").toLocalDateTime());
	             }
	
	             // 3. Lấy dữ liệu phụ (Ảnh, Like, Comment)
	             // Gọi lại các hàm phụ trợ bạn đã có
	             p.setDanhSachAnh(getAnhCuaBaiViet(idBaiViet)); 
	             p.setSoLuongLike(likeDao.demSoLuotLike(idBaiViet));
	             
	             // QUAN TRỌNG: Check xem user hiện tại đã like bài này chưa
	             p.setDaLike(likeDao.checkDaLike(idBaiViet, maNguoiDungHienTai)); 
	             
	             p.setDanhSachBinhLuan(cmtDao.getBinhLuan(idBaiViet));
	
	             list.add(p);
	         }
	         rs.close(); ps.close(); kn.cn.close();
	     } catch (Exception e) { e.printStackTrace(); }
	     return list;
	 }
    

}