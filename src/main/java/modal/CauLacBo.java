package modal;

import java.sql.Date;

public class CauLacBo {
	private int maCLB; 
    private String tenCLB;
    private String moTa;
    private String logo; 
    private int maChuNhiem; 
    private Integer maPhanLoai; 
    private Date ngayThanhLap;
    private String trangThai;
    private String anhBia;          // Ảnh to bên phải card
    private String tenPhanLoai;     // Tên loại (Ví dụ: "Học thuật" thay vì số 1)
    private String diaDiem;         // Ví dụ: "Hồ Chí Minh"
    private int soLuongThanhVien;
	public CauLacBo() {
		super();
		// TODO Auto-generated constructor stub
	}
	public CauLacBo(int maCLB, String tenCLB, String moTa, String logo, int maChuNhiem, Integer maPhanLoai,
			Date ngayThanhLap, String trangThai, String anhBia, String tenPhanLoai, String diaDiem,
			int soLuongThanhVien) {
		super();
		this.maCLB = maCLB;
		this.tenCLB = tenCLB;
		this.moTa = moTa;
		this.logo = logo;
		this.maChuNhiem = maChuNhiem;
		this.maPhanLoai = maPhanLoai;
		this.ngayThanhLap = ngayThanhLap;
		this.trangThai = trangThai;
		this.anhBia = anhBia;
		this.tenPhanLoai = tenPhanLoai;
		this.diaDiem = diaDiem;
		this.soLuongThanhVien = soLuongThanhVien;
	}
	public int getMaCLB() {
		return maCLB;
	}
	public void setMaCLB(int maCLB) {
		this.maCLB = maCLB;
	}
	public String getTenCLB() {
		return tenCLB;
	}
	public void setTenCLB(String tenCLB) {
		this.tenCLB = tenCLB;
	}
	public String getMoTa() {
		return moTa;
	}
	public void setMoTa(String moTa) {
		this.moTa = moTa;
	}
	public String getLogo() {
		return logo;
	}
	public void setLogo(String logo) {
		this.logo = logo;
	}
	public int getMaChuNhiem() {
		return maChuNhiem;
	}
	public void setMaChuNhiem(int maChuNhiem) {
		this.maChuNhiem = maChuNhiem;
	}
	public Integer getMaPhanLoai() {
		return maPhanLoai;
	}
	public void setMaPhanLoai(Integer maPhanLoai) {
		this.maPhanLoai = maPhanLoai;
	}
	public Date getNgayThanhLap() {
		return ngayThanhLap;
	}
	public void setNgayThanhLap(Date ngayThanhLap) {
		this.ngayThanhLap = ngayThanhLap;
	}
	public String getTrangThai() {
		return trangThai;
	}
	public void setTrangThai(String trangThai) {
		this.trangThai = trangThai;
	}
	public String getAnhBia() {
		return anhBia;
	}
	public void setAnhBia(String anhBia) {
		this.anhBia = anhBia;
	}
	public String getTenPhanLoai() {
		return tenPhanLoai;
	}
	public void setTenPhanLoai(String tenPhanLoai) {
		this.tenPhanLoai = tenPhanLoai;
	}
	public String getDiaDiem() {
		return diaDiem;
	}
	public void setDiaDiem(String diaDiem) {
		this.diaDiem = diaDiem;
	}
	public int getSoLuongThanhVien() {
		return soLuongThanhVien;
	}
	public void setSoLuongThanhVien(int soLuongThanhVien) {
		this.soLuongThanhVien = soLuongThanhVien;
	}
	
}
