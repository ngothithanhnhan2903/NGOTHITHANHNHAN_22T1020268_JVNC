package modal;

import java.sql.Date;

public class ThanhVienCLB {
	private int maNguoiDung;
    private int maCLB;
    private String vaiTro;     
    private String trangThai;  
    private Date ngayThamGia;
    private String loiNhan;   
    private String tenThanhVien; 
    private String avatar; 
    private String email;
	public ThanhVienCLB() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ThanhVienCLB(int maNguoiDung, int maCLB, String vaiTro, String trangThai, Date ngayThamGia, String loiNhan,
			String tenThanhVien, String avatar, String email) {
		super();
		this.maNguoiDung = maNguoiDung;
		this.maCLB = maCLB;
		this.vaiTro = vaiTro;
		this.trangThai = trangThai;
		this.ngayThamGia = ngayThamGia;
		this.loiNhan = loiNhan;
		this.tenThanhVien = tenThanhVien;
		this.avatar = avatar;
		this.email = email;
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
	public String getVaiTro() {
		return vaiTro;
	}
	public void setVaiTro(String vaiTro) {
		this.vaiTro = vaiTro;
	}
	public String getTrangThai() {
		return trangThai;
	}
	public void setTrangThai(String trangThai) {
		this.trangThai = trangThai;
	}
	public Date getNgayThamGia() {
		return ngayThamGia;
	}
	public void setNgayThamGia(Date ngayThamGia) {
		this.ngayThamGia = ngayThamGia;
	}
	public String getLoiNhan() {
		return loiNhan;
	}
	public void setLoiNhan(String loiNhan) {
		this.loiNhan = loiNhan;
	}
	public String getTenThanhVien() {
		return tenThanhVien;
	}
	public void setTenThanhVien(String tenThanhVien) {
		this.tenThanhVien = tenThanhVien;
	}
	public String getAvatar() {
		return avatar;
	}
	public void setAvatar(String avatar) {
		this.avatar = avatar;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
}
