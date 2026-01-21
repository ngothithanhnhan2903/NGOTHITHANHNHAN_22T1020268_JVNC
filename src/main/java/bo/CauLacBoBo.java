package bo;

import java.sql.Date;
import java.util.ArrayList;

import dao.CauLacBoDao;
import modal.CLBCuaToi;
import modal.CauLacBo;
import modal.ThanhVien;
import modal.ThanhVienCLB;

public class CauLacBoBo {
	CauLacBoDao cauLacBoDao = new CauLacBoDao();

    public ArrayList<CauLacBo> getDanhSachCLB() {
    	return cauLacBoDao.getDanhSachCLB(); 
    }
    public ArrayList<ThanhVien> getBanQuanTri(int maCLB) {
    	return cauLacBoDao.getBanQuanTri(maCLB);
    	}
    public CauLacBo getCLBById(int maCLB) {
        return cauLacBoDao.getCLBById(maCLB); 
    }
//    public ArrayList<CLBCuaToi> getCLBCuaUser(int maUser) {
//        return cauLacBoDao.getCLBCuaUser(maUser);
//    }
    


    public ArrayList<CauLacBo> timKiemCLB(String tuKhoa, String khuVuc, String thuocTruong, String sapXep) {

        // Xóa khoảng trắng thừa ở đầu đuôi từ khóa tìm kiếm để kết quả chính xác hơn
        if (tuKhoa != null) {
            tuKhoa = tuKhoa.trim();
        }

        return cauLacBoDao.timKiemCLB(tuKhoa, khuVuc, thuocTruong, sapXep);
    }
    public boolean kiemTraUserLaChuNhiem(int maUser) {
    	return cauLacBoDao.kiemTraUserLaChuNhiem(maUser);
    }
    public boolean taoYeuCauThanhLapCLB(int maChuNhiem, String tenCLB, String moTa, String loaiCLB, String lyDo) {
    	return cauLacBoDao.taoYeuCauThanhLapCLB(maChuNhiem, tenCLB, moTa, loaiCLB, lyDo);
    }
    public CauLacBo getCLBCuaChuNhiem(int maNguoiDung) {
    	return	cauLacBoDao.getCLBCuaChuNhiem(maNguoiDung);
    }
    public boolean kiemTraLaThanhVien(int maCLB, int maUser) {
        return cauLacBoDao.kiemTraLaThanhVien(maCLB, maUser);
    }
    public void capNhatThongTinCoBan(int maCLB, String ten, String moTa, String logo, String bia, String theLoai, Date ngayTL) {
    	 cauLacBoDao.capNhatThongTinCoBan(maCLB, ten, moTa, logo, bia, theLoai, ngayTL);
    }
    //admi
	public ArrayList<CauLacBo> getAllClubForAdmin() {
	 return	cauLacBoDao.getAllClubForAdmin();
	}
	
	public boolean updateTrangThaiCLB(int maCLB, String trangThaiMoi) {
		return cauLacBoDao.updateTrangThaiCLB(maCLB, trangThaiMoi);
	}
	public int countAll() {
        return cauLacBoDao.countAll();
    }
	

    public boolean themCLB(String tenCLB, int maChuNhiem, String moTa) {
        return cauLacBoDao.themCLB(tenCLB, maChuNhiem, moTa);
    }

    public boolean suaCLB(int maCLB, String tenCLB, int maChuNhiem, String moTa) {
        return cauLacBoDao.suaCLB(maCLB, tenCLB, maChuNhiem, moTa);
    }

    public boolean khoaCLB(int maCLB) {
        return cauLacBoDao.khoaCLB(maCLB);
    }

    public boolean moKhoaCLB(int maCLB) {
        return cauLacBoDao.moKhoaCLB(maCLB);
    }

    public ArrayList<CauLacBo> timKiemCLB(String key) {
       
        return cauLacBoDao.timKiemCLB(key); 
    }
    public int demCLBtheotrangthai(String status) {
    	return cauLacBoDao.demCLBtheotrangthai(status);
    }
    public ArrayList<CauLacBo> laytop5CLB() {
    	return cauLacBoDao.laytop5CLB();
    }
}
