package bo;

import java.util.ArrayList;

import dao.DangKyCLBDao;
import modal.CLBCuaToi;
import modal.DangKyCLB;

public class DangKyCLBBo {

    DangKyCLBDao dao = new DangKyCLBDao();


    public boolean guiDonDangKy(int maNguoiDung, int maCLB, String lyDo) {

        if (lyDo == null || lyDo.trim().isEmpty()) {
            return false; 
        }
        return dao.guiDonDangKy(maNguoiDung, maCLB, lyDo);
    }
    public boolean taoDonDangKy(int maUser, int maCLB, String loiNhan) {
    	return dao.guiDonDangKy(maUser, maCLB, loiNhan);
    }
    public boolean kiemTraDaGuiDon(int maUser, int maCLB) {
    	return dao.kiemTraDaGuiDon(maUser, maCLB);
    }
 
    public ArrayList<DangKyCLB> getDanhSachChoDuyet(int maCLB) {
        return dao.getDanhSachChoDuyet(maCLB);
    }


    public void xuLyDonDangKy(int maDangKy, String trangThaiMoi, int maNguoiDuyet) {
  
        dao.xuLyDonDangKy(maDangKy, trangThaiMoi, maNguoiDuyet);
    }
    public void duyetDonThamGia(int idDon) {
        dao.duyetDonThamGia(idDon);
    }


    public void tuChoiDonThamGia(int idDon) {
        dao.tuChoiDon(idDon);
    }

}
