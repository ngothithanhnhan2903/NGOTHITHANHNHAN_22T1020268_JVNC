package Utils;

import java.util.Date;

public class TimeUtils {
	public static String getThoiGianTuongDoi(Date thoiGian) {
        if (thoiGian == null) return "";
        
        long hienTai = System.currentTimeMillis();
        long thoiGianDang = thoiGian.getTime();
        long khoangCach = hienTai - thoiGianDang; // Tính bằng mili giây
        
        long giay = khoangCach / 1000;
        long phut = giay / 60;
        long gio = phut / 60;
        long ngay = gio / 24;

        if (phut < 1) return "Vừa xong";
        if (phut < 60) return phut + " phút trước";
        if (gio < 24) return gio + " giờ trước";
        if (ngay < 7) return ngay + " ngày trước";
        
        // Nếu lâu quá thì trả về ngày tháng gốc (bạn có thể format lại nếu muốn)
        return new java.text.SimpleDateFormat("dd/MM/yyyy").format(thoiGian);
    }
}
