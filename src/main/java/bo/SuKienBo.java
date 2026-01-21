package bo;

import java.util.ArrayList;
import dao.SuKienDao;
import modal.SuKien;

public class SuKienBo {

   
    SuKienDao dao = new SuKienDao();
    public ArrayList<SuKien> getDanhSachSuKien(int maCLB) {
        return dao.getDanhSachSuKien(maCLB);
    }
    public ArrayList<SuKien> timKiemSuKien(String tuKhoa, String loaiSK, String khuVuc, String sapXep) {
        return dao.timKiemSuKien(tuKhoa, loaiSK, khuVuc, sapXep);
    }
    public ArrayList<SuKien> getSuKienSapDienRa(int maCLB) {
        return dao.getSuKienSapDienRa(maCLB);
    }

    public ArrayList<SuKien> getSuKienDaKetThuc(int maCLB) {
        return dao.getSuKienDaKetThuc(maCLB);
    }

    public boolean themSuKien(SuKien sk) {
        return dao.themSuKien(sk);
    }

    public boolean xoaSuKien(int maSuKien) {
        return dao.xoaSuKien(maSuKien);
    }

    public boolean suaSuKien(SuKien sk) {
        return dao.suaSuKien(sk);
    }
    
    public boolean diemDanh(int maThamGia) {
        return dao.diemDanh(maThamGia);
    }
}