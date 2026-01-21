package dao; // Hoặc package Dao (tùy tên bạn đặt)

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import modal.NguoiDung; // Import Model NguoiDung
import modal.KetNoiCSDL;    // Import class KetNoi của bạn

public class NguoiDungDao {
    
    // Hàm kiểm tra đăng nhập
	public NguoiDung kiemtradangnhap(String user, String pass) {
	    NguoiDung nd = null;
	    try {
	        // 1. Kết nối
	        KetNoiCSDL kn = new KetNoiCSDL();
	        kn.ketnoi();
	        Connection conn = kn.cn;
	        
	        // 2. Câu lệnh SQL
	        String query = "SELECT * FROM NGUOIDUNG WHERE TenDangNhap = ? AND MatKhau = ?";
	        
	        PreparedStatement ps = conn.prepareStatement(query);
	        ps.setString(1, user);
	        ps.setString(2, pass); // Lưu ý: Nếu mật khẩu trong DB đã mã hóa thì 'pass' truyền vào cũng phải mã hóa tương tự
	        
	        ResultSet rs = ps.executeQuery();
	        
	        // 3. Xử lý kết quả
	        if (rs.next()) {
	            nd = new NguoiDung();
	            
	            // --- QUAN TRỌNG NHẤT: Lấy ID từ SQL gán vào Java ---
	            // Nếu thiếu dòng này, maNguoiDung sẽ luôn bằng 0
	            nd.setMaNguoiDung(rs.getInt("MaNguoiDung")); 
	            
	            // Lấy các thông tin còn lại
	            nd.setTenDangNhap(rs.getString("TenDangNhap"));
	            nd.setHoTen(rs.getString("HoTen"));
	            nd.setEmail(rs.getString("Email"));
	            
	            // Nếu class NguoiDung của bạn có thuộc tính vaiTro (Admin/User), hãy lấy luôn:
	            // nd.setVaiTro(rs.getString("VaiTro")); 
	            try { nd.setVaiTro(rs.getString("VaiTro")); } catch (Exception e) {}

                // --- [MỚI] Lấy các trường thông tin bổ sung ---
                nd.setSoDienThoai(rs.getString("SoDienThoai"));
                nd.setNgaySinh(rs.getDate("NgaySinh")); // Lấy kiểu Date của SQL
                nd.setChuyenNganh(rs.getString("ChuyenNganh"));
                nd.setTruongHoc(rs.getString("TruongHoc"));
	        }
	        
	        // 4. Đóng kết nối
	        rs.close();
	        ps.close();
	        conn.close();
	        
	    } catch (Exception e) {
	        e.printStackTrace();
	    } 
	    return nd; // Trả về đối tượng NguoiDung (hoặc null nếu không tìm thấy)
	}
    
    // Hàm main để test
    public static void main(String[] args) {
        NguoiDungDao dao = new NguoiDungDao();
        // Nhớ insert 1 dòng vào bảng NguoiDung trong SQL Server trước khi chạy cái này nhé
        NguoiDung user = dao.kiemtradangnhap("admin", "123");
        
        if (user != null) {
            System.out.println("Đăng nhập thành công! Xin chào: " + user.getHoTen());
        } else {
            System.out.println("Đăng nhập thất bại!");
        }
    }


    // 1. Hàm kiểm tra tài khoản đã tồn tại chưa
    public boolean kiemtratontaiTK(String user) {
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            Connection conn = kn.cn;
            
            String query = "SELECT * FROM NguoiDung WHERE TenDangNhap = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, user);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                conn.close();
                return true; // Đã tồn tại
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false; // Chưa tồn tại -> Có thể đăng ký
    }

    // 2. Hàm Đăng ký (Thêm người dùng mới)
    public void dangky(String user, String pass, String email, String hoTen) {
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            Connection conn = kn.cn;

            String query = """
                INSERT INTO NguoiDung
                (TenDangNhap, MatKhau, Email, HoTen, VaiTro, NgayTao)
                VALUES (?, ?, ?, ?, ?, GETDATE())
            """;

            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, user);
            ps.setString(2, pass);
            ps.setString(3, email);
            ps.setString(4, hoTen);
            ps.setString(5, "ThanhVien");

            ps.executeUpdate();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

 // Trong file NguoiDungDao.java
    public boolean datontaiTK(String user) {
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            Connection conn = kn.cn;
            
            String query = "SELECT * FROM NguoiDung WHERE TenDangNhap = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, user);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                conn.close();
                return true; // Tìm thấy -> Đã tồn tại
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false; // Không tìm thấy -> Chưa tồn tại
    }
    
    public boolean capNhatThongTin(int maND, String hoTen, String email, String sdt, Date ngaySinh, String chuyenNganh, String truong) {
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            Connection conn = kn.cn;
            
            // Câu lệnh SQL cập nhật 6 cột
            String sql = "UPDATE NGUOIDUNG SET HoTen=?, Email=?, SoDienThoai=?, NgaySinh=?, ChuyenNganh=?, TruongHoc=? WHERE MaNguoiDung=?";
            
            PreparedStatement cmd = conn.prepareStatement(sql);
            cmd.setString(1, hoTen);
            cmd.setString(2, email);
            cmd.setString(3, sdt);
            cmd.setDate(4, ngaySinh);       // Truyền thẳng Date vào (chấp nhận null)
            cmd.setString(5, chuyenNganh);
            cmd.setString(6, truong);
            cmd.setInt(7, maND);            // Điều kiện WHERE
            
            int kq = cmd.executeUpdate();
            kn.cn.close();
            return kq > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
 // --- BỔ SUNG: Hàm lấy danh sách tất cả người dùng cho Admin ---
    // Nhớ import java.util.ArrayList; ở đầu file nhé
    public java.util.ArrayList<NguoiDung> getDanhSachNguoiDung() {
        java.util.ArrayList<NguoiDung> list = new java.util.ArrayList<>();
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            Connection conn = kn.cn;

            String sql = "SELECT * FROM NGUOIDUNG ORDER BY NgayTao DESC"; 
            
            PreparedStatement cmd = conn.prepareStatement(sql);
            ResultSet rs = cmd.executeQuery();
            
            while (rs.next()) {
                NguoiDung nd = new NguoiDung();
                
                // Map các dữ liệu cơ bản
                nd.setMaNguoiDung(rs.getInt("MaNguoiDung"));
                nd.setTenDangNhap(rs.getString("TenDangNhap"));
                nd.setMatKhau(rs.getString("MatKhau"));
                nd.setHoTen(rs.getString("HoTen"));
                nd.setEmail(rs.getString("Email"));
                nd.setVaiTro(rs.getString("VaiTro"));
                
                // Map thông tin phụ
                nd.setSoDienThoai(rs.getString("SoDienThoai"));
                nd.setNgaySinh(rs.getDate("NgaySinh"));
                nd.setChuyenNganh(rs.getString("ChuyenNganh"));
                nd.setTruongHoc(rs.getString("TruongHoc"));
                
                // --- BỔ SUNG: LẤY TRẠNG THÁI ---
                // Dùng try-catch để lỡ Database chưa có cột TrangThai thì web vẫn chạy (mặc định là 1)
                try {
                    // Nếu cột TrangThai trong DB là NULL, getInt sẽ trả về 0. 
                    // Nếu bạn muốn mặc định là 1 (Hoạt động) khi null thì cần check thêm, nhưng tạm thời cứ để vậy.
                    nd.setTrangThai(rs.getInt("TrangThai")); 
                } catch (Exception e) {
                    // Nếu lỗi (ví dụ chưa tạo cột trong SQL), mặc định cho user Hoạt động (1)
                    nd.setTrangThai(1); 
                }
                // ------------------------------

                list.add(nd);
            }
            
            rs.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
 // 1. Hàm Khóa tài khoản (Set TrangThai = 0)
    public boolean khoaTaiKhoan(int maND) {
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            // 0 = Bị khóa
            String sql = "UPDATE NGUOIDUNG SET TrangThai = 0 WHERE MaNguoiDung = ?";
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            cmd.setInt(1, maND);
            int kq = cmd.executeUpdate();
            kn.cn.close();
            return kq > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // 2. Hàm Mở khóa tài khoản (Set TrangThai = 1)
    public boolean moKhoaTaiKhoan(int maND) {
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            // 1 = Hoạt động
            String sql = "UPDATE NGUOIDUNG SET TrangThai = 1 WHERE MaNguoiDung = ?";
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            cmd.setInt(1, maND);
            int kq = cmd.executeUpdate();
            kn.cn.close();
            return kq > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // 3. Hàm Reset mật khẩu về mặc định "123456"
    public boolean resetMatKhau(int maND) {
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            String sql = "UPDATE NGUOIDUNG SET MatKhau = '123456' WHERE MaNguoiDung = ?";
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            cmd.setInt(1, maND);
            int kq = cmd.executeUpdate();
            kn.cn.close();
            return kq > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
 // 1. Lấy thông tin 1 người dùng theo ID (để hiển thị lên form sửa)
    public NguoiDung laythongtinnguoidungtheoID(int maND) {
        NguoiDung nd = null;
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            String sql = "SELECT * FROM NGUOIDUNG WHERE MaNguoiDung=?";
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            cmd.setInt(1, maND);
            ResultSet rs = cmd.executeQuery();
            if (rs.next()) {
                nd = new NguoiDung();
                nd.setMaNguoiDung(rs.getInt("MaNguoiDung"));
                nd.setTenDangNhap(rs.getString("TenDangNhap"));
                nd.setHoTen(rs.getString("HoTen"));
                nd.setEmail(rs.getString("Email"));
                nd.setSoDienThoai(rs.getString("SoDienThoai"));
                nd.setVaiTro(rs.getString("VaiTro"));
                try { nd.setTrangThai(rs.getInt("TrangThai")); } catch(Exception e) { nd.setTrangThai(1); }
            }
            rs.close(); kn.cn.close();
        } catch (Exception e) { e.printStackTrace(); }
        return nd;
    }

    // 2. Cập nhật thông tin người dùng (Admin sửa)
    public boolean suathongtinnguoidung(int maND, String hoTen, String email, String sdt, String vaiTro) {
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            String sql = "UPDATE NGUOIDUNG SET HoTen=?, Email=?, SoDienThoai=?, VaiTro=? WHERE MaNguoiDung=?";
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            cmd.setString(1, hoTen);
            cmd.setString(2, email);
            cmd.setString(3, sdt);
            cmd.setString(4, vaiTro);
            cmd.setInt(5, maND);
            
            int kq = cmd.executeUpdate();
            kn.cn.close();
            return kq > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    
 // --- Thêm vào cuối file NguoiDungDao.java ---

    // Hàm thêm người dùng mới (Dành cho Admin)
    public boolean themNguoiDungByAdmin(String user, String pass, String hoTen, String email, String sdt, String vaiTro) {
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            
            String sql = "INSERT INTO NguoiDung (MaNguoiDung, TenDangNhap, MatKhau, HoTen, Email, SoDienThoai, VaiTro, TrangThai, NgayTao) "
                       + "VALUES (?, ?, ?, ?, ?, ?, ?, 1, GETDATE())";
            
            PreparedStatement ps = kn.cn.prepareStatement(sql);
            
            // 1. Tạo ID ngẫu nhiên (Giống logic đăng ký cũ)
            int randomNum = (int)(Math.random() * 100000);
            String maUser = "U" + randomNum;
            
            ps.setString(1, maUser);
            ps.setString(2, user);
            ps.setString(3, pass);  // Lưu ý: Nên mã hóa MD5/BCrypt nếu dự án yêu cầu
            ps.setString(4, hoTen);
            ps.setString(5, email);
            ps.setString(6, sdt);
            ps.setString(7, vaiTro); // Admin được chọn vai trò
            
            int kq = ps.executeUpdate();
            kn.cn.close();
            return kq > 0;
            
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
 // Trong class NguoiDungDao
    public ArrayList<NguoiDung> timKiemNguoiDung(String key) {
        ArrayList<NguoiDung> list = new ArrayList<>();
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            // Tìm theo Họ tên HOẶC Email
            String sql = "SELECT * FROM NGUOIDUNG WHERE HoTen LIKE ? OR Email LIKE ?";
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            cmd.setString(1, "%" + key + "%");
            cmd.setString(2, "%" + key + "%");
            ResultSet rs = cmd.executeQuery();
            
            while (rs.next()) {
                NguoiDung nd = new NguoiDung();
                nd.setMaNguoiDung(rs.getInt("MaNguoiDung"));
                nd.setHoTen(rs.getString("HoTen"));
                nd.setEmail(rs.getString("Email"));
                nd.setSoDienThoai(rs.getString("SoDienThoai"));
                nd.setVaiTro(rs.getString("VaiTro"));
                try { nd.setTrangThai(1); } catch(Exception e) { nd.setTrangThai(0); }
                list.add(nd);
            }
            rs.close(); kn.cn.close();
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
    public int demTatCaNguoiDung() {
        int total = 0;
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            String sql = "SELECT COUNT(*) FROM NguoiDung";
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            ResultSet rs = cmd.executeQuery();
            
            if (rs.next()) {
                total = rs.getInt(1);
            }
            
           
            rs.close();
            cmd.close();
            kn.cn.close();
        } catch (Exception e) { 
            e.printStackTrace(); 
        }
        return total;
    }
    public int DoiMatKhau(int maNguoiDung, String matKhauMoi) {
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            String sql = "UPDATE NGUOIDUNG SET MatKhau = ? WHERE MaNguoiDung = ?";
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            cmd.setString(1, matKhauMoi);
            cmd.setInt(2, maNguoiDung);
            int kq = cmd.executeUpdate();
            kn.cn.close();
            return kq;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}