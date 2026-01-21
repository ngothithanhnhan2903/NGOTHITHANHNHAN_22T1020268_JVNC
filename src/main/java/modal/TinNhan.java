package modal;

import java.sql.Date;

public class TinNhan {
    private int maTinNhan;
    private int maHoiThoai; 
    private int maNguoiGui; 
    private String noiDung;
    private Date thoiGianGui;
    private String trangThai;
	public TinNhan() {
		super();
		// TODO Auto-generated constructor stub
	}
	public TinNhan(int maTinNhan, int maHoiThoai, int maNguoiGui, String noiDung, Date thoiGianGui, String trangThai) {
		super();
		this.maTinNhan = maTinNhan;
		this.maHoiThoai = maHoiThoai;
		this.maNguoiGui = maNguoiGui;
		this.noiDung = noiDung;
		this.thoiGianGui = thoiGianGui;
		this.trangThai = trangThai;
	}
	public int getMaTinNhan() {
		return maTinNhan;
	}
	public void setMaTinNhan(int maTinNhan) {
		this.maTinNhan = maTinNhan;
	}
	public int getMaHoiThoai() {
		return maHoiThoai;
	}
	public void setMaHoiThoai(int maHoiThoai) {
		this.maHoiThoai = maHoiThoai;
	}
	public int getMaNguoiGui() {
		return maNguoiGui;
	}
	public void setMaNguoiGui(int maNguoiGui) {
		this.maNguoiGui = maNguoiGui;
	}
	public String getNoiDung() {
		return noiDung;
	}
	public void setNoiDung(String noiDung) {
		this.noiDung = noiDung;
	}
	public Date getThoiGianGui() {
		return thoiGianGui;
	}
	public void setThoiGianGui(Date thoiGianGui) {
		this.thoiGianGui = thoiGianGui;
	}
	public String getTrangThai() {
		return trangThai;
	}
	public void setTrangThai(String trangThai) {
		this.trangThai = trangThai;
	}
    
}
