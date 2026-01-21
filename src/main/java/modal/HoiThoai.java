package modal;

import java.sql.Date;

public class HoiThoai {
	private int maHoiThoai; 
    private String tenHoiThoai; 
    private String loaiHoiThoai; 
    private Date thoiGianTao;
	public HoiThoai() {
		super();
		// TODO Auto-generated constructor stub
	}
	public HoiThoai(int maHoiThoai, String tenHoiThoai, String loaiHoiThoai, Date thoiGianTao) {
		super();
		this.maHoiThoai = maHoiThoai;
		this.tenHoiThoai = tenHoiThoai;
		this.loaiHoiThoai = loaiHoiThoai;
		this.thoiGianTao = thoiGianTao;
	}
	public int getMaHoiThoai() {
		return maHoiThoai;
	}
	public void setMaHoiThoai(int maHoiThoai) {
		this.maHoiThoai = maHoiThoai;
	}
	public String getTenHoiThoai() {
		return tenHoiThoai;
	}
	public void setTenHoiThoai(String tenHoiThoai) {
		this.tenHoiThoai = tenHoiThoai;
	}
	public String getLoaiHoiThoai() {
		return loaiHoiThoai;
	}
	public void setLoaiHoiThoai(String loaiHoiThoai) {
		this.loaiHoiThoai = loaiHoiThoai;
	}
	public Date getThoiGianTao() {
		return thoiGianTao;
	}
	public void setThoiGianTao(Date thoiGianTao) {
		this.thoiGianTao = thoiGianTao;
	}
    
}
