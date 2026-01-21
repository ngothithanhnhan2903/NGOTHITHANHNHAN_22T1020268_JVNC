package modal;

public class PhanLoaiCLB {
	private int maPhanLoai;
    private String tenPhanLoai; 
    private String moTa;
	public PhanLoaiCLB() {
		super();
		// TODO Auto-generated constructor stub
	}
	public PhanLoaiCLB(int maPhanLoai, String tenPhanLoai, String moTa) {
		super();
		this.maPhanLoai = maPhanLoai;
		this.tenPhanLoai = tenPhanLoai;
		this.moTa = moTa;
	}
	public int getMaPhanLoai() {
		return maPhanLoai;
	}
	public void setMaPhanLoai(int maPhanLoai) {
		this.maPhanLoai = maPhanLoai;
	}
	public String getTenPhanLoai() {
		return tenPhanLoai;
	}
	public void setTenPhanLoai(String tenPhanLoai) {
		this.tenPhanLoai = tenPhanLoai;
	}
	public String getMoTa() {
		return moTa;
	}
	public void setMoTa(String moTa) {
		this.moTa = moTa;
	}
    
}
