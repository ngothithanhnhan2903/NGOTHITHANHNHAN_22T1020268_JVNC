package bo;

import dao.BinhLuanDao;

public class BinhLuanBo {
	BinhLuanDao bldao = new BinhLuanDao();
	public void xoaBinhLuan(int maBinhLuan) {
		bldao.xoaBinhLuan(maBinhLuan);
	}
	public boolean suaBinhLuan(int maBinhLuan, String noiDungMoi) {
        
        return bldao.suaBinhLuan(maBinhLuan, noiDungMoi); 
    }
	 public void themBinhLuan(int maBaiViet, int maNguoiDung, String noiDung) {
		 bldao.themBinhLuan(maBaiViet, maNguoiDung, noiDung);
	 }
}
