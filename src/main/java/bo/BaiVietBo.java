package bo;

import java.util.ArrayList;


import dao.BaiVietDao;
import modal.BaiViet;
import modal.BinhLuan;

public class BaiVietBo {
    
	BaiVietDao baiVietDao = new BaiVietDao();

	public ArrayList<BaiViet> getAllBaiViet(int maNguoiDungHienTai) {
        return baiVietDao.getAllBaiViet(maNguoiDungHienTai);
    }

    public boolean themBaiViet(int maCLB, String tieuDe, String noiDung, ArrayList<String> dsAnh) {
        return baiVietDao.themBaiViet(maCLB, tieuDe, noiDung, dsAnh);
    }

    public ArrayList<BaiViet> getDSBaiVietCuaCLB(int maCLB) {
        return baiVietDao.getDSBaiVietCuaCLB(maCLB);
    }   
    public boolean themBaiViet(int maCLB, int maNguoiDang, String tieuDe, String noiDung, ArrayList<String> dsAnh) {
        return baiVietDao.themBaiViet(maCLB, maNguoiDang, tieuDe, noiDung, dsAnh);
    }
    public ArrayList<BaiViet> getBaiVietChoDuyet(int maCLB) {
        return baiVietDao.getBaiVietChoDuyet(maCLB);
    }
    public ArrayList<BaiViet> getDSBaiVietDaDuyetCuaCLB(int maCLB, int maNguoiDungHienTai) {
        return baiVietDao.getDSBaiVietDaDuyetCuaCLB(maCLB, maNguoiDungHienTai);
    }
}