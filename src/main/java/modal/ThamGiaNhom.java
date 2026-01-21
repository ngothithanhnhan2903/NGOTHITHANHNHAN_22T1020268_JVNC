package modal;

import java.sql.Date;

public class ThamGiaNhom {
	private int maHoiThoai;
	private int maNguoiDung;
	private Date thoiGianThamGia;
	public ThamGiaNhom() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ThamGiaNhom(int maHoiThoai, int maNguoiDung, Date thoiGianThamGia) {
		super();
		this.maHoiThoai = maHoiThoai;
		this.maNguoiDung = maNguoiDung;
		this.thoiGianThamGia = thoiGianThamGia;
	}
	public int getMaHoiThoai() {
		return maHoiThoai;
	}
	public void setMaHoiThoai(int maHoiThoai) {
		this.maHoiThoai = maHoiThoai;
	}
	public int getMaNguoiDung() {
		return maNguoiDung;
	}
	public void setMaNguoiDung(int maNguoiDung) {
		this.maNguoiDung = maNguoiDung;
	}
	public Date getThoiGianThamGia() {
		return thoiGianThamGia;
	}
	public void setThoiGianThamGia(Date thoiGianThamGia) {
		this.thoiGianThamGia = thoiGianThamGia;
	}
	
}
