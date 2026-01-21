package modal;

import java.sql.Date;
import java.time.LocalDateTime;

public class NguoiDung {
	private int maNguoiDung;
    private String tenDangNhap;
    private String matKhau;
    private String hoTen;
    private String email;
    private String vaiTro;
    private LocalDateTime ngayTao;
    private String soDienThoai;
    private Date ngaySinh;      // Import java.sql.Date hoặc java.util.Date
    private String chuyenNganh;
    private String truongHoc;
    private int trangThai;
	public NguoiDung() {
		super();
		// TODO Auto-generated constructor stub
	}
	public NguoiDung(int maNguoiDung, String tenDangNhap, String matKhau, String hoTen, String email, String vaiTro,
			LocalDateTime ngayTao, String soDienThoai, Date ngaySinh, String chuyenNganh, String truongHoc,
			int trangThai) {
		super();
		this.maNguoiDung = maNguoiDung;
		this.tenDangNhap = tenDangNhap;
		this.matKhau = matKhau;
		this.hoTen = hoTen;
		this.email = email;
		this.vaiTro = vaiTro;
		this.ngayTao = ngayTao;
		this.soDienThoai = soDienThoai;
		this.ngaySinh = ngaySinh;
		this.chuyenNganh = chuyenNganh;
		this.truongHoc = truongHoc;
		this.trangThai = trangThai;
	}
	public int getMaNguoiDung() {
		return maNguoiDung;
	}
	public void setMaNguoiDung(int maNguoiDung) {
		this.maNguoiDung = maNguoiDung;
	}
	public String getTenDangNhap() {
		return tenDangNhap;
	}
	public void setTenDangNhap(String tenDangNhap) {
		this.tenDangNhap = tenDangNhap;
	}
	public String getMatKhau() {
		return matKhau;
	}
	public void setMatKhau(String matKhau) {
		this.matKhau = matKhau;
	}
	public String getHoTen() {
		return hoTen;
	}
	public void setHoTen(String hoTen) {
		this.hoTen = hoTen;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getVaiTro() {
		return vaiTro;
	}
	public void setVaiTro(String vaiTro) {
		this.vaiTro = vaiTro;
	}
	public LocalDateTime getNgayTao() {
		return ngayTao;
	}
	public void setNgayTao(LocalDateTime ngayTao) {
		this.ngayTao = ngayTao;
	}
	public String getSoDienThoai() {
		return soDienThoai;
	}
	public void setSoDienThoai(String soDienThoai) {
		this.soDienThoai = soDienThoai;
	}
	public Date getNgaySinh() {
		return ngaySinh;
	}
	public void setNgaySinh(Date ngaySinh) {
		this.ngaySinh = ngaySinh;
	}
	public String getChuyenNganh() {
		return chuyenNganh;
	}
	public void setChuyenNganh(String chuyenNganh) {
		this.chuyenNganh = chuyenNganh;
	}
	public String getTruongHoc() {
		return truongHoc;
	}
	public void setTruongHoc(String truongHoc) {
		this.truongHoc = truongHoc;
	}
	public int getTrangThai() {
		return trangThai;
	}
	public void setTrangThai(int trangThai) {
		this.trangThai = trangThai;
	}

	
}
