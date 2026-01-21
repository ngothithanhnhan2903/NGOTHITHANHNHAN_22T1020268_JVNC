package modal;

import java.sql.Date;

public class CLBCuaToi extends CauLacBo {
	private int maCLB;
    private String tenCLB;
    private String vaiTro;      // Chủ nhiệm, Thành viên, Phó CN...
    private Date ngayThamGia;
    private String trangThai;
    private String anhBia;
    private String logo;
	public CLBCuaToi() {
		super();
		// TODO Auto-generated constructor stub
	}
	public CLBCuaToi(int maCLB, String tenCLB, String vaiTro, Date ngayThamGia, String trangThai, String anhBia,
			String logo) {
		super();
		this.maCLB = maCLB;
		this.tenCLB = tenCLB;
		this.vaiTro = vaiTro;
		this.ngayThamGia = ngayThamGia;
		this.trangThai = trangThai;
		this.anhBia = anhBia;
		this.logo = logo;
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
	public String getVaiTro() {
		return vaiTro;
	}
	public void setVaiTro(String vaiTro) {
		this.vaiTro = vaiTro;
	}
	public Date getNgayThamGia() {
		return ngayThamGia;
	}
	public void setNgayThamGia(Date ngayThamGia) {
		this.ngayThamGia = ngayThamGia;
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
	public String getLogo() {
		return logo;
	}
	public void setLogo(String logo) {
		this.logo = logo;
	}
    
	
    
}