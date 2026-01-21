package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import modal.CLBCuaToi;
import modal.CauLacBo;
import modal.KetNoiCSDL;
import modal.ThanhVien;
import modal.ThanhVienCLB;

public class CauLacBoDao {
    
    public ArrayList<CauLacBo> getDanhSachCLB() {
        ArrayList<CauLacBo> ds = new ArrayList<>();
        Connection cn = null;
        
        try {
            // 1. Mở kết nối
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            cn = kn.cn; // Lấy kết nối
            
            if (cn == null) {
                System.out.println("Lỗi DAO: Không thể kết nối CSDL");
                return ds;
            }

            // --- SỬA LỖI 1: Dùng LEFT JOIN để lấy tên phân loại ---
            String sql = "SELECT C.*, P.TenPhanLoai " +
                         "FROM CAULACBO C " +
                         "LEFT JOIN PHANLOAICLB P ON C.MaPhanLoai = P.MaPhanLoai";
            
            PreparedStatement cmd = cn.prepareStatement(sql);
            ResultSet rs = cmd.executeQuery();

            while (rs.next()) {
                // 1. Lấy MaCLB (Trong Model là int nên ở đây lấy getInt)
                int maCLB = rs.getInt("MaCLB"); 
                
                String tenCLB = rs.getString("TenCLB");
                String moTa = rs.getString("MoTa");
                String logo = rs.getString("Logo");
                int maChuNhiem = rs.getInt("MaChuNhiem");
                
                // Xử lý MaPhanLoai
                int tempMaPhanLoai = rs.getInt("MaPhanLoai");
                Integer maPhanLoai = rs.wasNull() ? null : tempMaPhanLoai;

                Date ngayThanhLap = rs.getDate("NgayThanhLap");
                String trangThai = rs.getString("TrangThai");
                
                // --- SỬA LỖI 3: Lấy dữ liệu thật từ SQL (thay vì gán cứng) ---
                String anhBia = rs.getString("AnhBia"); 
                String diaDiem = rs.getString("DiaDiem"); 
                int soLuongTV = rs.getInt("SoLuongThanhVien");
                
                // Lấy TenPhanLoai (Có được nhờ lệnh JOIN ở trên)
                String tenPhanLoai = rs.getString("TenPhanLoai");
                if (tenPhanLoai == null) tenPhanLoai = "Khác"; // Xử lý nếu null

                // --- SỬA LỖI 2: Gọi Constructor đúng thứ tự ---
                // Tham số đầu tiên phải là maCLB (không phải maChuNhiem)
                ds.add(new CauLacBo(maCLB, tenCLB, moTa, logo, maChuNhiem, maPhanLoai, 
                                    ngayThanhLap, trangThai, anhBia, tenPhanLoai, diaDiem, soLuongTV));
            }

            rs.close();
            cmd.close();
            cn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return ds;
    }
 // Thêm vào src/dao/CauLacBoDao.java

	 // Hàm lấy danh sách Ban Quản Trị (Chủ nhiệm, Phó chủ nhiệm...)
	 public ArrayList<ThanhVien> getBanQuanTri(int maCLB) {
	     ArrayList<ThanhVien> list = new ArrayList<>();
	     try {
	         KetNoiCSDL kn = new KetNoiCSDL();
	         kn.ketnoi();
	         // Lấy những người có vai trò KHÁC 'Thành viên' (tức là cán bộ)
	         String sql = "SELECT TV.*, ND.HoTen, ND.Avatar, ND.Email " +
	                      "FROM THANHVIEN TV JOIN NGUOIDUNG ND ON TV.MaNguoiDung = ND.MaNguoiDung " +
	                      "WHERE TV.MaCLB = ? AND TV.VaiTro NOT LIKE N'Thành viên'";
	         
	         PreparedStatement cmd = kn.cn.prepareStatement(sql);
	         cmd.setInt(1, maCLB);
	         ResultSet rs = cmd.executeQuery();
	         while(rs.next()) {
	             list.add(new ThanhVien(
	                 rs.getInt("MaNguoiDung"), rs.getInt("MaCLB"),
	                 rs.getString("VaiTro"), rs.getString("TrangThai"),
	                 rs.getDate("NgayThamGia"), rs.getString("LoiNhan"),
	                 rs.getString("HoTen"), rs.getString("Avatar"), rs.getString("Email")
	             ));
	         }
	         rs.close(); kn.cn.close();
	     } catch (Exception e) { e.printStackTrace(); }
	     return list;
	 }
	// Thêm vào trong class CauLacBoDao
	 public CauLacBo getCLBById(int idCanTim) {
	        CauLacBo clb = null; // Khởi tạo là null
	        try {
	            KetNoiCSDL kn = new KetNoiCSDL();
	            kn.ketnoi();
	            
	            // QUAN TRỌNG: Phải có LEFT JOIN để lấy được TenPhanLoai
	            String sql = "SELECT C.*, P.TenPhanLoai " +
	                         "FROM CAULACBO C " +
	                         "LEFT JOIN PHANLOAICLB P ON C.MaPhanLoai = P.MaPhanLoai " +
	                         "WHERE C.MaCLB = ?";
	                         
	            PreparedStatement cmd = kn.cn.prepareStatement(sql);
	            cmd.setInt(1, idCanTim);
	            ResultSet rs = cmd.executeQuery();
	            
	            // Dùng if (thay vì while) vì chỉ lấy 1 kết quả
	            if (rs.next()) {
	                // Lấy dữ liệu
	                int maCLB = rs.getInt("MaCLB"); 
	                String tenCLB = rs.getString("TenCLB");
	                String moTa = rs.getString("MoTa");
	                String logo = rs.getString("Logo");
	                int maChuNhiem = rs.getInt("MaChuNhiem");
	                
	                int tempMaPhanLoai = rs.getInt("MaPhanLoai");
	                Integer maPhanLoai = rs.wasNull() ? null : tempMaPhanLoai;

	                Date ngayThanhLap = rs.getDate("NgayThanhLap");
	                String trangThai = rs.getString("TrangThai");
	                String anhBia = rs.getString("AnhBia"); 
	                String diaDiem = rs.getString("DiaDiem"); 
	                int soLuongTV = rs.getInt("SoLuongThanhVien");
	                
	                String tenPhanLoai = rs.getString("TenPhanLoai");
	                if (tenPhanLoai == null) tenPhanLoai = "Khác";

	                // Tạo đối tượng (Sửa lỗi ds.add thành gán trực tiếp)
	                clb = new CauLacBo(maCLB, tenCLB, moTa, logo, maChuNhiem, maPhanLoai, 
	                                   ngayThanhLap, trangThai, anhBia, tenPhanLoai, diaDiem, soLuongTV);
	            }
	            rs.close(); kn.cn.close();
	        } catch (Exception e) { 
	            e.printStackTrace(); 
	        }
	        return clb; // Trả về đối tượng CLB tìm được (hoặc null nếu không thấy)
	    }
//	 public ArrayList<CLBCuaToi> getCLBCuaUser(int maUser) {
//		    ArrayList<CLBCuaToi> list = new ArrayList<>();
//		    try {
//		        KetNoiCSDL kn = new KetNoiCSDL();
//		        kn.ketnoi();
//		        
//		        // JOIN bảng THANHVIEN với CAULACBO để lấy thông tin
//		        String sql = "SELECT C.*, TV.VaiTro, TV.TrangThai AS TinhTrangTV, TV.NgayThamGia " +
//		                     "FROM THANHVIEN TV " +
//		                     "JOIN CAULACBO C ON TV.MaCLB = C.MaCLB " +
//		                     "WHERE TV.MaNguoiDung = ? " +
//		                     "ORDER BY TV.NgayThamGia DESC";
//		                     
//		        PreparedStatement cmd = kn.cn.prepareStatement(sql);
//		        cmd.setInt(1, maUser);
//		        ResultSet rs = cmd.executeQuery();
//		        
//		        while (rs.next()) {
//		            CLBCuaToi clb = new CLBCuaToi();
//		            // Map dữ liệu từ bảng CAULACBO
//		            clb.setMaCLB(rs.getInt("MaCLB"));
//		            clb.setTenCLB(rs.getString("TenCLB"));
//		            clb.setLogo(rs.getString("Logo"));
//		            clb.setAnhBia(rs.getString("AnhBia"));
//		            clb.setSoLuongThanhVien(rs.getInt("SoLuongThanhVien"));
//		            
//		            // Map dữ liệu từ bảng THANHVIEN
//		            clb.setVaiTroCaNhan(rs.getString("VaiTro"));
//		            clb.setTrangThaiCaNhan(rs.getString("TinhTrangTV")); // ChoDuyet/DaDuyet
//		            clb.setNgayGiaNhap(rs.getDate("NgayThamGia"));
//		            
//		            list.add(clb);
//		        }
//		        rs.close(); kn.cn.close();
//		    } catch (Exception e) { e.printStackTrace(); }
//		    return list;
//		}
	// Hàm tìm kiếm đa năng: Tên, Khu vực, Trường, Sắp xếp
	 public ArrayList<CauLacBo> timKiemCLB(String tuKhoa, String khuVuc, String thuocTruong, String sapXep) {
	     ArrayList<CauLacBo> ds = new ArrayList<>();
	     try {
	         KetNoiCSDL kn = new KetNoiCSDL();
	         kn.ketnoi();

	         // 1. Câu lệnh SQL cơ bản
	         StringBuilder sql = new StringBuilder("SELECT C.*, P.TenPhanLoai FROM CAULACBO C LEFT JOIN PHANLOAICLB P ON C.MaPhanLoai = P.MaPhanLoai WHERE 1=1 ");
	         
	         // 2. Ghép điều kiện Tìm kiếm từ khóa (Tên CLB)
	         if (tuKhoa != null && !tuKhoa.isEmpty()) {
	             sql.append(" AND C.TenCLB LIKE ? ");
	         }
	         // 3. Ghép điều kiện Khu vực
	         if (khuVuc != null && !khuVuc.equals("All")) {
	             sql.append(" AND C.DiaDiem LIKE ? ");
	         }
	         // 4. Ghép điều kiện Thuộc trường (Giả sử cột MoTa hoặc TenPhanLoai chứa tên trường)
	         if (thuocTruong != null && !thuocTruong.equals("All")) {
	             sql.append(" AND (C.MoTa LIKE ? OR P.TenPhanLoai LIKE ?) ");
	         }

	         // 5. Ghép điều kiện Sắp xếp
	         if (sapXep != null) {
	             switch (sapXep) {
	                 case "moiNhat": sql.append(" ORDER BY C.NgayThanhLap DESC"); break;
	                 case "dongTV": sql.append(" ORDER BY C.SoLuongThanhVien DESC"); break;
	                 default: sql.append(" ORDER BY C.TenCLB ASC"); break;
	             }
	         }

	         PreparedStatement cmd = kn.cn.prepareStatement(sql.toString());
	         
	         // 6. Gán giá trị vào dấu ? (Parameter Mapping)
	         int index = 1;
	         if (tuKhoa != null && !tuKhoa.isEmpty()) {
	             cmd.setString(index++, "%" + tuKhoa + "%");
	         }
	         if (khuVuc != null && !khuVuc.equals("All")) {
	             cmd.setString(index++, "%" + khuVuc + "%");
	         }
	         if (thuocTruong != null && !thuocTruong.equals("All")) {
	             cmd.setString(index++, "%" + thuocTruong + "%");
	             cmd.setString(index++, "%" + thuocTruong + "%");
	         }

	         ResultSet rs = cmd.executeQuery();
	         // ... (Code đọc dữ liệu giống hàm getDanhSachCLB cũ) ...
	         while (rs.next()) {
	              // Copy y nguyên đoạn new CauLacBo(...) ở hàm cũ bỏ vào đây
	              // Ví dụ:
	              ds.add(new CauLacBo(
	                  rs.getInt("MaCLB"), rs.getString("TenCLB"), rs.getString("MoTa"),
	                  rs.getString("Logo"), rs.getInt("MaChuNhiem"), rs.getInt("MaPhanLoai"),
	                  rs.getDate("NgayThanhLap"), rs.getString("TrangThai"), rs.getString("AnhBia"),
	                  rs.getString("TenPhanLoai"), rs.getString("DiaDiem"), rs.getInt("SoLuongThanhVien")
	              ));
	         }
	         
	         rs.close(); kn.cn.close();
	     } catch (Exception e) { e.printStackTrace(); }
	     return ds;
	 }
	 public boolean kiemTraUserLaChuNhiem(int maUser) {
		    try {
		        KetNoiCSDL kn = new KetNoiCSDL();
		        kn.ketnoi();
		        // Kiểm tra trong bảng CAULACBO xem có dòng nào MaChuNhiem = maUser không
		        String sql = "SELECT COUNT(*) FROM CAULACBO WHERE MaChuNhiem = ?";
		        PreparedStatement ps = kn.cn.prepareStatement(sql);
		        ps.setInt(1, maUser);
		        ResultSet rs = ps.executeQuery();
		        if (rs.next()) {
		            return rs.getInt(1) > 0;
		        }
		        kn.cn.close();
		    } catch (Exception e) { e.printStackTrace(); }
		    return false;
		}

	    // Hàm kiểm tra xem User có phải là thành viên của CLB không
	    public boolean kiemTraLaThanhVien(int maCLB, int maUser) {
	        boolean isMember = false;
	        try {
	            KetNoiCSDL kn = new KetNoiCSDL();
	            kn.ketnoi();
	            
	            // Câu lệnh SQL kiểm tra sự tồn tại trong bảng THANHVIEN (hoặc THANHVIEN_CLB tùy tên bảng của bạn)
	            // Giả sử bảng tên là THANHVIEN và có cột MaCLB, MaNguoiDung
	            String sql = "SELECT COUNT(*) FROM THANHVIEN WHERE MaCLB = ? AND MaNguoiDung = ?";
	            
	            PreparedStatement cmd = kn.cn.prepareStatement(sql);
	            cmd.setInt(1, maCLB);
	            cmd.setInt(2, maUser);
	            
	            ResultSet rs = cmd.executeQuery();
	            if (rs.next()) {
	                // Nếu số lượng > 0 nghĩa là đã tham gia
	                isMember = rs.getInt(1) > 0;
	            }
	            
	            rs.close();
	            kn.cn.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return isMember;
	    }
	 public boolean taoYeuCauThanhLapCLB(int maChuNhiem, String tenCLB, String moTa, String loaiCLB, String lyDo) {
		    try {
		        KetNoiCSDL kn = new KetNoiCSDL();
		        kn.ketnoi();
		        
		        // Giả sử bảng CAULACBO có các cột này. 
		        // Cot 'TrangThai' set la 'ChoDuyet' (Pending)
		        // Cot 'LyDoThanhLap' có thể lưu vào MoTa hoặc cột riêng tùy DB của bạn
		        String sql = "INSERT INTO CAULACBO (TenCLB, MaChuNhiem, MoTa, MaPhanLoai, TrangThai, NgayThanhLap) "
		                   + "VALUES (?, ?, ?, ?, N'ChoDuyet', GETDATE())";
		        
		        // Logic ánh xạ: Chuyển chữ từ Form thành ID số trong SQL
		        int maPL = 1; // Mặc định là 1 (Học thuật)
		        if(loaiCLB.equals("VanNghe")) maPL = 2;
		        else if(loaiCLB.equals("TheThao")) maPL = 3;
		        else if(loaiCLB.equals("TinhNguyen")) maPL = 4;
		        else if(loaiCLB.equals("Khac")) maPL = 5;

		        PreparedStatement ps = kn.cn.prepareStatement(sql);
		        ps.setNString(1, tenCLB);
		        ps.setInt(2, maChuNhiem);
		        ps.setNString(3, moTa + "\nLý do: " + lyDo);
		        ps.setInt(4, maPL); 
		        
		        int row = ps.executeUpdate();
		        kn.cn.close();
		        return row > 0;
		    } catch (Exception e) { 
		        e.printStackTrace(); 
		        return false;
		    }
	 }
	// Thêm vào trong class CauLacBoDao

	 public CauLacBo getCLBCuaChuNhiem(int maNguoiDung) {
	     CauLacBo clb = null;
	     try {
	         KetNoiCSDL kn = new KetNoiCSDL();
	         kn.ketnoi();
	         
	         // Tìm CLB mà người dùng này làm Chủ Nhiệm (MaChuNhiem khớp với MaNguoiDung)
	         // Dùng LEFT JOIN để lấy luôn tên phân loại cho đầy đủ dữ liệu
	         String sql = "SELECT C.*, P.TenPhanLoai " +
	                      "FROM CAULACBO C " +
	                      "LEFT JOIN PHANLOAICLB P ON C.MaPhanLoai = P.MaPhanLoai " +
	                      "WHERE C.MaChuNhiem = ?";
	                      
	         PreparedStatement ps = kn.cn.prepareStatement(sql);
	         ps.setInt(1, maNguoiDung);
	         ResultSet rs = ps.executeQuery();
	         
	         if (rs.next()) {
	             // Map dữ liệu từ SQL vào đối tượng Java
	             int maCLB = rs.getInt("MaCLB"); 
	             String tenCLB = rs.getString("TenCLB");
	             String moTa = rs.getString("MoTa");
	             String logo = rs.getString("Logo");
	             int maChuNhiem = rs.getInt("MaChuNhiem");
	             
	             int tempMaPhanLoai = rs.getInt("MaPhanLoai");
	             Integer maPhanLoai = rs.wasNull() ? null : tempMaPhanLoai;

	             java.sql.Date ngayThanhLap = rs.getDate("NgayThanhLap");
	             String trangThai = rs.getString("TrangThai");
	             String anhBia = rs.getString("AnhBia"); 
	             String diaDiem = rs.getString("DiaDiem"); 
	             int soLuongTV = rs.getInt("SoLuongThanhVien");
	             
	             String tenPhanLoai = rs.getString("TenPhanLoai");
	             if (tenPhanLoai == null) tenPhanLoai = "Khác";

	             // Tạo đối tượng
	             clb = new CauLacBo(maCLB, tenCLB, moTa, logo, maChuNhiem, maPhanLoai, 
	                                ngayThanhLap, trangThai, anhBia, tenPhanLoai, diaDiem, soLuongTV);
	         }
	         rs.close();
	         kn.cn.close();
	     } catch (Exception e) { e.printStackTrace(); }
	     return clb;
	 }
	//-------------------------------------------------------------QL- THONG TIN CLB -------------------------------------------------------
	// Trong CauLacBoDao.java
	 public void capNhatThongTinCoBan(int maCLB, String ten, String moTa, String logo, String bia, String theLoai, Date ngayTL) {
	     try {
	         KetNoiCSDL kn = new KetNoiCSDL();
	         kn.ketnoi();
	         
	         // Bạn nhớ kiểm tra tên cột trong DB có khớp không nhé (TenCLB, MoTa, Logo, AnhBia...)
	         String sql = "UPDATE CAULACBO SET TenCLB=?, MoTa=?, Logo=?, AnhBia=?, MaPhanLoai=?, NgayThanhLap=? WHERE MaCLB=?";
	         
	         // Lưu ý: MaPhanLoai cần convert từ String 'theLoai' sang int ID tương ứng 
	         // Nếu DB bạn lưu thẳng chữ "Học thuật" thì dùng setString, nếu lưu ID thì phải query lấy ID
	         // Ở đây giả sử DB bạn lưu text hoặc bạn đã xử lý logic ID
	         
	         // GIẢ ĐỊNH: Bạn lưu ID Phân loại. Bạn cần hàm lấy ID từ tên, hoặc Form JSP gửi value là ID.
	         // Tạm thời tôi hardcode logic đơn giản:
	         int maPhanLoai = 1; // Mặc định
	         if(theLoai.equals("Học thuật")) maPhanLoai = 1;
	         else if(theLoai.equals("Thể thao")) maPhanLoai = 2;
	         else if(theLoai.equals("Văn nghệ")) maPhanLoai = 3;
	         else if(theLoai.equals("Tình nguyện")) maPhanLoai = 4; // Ví dụ

	         PreparedStatement cmd = kn.cn.prepareStatement(sql);
	         cmd.setNString(1, ten);
	         cmd.setNString(2, moTa);
	         cmd.setString(3, logo);
	         cmd.setString(4, bia);
	         cmd.setInt(5, maPhanLoai);
	         cmd.setDate(6, ngayTL);
	         cmd.setInt(7, maCLB);
	         
	         cmd.executeUpdate();
	         kn.cn.close();
	     } catch (Exception e) {
	         e.printStackTrace();
	     }
	 }
	 
	 
	 //---------------------------------------------------------------Admin-------------------------------------------
	 
	// Trong CauLacBoDao.java

	// 1. Lấy danh sách toàn bộ CLB (cho Admin)
	public ArrayList<CauLacBo> getAllClubForAdmin() {
	    ArrayList<CauLacBo> ds = new ArrayList<>();
	    try {
	        KetNoiCSDL kn = new KetNoiCSDL();
	        kn.ketnoi();
	        // Lấy tất cả, sắp xếp: Chờ duyệt lên đầu -> Hoạt động -> Đã khóa
	        String sql = "SELECT * FROM CAULACBO ORDER BY CASE WHEN TrangThai = 'ChoDuyet' THEN 1 WHEN TrangThai = 'HoatDong' THEN 2 ELSE 3 END";
	        PreparedStatement cmd = kn.cn.prepareStatement(sql);
	        ResultSet rs = cmd.executeQuery();
	        while (rs.next()) {
	            // Map dữ liệu vào Model CauLacBo (như bạn đã làm trước đây)
	            ds.add(new CauLacBo(
	                rs.getInt("MaCLB"), rs.getString("TenCLB"), rs.getString("MoTa"),
	                rs.getString("Logo"), rs.getInt("MaChuNhiem"), rs.getInt("MaPhanLoai"),
	                rs.getDate("NgayThanhLap"), rs.getString("TrangThai"), 
	                rs.getString("AnhBia"), "", "", 0 // Các trường phụ
	            ));
	        }
	        rs.close(); kn.cn.close();
	    } catch (Exception e) { e.printStackTrace(); }
	    return ds;
	}

	// 2. Cập nhật trạng thái CLB (Duyệt / Khóa / Mở khóa)
	public boolean updateTrangThaiCLB(int maCLB, String trangThaiMoi) {
	    try {
	        KetNoiCSDL kn = new KetNoiCSDL();
	        kn.ketnoi();
	        String sql = "UPDATE CAULACBO SET TrangThai = ? WHERE MaCLB = ?";
	        PreparedStatement cmd = kn.cn.prepareStatement(sql);
	        cmd.setString(1, trangThaiMoi);
	        cmd.setInt(2, maCLB);
	        int kq = cmd.executeUpdate();
	        kn.cn.close();
	        return kq > 0;
	    } catch (Exception e) { e.printStackTrace(); return false; }
	}
	
	public int countAll() {
	    try {
	        modal.KetNoiCSDL kn = new modal.KetNoiCSDL();
	        kn.ketnoi();
	        String sql = "SELECT COUNT(*) FROM CauLacBo";
	        java.sql.PreparedStatement cmd = kn.cn.prepareStatement(sql);
	        java.sql.ResultSet rs = cmd.executeQuery();
	        if (rs.next()) return rs.getInt(1);
	        kn.cn.close();
	    } catch (Exception e) { e.printStackTrace(); }
	    return 0;
	}
	// 1. Thêm CLB Mới
    public boolean themCLB(String tenCLB, int maChuNhiem, String moTa) {
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            // Mặc định tạo ra là 'HoatDong'
            String sql = "INSERT INTO CauLacBo (TenCLB, MaChuNhiem, MoTa, NgayThanhLap, TrangThai, SoLuongThanhVien) VALUES (?, ?, ?, GETDATE(), 'HoatDong', 0)";
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            cmd.setString(1, tenCLB);
            cmd.setInt(2, maChuNhiem);
            cmd.setString(3, moTa);
            
            int kq = cmd.executeUpdate();
            kn.cn.close();
            return kq > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // 2. Sửa thông tin CLB
    public boolean suaCLB(int maCLB, String tenCLB, int maChuNhiem, String moTa) {
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            String sql = "UPDATE CauLacBo SET TenCLB=?, MaChuNhiem=?, MoTa=? WHERE MaCLB=?";
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            cmd.setString(1, tenCLB);
            cmd.setInt(2, maChuNhiem);
            cmd.setString(3, moTa);
            cmd.setInt(4, maCLB);
            
            int kq = cmd.executeUpdate();
            kn.cn.close();
            return kq > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

 // Sửa lại hàm Khóa: Lưu số '0'
    public boolean khoaCLB(int maCLB) {
        KetNoiCSDL kn = new KetNoiCSDL();
        try {
            kn.ketnoi();
            // SỬA Ở ĐÂY: Set TrangThai = '0'
            String sql = "UPDATE CauLacBo SET TrangThai='0' WHERE MaCLB=?";
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            cmd.setInt(1, maCLB);
            int kq = cmd.executeUpdate();
            return kq > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            try { if(kn.cn!=null) kn.cn.close(); } catch(Exception e){}
        }
    }

    // Sửa lại hàm Mở Khóa: Lưu số '1'
    public boolean moKhoaCLB(int maCLB) {
        KetNoiCSDL kn = new KetNoiCSDL();
        try {
            kn.ketnoi();
            // SỬA Ở ĐÂY: Set TrangThai = '1'
            String sql = "UPDATE CauLacBo SET TrangThai='1' WHERE MaCLB=?";
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            cmd.setInt(1, maCLB);
            int kq = cmd.executeUpdate();
            return kq > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            try { if(kn.cn!=null) kn.cn.close(); } catch(Exception e){}
        }
    }
    public ArrayList<CauLacBo> timKiemCLB(String key) {
        ArrayList<CauLacBo> ds = new ArrayList<CauLacBo>();
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            
            // Tìm kiếm gần đúng theo tên CLB
            String sql = "SELECT * FROM CauLacBo WHERE TenCLB LIKE ?";
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            cmd.setString(1, "%" + key + "%");
            
            ResultSet rs = cmd.executeQuery();
            while (rs.next()) {
                CauLacBo clb = new CauLacBo();
                clb.setMaCLB(rs.getInt("MaCLB"));
                clb.setTenCLB(rs.getString("TenCLB"));
                clb.setMaChuNhiem(rs.getInt("MaChuNhiem"));
                clb.setMoTa(rs.getString("MoTa"));
                clb.setNgayThanhLap(rs.getDate("NgayThanhLap"));
                clb.setTrangThai(rs.getString("TrangThai"));
                ds.add(clb);
            }
            kn.cn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ds;
    }
    public int demCLBtheotrangthai(String status) {
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            // Nếu status null thì đếm tất cả, nếu có status thì lọc theo trạng thái
            String sql = (status == null) ? "SELECT COUNT(*) FROM CauLacBo" 
                                          : "SELECT COUNT(*) FROM CauLacBo WHERE TrangThai = ?";
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            if (status != null) cmd.setString(1, status);
            ResultSet rs = cmd.executeQuery();
            if (rs.next()) return rs.getInt(1);
            kn.cn.close();
        } catch (Exception e) { e.printStackTrace(); }
        return 0;
    }

    public ArrayList<CauLacBo> laytop5CLB() {
        ArrayList<CauLacBo> ds = new ArrayList<>();
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            // Lấy 5 CLB mới nhất dựa trên ngày thành lập hoặc ID giảm dần
            String sql = "SELECT TOP 5 * FROM CauLacBo ORDER BY NgayThanhLap DESC";
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            ResultSet rs = cmd.executeQuery();
            while (rs.next()) {
                CauLacBo clb = new CauLacBo();
                clb.setTenCLB(rs.getString("TenCLB"));
                clb.setNgayThanhLap(rs.getDate("NgayThanhLap"));
                ds.add(clb);
            }
            kn.cn.close();
        } catch (Exception e) { e.printStackTrace(); }
        return ds;
    }
    
}