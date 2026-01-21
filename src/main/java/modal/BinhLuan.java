package modal;


import java.sql.Date;
import java.sql.Timestamp;

public class BinhLuan {
	public BinhLuan() {
		super();
		// TODO Auto-generated constructor stub
	}
	private int maBinhLuan;       
    private String noiDung;      
    private Timestamp ngayBinhLuan;    
    private int maNguoiDung;      
    private int maBaiViet;
    private String tenNguoiBinhLuan;
	public BinhLuan(int maBinhLuan, String noiDung, Timestamp ngayBinhLuan, int maNguoiDung, int maBaiViet,
			String tenNguoiBinhLuan) {
		super();
		this.maBinhLuan = maBinhLuan;
		this.noiDung = noiDung;
		this.ngayBinhLuan = ngayBinhLuan;
		this.maNguoiDung = maNguoiDung;
		this.maBaiViet = maBaiViet;
		this.tenNguoiBinhLuan = tenNguoiBinhLuan;
	}
	public int getMaBinhLuan() {
		return maBinhLuan;
	}
	public void setMaBinhLuan(int maBinhLuan) {
		this.maBinhLuan = maBinhLuan;
	}
	public String getNoiDung() {
		return noiDung;
	}
	public void setNoiDung(String noiDung) {
		this.noiDung = noiDung;
	}
	public Timestamp getNgayBinhLuan() {
		return ngayBinhLuan;
	}
	public void setNgayBinhLuan(Timestamp ngayBinhLuan) {
		this.ngayBinhLuan = ngayBinhLuan;
	}
	public int getMaNguoiDung() {
		return maNguoiDung;
	}
	public void setMaNguoiDung(int maNguoiDung) {
		this.maNguoiDung = maNguoiDung;
	}
	public int getMaBaiViet() {
		return maBaiViet;
	}
	public void setMaBaiViet(int maBaiViet) {
		this.maBaiViet = maBaiViet;
	}
	public String getTenNguoiBinhLuan() {
		return tenNguoiBinhLuan;
	}
	public void setTenNguoiBinhLuan(String tenNguoiBinhLuan) {
		this.tenNguoiBinhLuan = tenNguoiBinhLuan;
	}
	
    
}
