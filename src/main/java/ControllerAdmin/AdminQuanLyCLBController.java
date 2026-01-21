package ControllerAdmin;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bo.CauLacBoBo;
import modal.CauLacBo;
import modal.NguoiDung;

@WebServlet("/AdminQuanLyCLBController")
public class AdminQuanLyCLBController extends HttpServlet {
    private static final long serialVersionUID = 1L;
       
    public AdminQuanLyCLBController() {
        super();
    }

    // ================================================================
    // doGet: Xử lý hiển thị danh sách, Tìm kiếm, Khóa, Mở khóa, Duyệt
    // ================================================================
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Cấu hình tiếng Việt
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        
        // 1. Kiểm tra đăng nhập (Bỏ chú thích khi chạy thực tế)
        /*
        HttpSession session = request.getSession();
        NguoiDung user = (NguoiDung) session.getAttribute("acc");
        if (user == null || !"Admin".equals(user.getVaiTro())) { 
            response.sendRedirect("login"); 
            return;
        }
        */

        CauLacBoBo bo = new CauLacBoBo();
        
        // Lấy các tham số hành động
        String action = request.getParameter("action");
        String idStr = request.getParameter("id");
        
        // Lấy từ khóa tìm kiếm
        String key = request.getParameter("txtSearch");

        // 2. XỬ LÝ CÁC HÀNH ĐỘNG (Nếu có action và id)
        if (action != null && idStr != null) {
            try {
                int maCLB = Integer.parseInt(idStr);
                
                if (action.equals("khoa")) {
                    bo.khoaCLB(maCLB);
                    System.out.println("Admin: Đã khóa CLB " + maCLB);
                    
                } else if (action.equals("mokhoa")) {
                    bo.moKhoaCLB(maCLB);
                    System.out.println("Admin: Đã mở khóa CLB " + maCLB);
                    
                } else if (action.equals("duyet")) {
                    // Gọi hàm duyệt hoặc mở khóa tùy vào logic database của bạn
                    bo.moKhoaCLB(maCLB); 
                    System.out.println("Admin: Đã duyệt CLB " + maCLB);
                }

                // Sau khi thực hiện hành động, quay lại trang danh sách để tránh lặp lệnh khi F5
                response.sendRedirect("AdminQuanLyCLBController");
                return;

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        // 3. LẤY DANH SÁCH HIỂN THỊ (Xử lý tìm kiếm tại đây)
        ArrayList<CauLacBo> dsCLB;
        
        if (key != null && !key.trim().isEmpty()) {
            // Nếu người dùng có nhập từ khóa tìm kiếm
            dsCLB = bo.timKiemCLB(key.trim());
        } else {
            // Nếu không có tìm kiếm, lấy toàn bộ danh sách
            dsCLB = bo.getDanhSachCLB(); 
        }

        // 4. Đẩy dữ liệu sang JSP
        request.setAttribute("dsCLB", dsCLB);
        request.getRequestDispatcher("AD_QuanLyCLB.jsp").forward(request, response);
    }

    // ================================================================
    // doPost: Xử lý Thêm mới và Sửa (Gửi từ Form Modal)
    // ================================================================
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        
        CauLacBoBo bo = new CauLacBoBo();
        String action = request.getParameter("action"); 

        try {
            if ("add".equals(action)) {
                // Xử lý thêm mới
                String tenCLB = request.getParameter("tenCLB");
                String moTa = request.getParameter("moTa");
                
                int maChuNhiem = 0;
                try {
                    maChuNhiem = Integer.parseInt(request.getParameter("maChuNhiem"));
                } catch (Exception e) { maChuNhiem = 0; } 

                bo.themCLB(tenCLB, maChuNhiem, moTa);
                System.out.println("Admin: Đã thêm CLB mới: " + tenCLB);

            } else if ("edit".equals(action)) {
                // Xử lý chỉnh sửa
                int maCLB = Integer.parseInt(request.getParameter("maCLB"));
                String tenCLB = request.getParameter("tenCLB");
                String moTa = request.getParameter("moTa");
                int maChuNhiem = Integer.parseInt(request.getParameter("maChuNhiem"));

                bo.suaCLB(maCLB, tenCLB, maChuNhiem, moTa);
                System.out.println("Admin: Đã sửa CLB ID: " + maCLB);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Quay về trang danh sách
        response.sendRedirect("AdminQuanLyCLBController");
    }
}