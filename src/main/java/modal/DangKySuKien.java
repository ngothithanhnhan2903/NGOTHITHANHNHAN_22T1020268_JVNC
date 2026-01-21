package modal;

import java.sql.Date;

public class DangKySuKien {
	private int maNguoiDung;
	private int maSuKien;
	private String trangThaiDangKy;
	private Date thoiGianDangKy;
	public DangKySuKien() {
		super();
		// TODO Auto-generated constructor stub
	}
	public DangKySuKien(int maNguoiDung, int maSuKien, String trangThaiDangKy, Date thoiGianDangKy) {
		super();
		this.maNguoiDung = maNguoiDung;
		this.maSuKien = maSuKien;
		this.trangThaiDangKy = trangThaiDangKy;
		this.thoiGianDangKy = thoiGianDangKy;
	}
	public int getMaNguoiDung() {
		return maNguoiDung;
	}
	public void setMaNguoiDung(int maNguoiDung) {
		this.maNguoiDung = maNguoiDung;
	}
	public int getMaSuKien() {
		return maSuKien;
	}
	public void setMaSuKien(int maSuKien) {
		this.maSuKien = maSuKien;
	}
	public String getTrangThaiDangKy() {
		return trangThaiDangKy;
	}
	public void setTrangThaiDangKy(String trangThaiDangKy) {
		this.trangThaiDangKy = trangThaiDangKy;
	}
	public Date getThoiGianDangKy() {
		return thoiGianDangKy;
	}
	public void setThoiGianDangKy(Date thoiGianDangKy) {
		this.thoiGianDangKy = thoiGianDangKy;
	}
	
}
