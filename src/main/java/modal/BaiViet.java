package modal;

import java.sql.Date;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class BaiViet {
	 private int maBaiViet;
	 private String tieuDe;
	 private String noiDung;
	 private LocalDateTime ngayDang;
	 private Integer maCLB;
	 private int maNguoiDang;
	 private String trangThai;
	 private String tenCLB;
	 private ArrayList<String> danhSachAnh;
	 private int soLuongLike;
	 private boolean daLike; // true: user đã like, false: chưa like
	 private ArrayList<BinhLuan> danhSachBinhLuan = new ArrayList<>();
	 public BaiViet() {
		super();
		// TODO Auto-generated constructor stub
	 }
	 public BaiViet(int maBaiViet, String tieuDe, String noiDung, LocalDateTime ngayDang, Integer maCLB, int maNguoiDang,
			String trangThai, String tenCLB, ArrayList<String> danhSachAnh, int soLuongLike, boolean daLike,
			ArrayList<BinhLuan> danhSachBinhLuan) {
		super();
		this.maBaiViet = maBaiViet;
		this.tieuDe = tieuDe;
		this.noiDung = noiDung;
		this.ngayDang = ngayDang;
		this.maCLB = maCLB;
		this.maNguoiDang = maNguoiDang;
		this.trangThai = trangThai;
		this.tenCLB = tenCLB;
		this.danhSachAnh = danhSachAnh;
		this.soLuongLike = soLuongLike;
		this.daLike = daLike;
		this.danhSachBinhLuan = danhSachBinhLuan;
	 }
	 public int getMaBaiViet() {
		 return maBaiViet;
	 }
	 public void setMaBaiViet(int maBaiViet) {
		 this.maBaiViet = maBaiViet;
	 }
	 public String getTieuDe() {
		 return tieuDe;
	 }
	 public void setTieuDe(String tieuDe) {
		 this.tieuDe = tieuDe;
	 }
	 public String getNoiDung() {
		 return noiDung;
	 }
	 public void setNoiDung(String noiDung) {
		 this.noiDung = noiDung;
	 }
	 public LocalDateTime getNgayDang() {
		 return ngayDang;
	 }
	 public void setNgayDang(LocalDateTime ngayDang) {
		 this.ngayDang = ngayDang;
	 }
	 public Integer getMaCLB() {
		 return maCLB;
	 }
	 public void setMaCLB(Integer maCLB) {
		 this.maCLB = maCLB;
	 }
	 public int getMaNguoiDang() {
		 return maNguoiDang;
	 }
	 public void setMaNguoiDang(int maNguoiDang) {
		 this.maNguoiDang = maNguoiDang;
	 }
	 public String getTrangThai() {
		 return trangThai;
	 }
	 public void setTrangThai(String trangThai) {
		 this.trangThai = trangThai;
	 }
	 public String getTenCLB() {
		 return tenCLB;
	 }
	 public void setTenCLB(String tenCLB) {
		 this.tenCLB = tenCLB;
	 }
	 public ArrayList<String> getDanhSachAnh() {
		 return danhSachAnh;
	 }
	 public void setDanhSachAnh(ArrayList<String> danhSachAnh) {
		 this.danhSachAnh = danhSachAnh;
	 }
	 public int getSoLuongLike() {
		 return soLuongLike;
	 }
	 public void setSoLuongLike(int soLuongLike) {
		 this.soLuongLike = soLuongLike;
	 }
	 public boolean isDaLike() {
		 return daLike;
	 }
	 public void setDaLike(boolean daLike) {
		 this.daLike = daLike;
	 }
	 public ArrayList<BinhLuan> getDanhSachBinhLuan() {
		 return danhSachBinhLuan;
	 }
	 public void setDanhSachBinhLuan(ArrayList<BinhLuan> danhSachBinhLuan) {
		 this.danhSachBinhLuan = danhSachBinhLuan;
	 }
	 
}
