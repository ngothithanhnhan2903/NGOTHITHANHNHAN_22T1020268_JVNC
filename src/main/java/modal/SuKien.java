package modal;

import java.sql.Date;
import java.sql.Timestamp;

public class SuKien {
    private int maSuKien;  
    private String tenSuKien;
    private String moTa;
    private Timestamp ngayToChuc;
    private String diadiem;
    private int maCLB;  
    private int maNguoiTao;
    private String trangThai;
    private String hinhAnh;   

    public SuKien() {
        super();
    }

	public SuKien(int maSuKien, String tenSuKien, String moTa, Timestamp ngayToChuc, String diadiem, int maCLB,
			int maNguoiTao, String trangThai, String hinhAnh) {
		super();
		this.maSuKien = maSuKien;
		this.tenSuKien = tenSuKien;
		this.moTa = moTa;
		this.ngayToChuc = ngayToChuc;
		this.diadiem = diadiem;
		this.maCLB = maCLB;
		this.maNguoiTao = maNguoiTao;
		this.trangThai = trangThai;
		this.hinhAnh = hinhAnh;
	}

	public int getMaSuKien() {
		return maSuKien;
	}

	public void setMaSuKien(int maSuKien) {
		this.maSuKien = maSuKien;
	}

	public String getTenSuKien() {
		return tenSuKien;
	}

	public void setTenSuKien(String tenSuKien) {
		this.tenSuKien = tenSuKien;
	}

	public String getMoTa() {
		return moTa;
	}

	public void setMoTa(String moTa) {
		this.moTa = moTa;
	}

	public Timestamp getNgayToChuc() {
		return ngayToChuc;
	}

	public void setNgayToChuc(Timestamp ngayToChuc) {
		this.ngayToChuc = ngayToChuc;
	}

	public String getDiadiem() {
		return diadiem;
	}

	public void setDiadiem(String diadiem) {
		this.diadiem = diadiem;
	}

	public int getMaCLB() {
		return maCLB;
	}

	public void setMaCLB(int maCLB) {
		this.maCLB = maCLB;
	}

	public int getMaNguoiTao() {
		return maNguoiTao;
	}

	public void setMaNguoiTao(int maNguoiTao) {
		this.maNguoiTao = maNguoiTao;
	}

	public String getTrangThai() {
		return trangThai;
	}

	public void setTrangThai(String trangThai) {
		this.trangThai = trangThai;
	}

	public String getHinhAnh() {
		return hinhAnh;
	}

	public void setHinhAnh(String hinhAnh) {
		this.hinhAnh = hinhAnh;
	}

   
}