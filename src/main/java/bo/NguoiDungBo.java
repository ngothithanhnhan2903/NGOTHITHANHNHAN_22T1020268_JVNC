package bo;

import java.sql.Date;
import java.util.ArrayList;

import dao.NguoiDungDao;
import modal.NguoiDung;

public class NguoiDungBo {

    NguoiDungDao dao = new NguoiDungDao();


    public NguoiDung checkLogin(String user, String pass) {

        return dao.kiemtradangnhap(user, pass);
    }
    public boolean datontaiTK(String user) {
        return dao.datontaiTK(user);
    }
    public boolean taikhoandangky(String user, String pass, String email, String hoTen) {
        if (dao.kiemtratontaiTK(user)) {
            return false; 
        }

        dao.dangky(user, pass, email, hoTen);
        return true;
    }
    public boolean capNhatThongTin(int maND, String hoTen, String email, String sdt, Date ngaySinh, String chuyenNganh, String truong) {
    	return dao.capNhatThongTin(maND, hoTen, email, sdt, ngaySinh, chuyenNganh, truong);
    }
//------------------admin----------------
    public ArrayList<NguoiDung> getDanhSachNguoiDung() {
        return dao.getDanhSachNguoiDung();
    }


    public void khoaTaiKhoan(int maND) {
        dao.khoaTaiKhoan(maND);
    }

    public void moKhoaTaiKhoan(int maND) {
        dao.moKhoaTaiKhoan(maND);
    }

    public void resetMatKhau(int maND) {
        dao.resetMatKhau(maND);
    }
    
    public NguoiDung laythongtinnguoidungtheoID(int maND) {
        return dao.laythongtinnguoidungtheoID(maND);
    }
    
    public void suathongtinnguoidung(int maND, String hoTen, String email, String sdt, String vaiTro) {
        dao.suathongtinnguoidung(maND, hoTen, email, sdt, vaiTro);
    }
    public boolean themNguoiDungByAdmin(String user, String pass, String hoTen, String email, String sdt, String vaiTro) {

        if (dao.datontaiTK(user)) {
            return false; // Đã tồn tại -> Không thêm được
        }
 
        return dao.themNguoiDungByAdmin(user, pass, hoTen, email, sdt, vaiTro);
    }
    public java.util.ArrayList<NguoiDung> timKiemNguoiDung(String key) {
        return dao.timKiemNguoiDung(key);
    }
    public int demTatCaNguoiDung() {
    	return dao.demTatCaNguoiDung();
    }
}