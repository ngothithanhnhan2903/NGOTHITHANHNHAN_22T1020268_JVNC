package modal;

import java.sql.Timestamp; // QUAN TRỌNG: Dùng Timestamp thay vì Date

public class ThongBao {
    private int maThongBao;
    private String noiDung;
    private Timestamp thoiGian; 
    private int maNguoiNhan;
    private String maLienKet;
    private String loaiThongBao;
    private boolean daXem;

    public ThongBao() {
        super();
    }

   
    public ThongBao(int maThongBao, String noiDung, Timestamp thoiGian, int maNguoiNhan, String maLienKet, String loaiThongBao, boolean daXem) {
        super();
        this.maThongBao = maThongBao;
        this.noiDung = noiDung;
        this.thoiGian = thoiGian;
        this.maNguoiNhan = maNguoiNhan;
        this.maLienKet = maLienKet;
        this.loaiThongBao = loaiThongBao;
        this.daXem = daXem;
    }

    // --- Getter & Setter (Nhớ sửa Date -> Timestamp hết) ---
    public int getMaThongBao() { return maThongBao; }
    public void setMaThongBao(int maThongBao) { this.maThongBao = maThongBao; }
    
    public String getNoiDung() { return noiDung; }
    public void setNoiDung(String noiDung) { this.noiDung = noiDung; }
    
    public Timestamp getThoiGian() { return thoiGian; } // Getter trả về Timestamp
    public void setThoiGian(Timestamp thoiGian) { this.thoiGian = thoiGian; } // Setter nhận Timestamp
    
    public int getMaNguoiNhan() { return maNguoiNhan; }
    public void setMaNguoiNhan(int maNguoiNhan) { this.maNguoiNhan = maNguoiNhan; }
    
    public String getMaLienKet() { return maLienKet; }
    public void setMaLienKet(String maLienKet) { this.maLienKet = maLienKet; }
    
    public String getLoaiThongBao() { return loaiThongBao; }
    public void setLoaiThongBao(String loaiThongBao) { this.loaiThongBao = loaiThongBao; }
    
    public boolean isDaXem() { return daXem; }
    public void setDaXem(boolean daXem) { this.daXem = daXem; }
}