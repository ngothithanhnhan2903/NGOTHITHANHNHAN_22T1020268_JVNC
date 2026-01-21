package modal;

import java.sql.Date;

public class TheoDoiCLB {
	private int maNguoiDung; 
    private int maCLB; 
    private Date thoiGianTheoDoi;
	public TheoDoiCLB() {
		super();
		// TODO Auto-generated constructor stub
	}
	public TheoDoiCLB(int maNguoiDung, int maCLB, Date thoiGianTheoDoi) {
		super();
		this.maNguoiDung = maNguoiDung;
		this.maCLB = maCLB;
		this.thoiGianTheoDoi = thoiGianTheoDoi;
	}
	public int getMaNguoiDung() {
		return maNguoiDung;
	}
	public void setMaNguoiDung(int maNguoiDung) {
		this.maNguoiDung = maNguoiDung;
	}
	public int getMaCLB() {
		return maCLB;
	}
	public void setMaCLB(int maCLB) {
		this.maCLB = maCLB;
	}
	public Date getThoiGianTheoDoi() {
		return thoiGianTheoDoi;
	}
	public void setThoiGianTheoDoi(Date thoiGianTheoDoi) {
		this.thoiGianTheoDoi = thoiGianTheoDoi;
	}
    
    
}
