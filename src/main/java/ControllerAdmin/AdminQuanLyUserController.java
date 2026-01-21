package ControllerAdmin;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bo.NguoiDungBo;
import modal.NguoiDung;

@WebServlet("/AdminQuanLyUserController")
public class AdminQuanLyUserController extends HttpServlet {
    private static final long serialVersionUID = 1L;
        
    public AdminQuanLyUserController() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 1. Cấu hình tiếng Việt
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        
        // --- KIỂM TRA ĐĂNG NHẬP (Mở lại khi chạy thực tế) ---
        /*
        HttpSession session = request.getSession();
        NguoiDung user = (NguoiDung) session.getAttribute("acc");
        if (user == null || !"Admin".equals(user.getVaiTro())) { 
            response.sendRedirect("login"); 
            return;
        }
        */

        // 2. Khởi tạo BO
        NguoiDungBo bo = new NguoiDungBo();
        
        // 3. Lấy tham số từ URL
        String action = request.getParameter("action");
        String idStr = request.getParameter("id");
        String txtSearch = request.getParameter("txtSearch"); // Lấy từ khóa tìm kiếm

        // 4. --- XỬ LÝ HÀNH ĐỘNG (KHI BẤM NÚT) ---
        if (action != null && idStr != null) {
            try {
                int maND = Integer.parseInt(idStr);
                
                if (action.equals("khoa")) {
                    bo.khoaTaiKhoan(maND);
                    System.out.println("Admin: Đã khóa user ID " + maND); 
                    
                } else if (action.equals("mokhoa")) {
                    bo.moKhoaTaiKhoan(maND);
                    System.out.println("Admin: Đã mở khóa user ID " + maND);
                    
                } else if (action.equals("resetpass")) {
                    bo.resetMatKhau(maND);
                    System.out.println("Admin: Đã reset pass user ID " + maND);
                }
                
                // Redirect để cập nhật dữ liệu và tránh lặp lại hành động khi F5
                response.sendRedirect("AdminQuanLyUserController");
                return;
                
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        // 5. --- LẤY DANH SÁCH HIỂN THỊ (CÓ TÌM KIẾM) ---
        ArrayList<NguoiDung> dsUser = null;
        
        if (txtSearch != null && !txtSearch.trim().isEmpty()) {
            // Nếu có từ khóa tìm kiếm -> Gọi hàm tìm kiếm qua BO
            dsUser = bo.timKiemNguoiDung(txtSearch.trim());
        } else {
            // Nếu không có từ khóa -> Lấy toàn bộ danh sách
            dsUser = bo.getDanhSachNguoiDung();
        }

        // 6. Đẩy dữ liệu sang JSP
        request.setAttribute("dsUser", dsUser);
        
        // Chuyển hướng sang file giao diện
        request.getRequestDispatcher("AD_QuanLyNguoiDung.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}