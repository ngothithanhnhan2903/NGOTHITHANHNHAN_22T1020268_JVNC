package bo;

import java.util.ArrayList;
import java.util.HashMap;

import dao.ThanhVienDao;
import modal.CLBCuaToi;
import modal.ThanhVien;
import modal.ThanhVienCLB;

public class ThanhVienBo {
	ThanhVienDao dao = new ThanhVienDao();


    public boolean kienTraDaThamGia(int maUser, int maCLB) {
        return dao.kienTraDaThamGia(maUser, maCLB);
    }


    public boolean dangKyThamGia(int maUser, int maCLB, String loiNhan) {

        if (loiNhan == null) {
            loiNhan = "Mong muốn tham gia CLB";
        }
        return dao.dangKyThamGia(maUser, maCLB, loiNhan);
    }
    

    public ArrayList<ThanhVien> getDanhSachThanhVien(int maCLB) {
        return dao.getDanhSachThanhVien(maCLB);
    }

    public boolean duyetThanhVien(int maUser, int maCLB) {
        return dao.duyetThanhVien(maUser, maCLB);
    }

    public boolean xoaThanhVien(int maUser, int maCLB) {
        return dao.xoaThanhVien(maUser, maCLB);
    }
    public HashMap<Integer, String> getTrangThaiThamGiaCuaUser(int maUser) {
        return dao.getTrangThaiThamGiaCuaUser(maUser);
    }
    public ArrayList<CLBCuaToi> getHoatDongCuaUser(int maND) {
    	return dao.getHoatDongCuaUser(maND);
    }
    public boolean checkLaQuanLy(int maND) {
    	return dao.checkLaQuanLy(maND);
    }
}
