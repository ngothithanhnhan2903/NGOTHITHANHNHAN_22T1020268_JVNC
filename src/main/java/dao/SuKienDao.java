package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import modal.KetNoiCSDL;
import modal.SuKien;


public class SuKienDao {
	// Hàm lấy danh sách sự kiện của một CLB cụ thể
    public ArrayList<SuKien> getDanhSachSuKien(int maCLB) {
        ArrayList<SuKien> ds = new ArrayList<>();
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            
            // Sắp xếp sự kiện mới nhất lên đầu (ORDER BY NgayToChuc DESC)
            String sql = "SELECT * FROM SUKIEN WHERE MaCLB = ? ORDER BY NgayToChuc DESC";
            
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            cmd.setInt(1, maCLB);
            
            ResultSet rs = cmd.executeQuery();
            while (rs.next()) {
                // Tạo đối tượng SuKien với Constructor đầy đủ tham số
                // Lưu ý: Thứ tự tham số phải khớp Y HỆT trong file SuKien.java của bạn
                SuKien sk = new SuKien(
                    rs.getInt("MaSuKien"),
                    rs.getString("TenSuKien"),
                    rs.getString("MoTa"),
                    rs.getTimestamp("NgayToChuc"), // Lấy cả ngày giờ
                    rs.getString("DiaDiem"),
                    rs.getInt("MaCLB"),
                    rs.getInt("MaNguoiTao"),
                    rs.getString("TrangThai"),
                    rs.getString("HinhAnh")
                );
                ds.add(sk);
            }
            
            rs.close();
            kn.cn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ds;
    }

 // Hàm 2: Tìm kiếm sự kiện (Đã cập nhật theo Model mới)
    public ArrayList<SuKien> timKiemSuKien(String tuKhoa, String loaiSK, String khuVuc, String sapXep) {
        ArrayList<SuKien> list = new ArrayList<>();
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();

            // 1. Tạo câu SQL động
            StringBuilder sql = new StringBuilder("SELECT * FROM SUKIEN WHERE 1=1");

            // Ghép điều kiện tìm kiếm
            if (tuKhoa != null && !tuKhoa.trim().isEmpty()) {
                sql.append(" AND TenSuKien LIKE ? ");
            }
            // Giả sử loaiSK tìm trong Mô tả hoặc Tên (tùy logic của bạn)
            if (loaiSK != null && !loaiSK.equals("All")) {
                sql.append(" AND (MoTa LIKE ? OR TenSuKien LIKE ?) ");
            }
            if (khuVuc != null && !khuVuc.equals("All")) {
                sql.append(" AND DiaDiem LIKE ? ");
            }

            // Sắp xếp
            if (sapXep != null) {
                switch (sapXep) {
                    case "moiNhat": 
                        sql.append(" ORDER BY NgayToChuc DESC"); 
                        break;
                    case "sapDienRa": 
                        sql.append(" ORDER BY NgayToChuc ASC"); 
                        break;
                    default: 
                        sql.append(" ORDER BY NgayToChuc DESC"); 
                        break;
                }
            } else {
                sql.append(" ORDER BY NgayToChuc DESC");
            }

            PreparedStatement cmd = kn.cn.prepareStatement(sql.toString());

            // 2. Gán giá trị vào dấu ?
            int index = 1;
            if (tuKhoa != null && !tuKhoa.trim().isEmpty()) {
                cmd.setString(index++, "%" + tuKhoa + "%");
            }
            if (loaiSK != null && !loaiSK.equals("All")) {
                cmd.setString(index++, "%" + loaiSK + "%");
                cmd.setString(index++, "%" + loaiSK + "%");
            }
            if (khuVuc != null && !khuVuc.equals("All")) {
                cmd.setString(index++, "%" + khuVuc + "%");
            }

            // 3. Thực thi và đọc kết quả
            ResultSet rs = cmd.executeQuery();
            while (rs.next()) {
                SuKien sk = new SuKien();

                // --- CẬP NHẬT THEO MODEL MỚI ---
                
                // 1. Mã sự kiện là int
                sk.setMaSuKien(rs.getInt("MaSuKien")); 
                
                sk.setTenSuKien(rs.getString("TenSuKien"));
                sk.setMoTa(rs.getString("MoTa"));
                
                // 2. Ngày tổ chức là Timestamp
                sk.setNgayToChuc(rs.getTimestamp("NgayToChuc")); 
                
                sk.setDiadiem(rs.getString("DiaDiem"));
                sk.setHinhAnh(rs.getString("HinhAnh"));
                sk.setTrangThai(rs.getString("TrangThai"));
                
                // 3. Mã CLB là int
                sk.setMaCLB(rs.getInt("MaCLB")); 
                
                sk.setMaNguoiTao(rs.getInt("MaNguoiTao"));

                list.add(sk);
            }
            
            rs.close(); 
            kn.cn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
 // 2. Lấy sự kiện SẮP DIỄN RA (Ngày tổ chức > Ngày hiện tại)
    public ArrayList<SuKien> getSuKienSapDienRa(int maCLB) {
        ArrayList<SuKien> ds = new ArrayList<>();
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            // Lấy sự kiện tương lai, sắp xếp ngày gần nhất lên đầu
            String sql = "SELECT * FROM SUKIEN WHERE MaCLB = ? AND NgayToChuc >= GETDATE() ORDER BY NgayToChuc ASC";
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            cmd.setInt(1, maCLB);
            ResultSet rs = cmd.executeQuery();
            while (rs.next()) {
                ds.add(mapResultSetToSuKien(rs));
            }
            rs.close(); kn.cn.close();
        } catch (Exception e) { e.printStackTrace(); }
        return ds;
    }

    // 3. Lấy sự kiện ĐÃ KẾT THÚC (Ngày tổ chức < Ngày hiện tại)
    public ArrayList<SuKien> getSuKienDaKetThuc(int maCLB) {
        ArrayList<SuKien> ds = new ArrayList<>();
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            // Lấy sự kiện quá khứ, sự kiện mới nhất (gần hiện tại nhất) lên đầu
            String sql = "SELECT * FROM SUKIEN WHERE MaCLB = ? AND NgayToChuc < GETDATE() ORDER BY NgayToChuc DESC";
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            cmd.setInt(1, maCLB);
            ResultSet rs = cmd.executeQuery();
            while (rs.next()) {
                ds.add(mapResultSetToSuKien(rs));
            }
            rs.close(); kn.cn.close();
        } catch (Exception e) { e.printStackTrace(); }
        return ds;
    }
    
    // 4. THÊM sự kiện mới
    public boolean themSuKien(SuKien sk) {
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            String sql = "INSERT INTO SUKIEN (TenSuKien, MoTa, NgayToChuc, DiaDiem, MaCLB, MaNguoiTao, TrangThai, HinhAnh) VALUES (?,?,?,?,?,?,?,?)";
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            cmd.setNString(1, sk.getTenSuKien());
            cmd.setNString(2, sk.getMoTa());
            cmd.setTimestamp(3, sk.getNgayToChuc());
            cmd.setNString(4, sk.getDiadiem());
            cmd.setInt(5, sk.getMaCLB());
            cmd.setInt(6, sk.getMaNguoiTao());
            cmd.setNString(7, "Sắp diễn ra");
            cmd.setString(8, sk.getHinhAnh());
            
            int kq = cmd.executeUpdate();
            kn.cn.close();
            return kq > 0;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    // 5. XÓA sự kiện
    public boolean xoaSuKien(int maSuKien) {
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            // Xóa tham gia trước (nếu có ràng buộc khóa ngoại) hoặc xóa cascade
            String sqlDeleteThamGia = "DELETE FROM THAMGIASUKIEN WHERE MaSuKien = ?";
            PreparedStatement cmd1 = kn.cn.prepareStatement(sqlDeleteThamGia);
            cmd1.setInt(1, maSuKien);
            cmd1.executeUpdate();

            // Xóa sự kiện
            String sql = "DELETE FROM SUKIEN WHERE MaSuKien = ?";
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            cmd.setInt(1, maSuKien);
            int kq = cmd.executeUpdate();
            kn.cn.close();
            return kq > 0;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    // 6. CẬP NHẬT sự kiện
    public boolean suaSuKien(SuKien sk) {
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            String sql = "UPDATE SUKIEN SET TenSuKien=?, MoTa=?, NgayToChuc=?, DiaDiem=?, HinhAnh=? WHERE MaSuKien=?";
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            cmd.setNString(1, sk.getTenSuKien());
            cmd.setNString(2, sk.getMoTa());
            cmd.setTimestamp(3, sk.getNgayToChuc());
            cmd.setNString(4, sk.getDiadiem());
            cmd.setString(5, sk.getHinhAnh());
            cmd.setInt(6, sk.getMaSuKien());
            
            int kq = cmd.executeUpdate();
            kn.cn.close();
            return kq > 0;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }
    
    // 7. ĐIỂM DANH (Cập nhật bảng THAMGIASUKIEN)
    public boolean diemDanh(int maThamGia) {
        try {
            KetNoiCSDL kn = new KetNoiCSDL();
            kn.ketnoi();
            String sql = "UPDATE THAMGIASUKIEN SET TrangThai = N'Đã điểm danh' WHERE MaThamGia = ?";
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            cmd.setInt(1, maThamGia);
            int kq = cmd.executeUpdate();
            kn.cn.close();
            return kq > 0;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    // Hàm phụ trợ để map dữ liệu cho gọn code
    private SuKien mapResultSetToSuKien(ResultSet rs) throws Exception {
        return new SuKien(
            rs.getInt("MaSuKien"), rs.getString("TenSuKien"), rs.getString("MoTa"),
            rs.getTimestamp("NgayToChuc"), rs.getString("DiaDiem"), rs.getInt("MaCLB"),
            rs.getInt("MaNguoiTao"), rs.getString("TrangThai"), rs.getString("HinhAnh")
        );
    }

}