package Controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bo.DangKyCLBBo; // Sử dụng Bo xử lý đơn đăng ký
import modal.NguoiDung;

@WebServlet("/DangKyThanhVienController")
public class DangKyThanhVienController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Cho phép xử lý cả GET và POST
        xuLyDangKy(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        xuLyDangKy(request, response);
    }
    
    // Hàm xử lý chung cho cả GET và POST
    private void xuLyDangKy(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        
        HttpSession session = request.getSession();
        NguoiDung user = (NguoiDung) session.getAttribute("acc");
        
        if (user == null) {
            response.sendRedirect("dangnhap.jsp");
            return;
        }

        String maCLBStr = request.getParameter("maCLB");
        String loiNhan = request.getParameter("loiNhan"); // Lấy lời nhắn từ Modal
        
        // Nếu không có lời nhắn, dùng lời nhắn mặc định
        if (loiNhan == null || loiNhan.trim().isEmpty()) {
            loiNhan = "Xin chào, mình muốn tham gia CLB!";
        }
        
        if (maCLBStr != null) {
            int maCLB = Integer.parseInt(maCLBStr);
            int maUser = user.getMaNguoiDung();
            
            DangKyCLBBo dkBo = new DangKyCLBBo();
            
            // BƯỚC 1: Kiểm tra xem đã gửi đơn chờ duyệt chưa (Tránh trùng lặp)
            if (!dkBo.kiemTraDaGuiDon(maUser, maCLB)) {
                
                // BƯỚC 2: CHỈ gọi hàm tạo đơn đăng ký vào bảng DANGKYCLB
                // Tuyệt đối KHÔNG gọi bo.dangKyThamGia (vì hàm đó chèn thẳng vào bảng THANHVIEN)
                boolean kq = dkBo.taoDonDangKy(maUser, maCLB, loiNhan);
                
                if(kq) {
                    session.setAttribute("mess", "Đã gửi đơn đăng ký thành công! Đang chờ chủ nhiệm duyệt.");
                } else {
                    session.setAttribute("error", "Có lỗi xảy ra, vui lòng thử lại.");
                }
            } else {
                session.setAttribute("mess", "Bạn đã có đơn đăng ký cho CLB này đang chờ duyệt.");
            }
// BƯỚC 3: Sau khi gửi đơn xong, chuyển về trang CLB Của Tôi, tab Đang chờ duyệt
            response.sendRedirect("CLBCuaToiController?tab=choDuyet");
            
        } else {
            response.sendRedirect("CauLacBoController");
        }
    }
}
