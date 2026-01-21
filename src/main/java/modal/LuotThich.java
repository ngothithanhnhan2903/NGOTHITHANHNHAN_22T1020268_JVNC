package modal;

import java.sql.Date;

public class LuotThich {
	private int maNguoiDung;
	private int maBaiViet;
	private Date thoiGianThich;
	public LuotThich() {
		super();
		// TODO Auto-generated constructor stub
	}
	public LuotThich(int maNguoiDung, int maBaiViet, Date thoiGianThich) {
		super();
		this.maNguoiDung = maNguoiDung;
		this.maBaiViet = maBaiViet;
		this.thoiGianThich = thoiGianThich;
	}
	public int getMaNguoiDung() {
		return maNguoiDung;
	}
	public void setMaNguoiDung(int maNguoiDung) {
		this.maNguoiDung = maNguoiDung;
	}
	public int getMaBaiViet() {
		return maBaiViet;
	}
	public void setMaBaiViet(int maBaiViet) {
		this.maBaiViet = maBaiViet;
	}
	public Date getThoiGianThich() {
		return thoiGianThich;
	}
	public void setThoiGianThich(Date thoiGianThich) {
		this.thoiGianThich = thoiGianThich;
	}
	
	
}
