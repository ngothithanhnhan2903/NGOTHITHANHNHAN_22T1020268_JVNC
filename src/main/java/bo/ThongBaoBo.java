package bo;

import java.util.ArrayList;

import dao.ThongBaoDao;
import modal.ThongBao;

public class ThongBaoBo {


    ThongBaoDao dao = new ThongBaoDao();


    public ArrayList<ThongBao> getThongBaoCuaToi(int maUser) {
        return dao.getThongBaoCuaToi(maUser);
    }

    public int demSoLuongChuaDoc(int maUser) {
        ArrayList<ThongBao> list = dao.getThongBaoCuaToi(maUser);
        int dem = 0;
        for (ThongBao tb : list) {
            if (!tb.isDaXem()) { // Nếu daXem là false
                dem++;
            }
        }
        return dem;
    }
}