package Controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar; // Dùng cái này xử lý ngày chuẩn hơn

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bo.BaiVietBo;
import bo.CauLacBoBo;
import bo.SuKienBo; // Cần thêm BO sự kiện
import modal.BaiViet;
import modal.CauLacBo;
import modal.NguoiDung;
import modal.SuKien;
import modal.ThanhVien;

@WebServlet("/ChiTietCauLacBoController")
public class ChiTietCauLacBoController extends HttpServlet {
    private static final long serialVersionUID = 1L;
       
    public ChiTietCauLacBoController() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        // 1. LẤY ID TỪ URL
        String idStr = request.getParameter("id");
        if (idStr == null || idStr.isEmpty()) {
            response.sendRedirect("CauLacBoController");
            return;
        }
        int maCLB = Integer.parseInt(idStr);

        // 2. LẤY USER HIỆN TẠI
        HttpSession session = request.getSession();
        NguoiDung user = (NguoiDung) session.getAttribute("acc");
        int myId = (user != null) ? user.getMaNguoiDung() : 0;

        // 3. LẤY THÔNG TIN CƠ BẢN CLB
        CauLacBoBo clbBo = new CauLacBoBo();
        CauLacBo club = clbBo.getCLBById(maCLB);

        if (club == null) {
            response.sendRedirect("CauLacBoController"); 
            return;
        }

        // 4. LẤY BAN QUẢN TRỊ (Đã có hàm này trong BO/DAO từ bước trước)
        ArrayList<ThanhVien> bqt = clbBo.getBanQuanTri(maCLB);

        // 5. [BỔ SUNG] LẤY DANH SÁCH SỰ KIỆN (MỚI)
        SuKienBo skBo = new SuKienBo();
        // Lấy tất cả hoặc chỉ lấy sự kiện sắp tới tùy bạn
        ArrayList<SuKien> dsSuKien = skBo.getDanhSachSuKien(maCLB); 

        // 6. TÍNH NĂM HOẠT ĐỘNG (Dùng Calendar cho chuẩn Java)
        int yearsActive = 1;
        if(club.getNgayThanhLap() != null) {
            Calendar cal = Calendar.getInstance();
            int currentYear = cal.get(Calendar.YEAR);
            cal.setTime(club.getNgayThanhLap());
            int foundedYear = cal.get(Calendar.YEAR);
            yearsActive = currentYear - foundedYear;
            if(yearsActive <= 0) yearsActive = 1;
        }

        // 7. LẤY BÀI VIẾT (Đã duyệt)
        BaiVietBo bvBo = new BaiVietBo();
        ArrayList<BaiViet> dsBaiViet = bvBo.getDSBaiVietDaDuyetCuaCLB(maCLB, myId);

        // 8. KIỂM TRA QUYỀN (QUAN TRỌNG CHO GIAO DIỆN)
        boolean isChuNhiem = (user != null && club.getMaChuNhiem() == myId);
        
        // [BỔ SUNG] Kiểm tra user đã là thành viên chưa (để hiện nút Đăng ký/Rời nhóm)
        // Bạn cần thêm hàm checkThanhVien(maCLB, maUser) trong CauLacBoBo
        boolean isThanhVien = false;
        if (user != null) {
             isThanhVien = clbBo.kiemTraLaThanhVien(maCLB, myId); 
        }

        // 9. ĐẨY DỮ LIỆU SANG JSP
        request.setAttribute("club", club);
        request.setAttribute("bqt", bqt);
        request.setAttribute("dsSuKien", dsSuKien); // [Mới]
        request.setAttribute("dsBaiVietCLB", dsBaiViet);
        request.setAttribute("yearsActive", yearsActive);
        
        request.setAttribute("isChuNhiem", isChuNhiem);
        request.setAttribute("isThanhVien", isThanhVien); // [Mới]

        request.getRequestDispatcher("chitietCLB.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}