package Controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bo.NguoiDungBo;
import modal.NguoiDung;

/**
 * Servlet implementation class DangNhapController
 */
@WebServlet(name = "DangNhapController", urlPatterns = {"/login"})
public class DangNhapController extends HttpServlet {
    private static final long serialVersionUID = 1L;
       
    public DangNhapController() {
        super();
    }

    /**
     * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Chuyển hướng về trang jsp đăng nhập
        request.getRequestDispatcher("dangnhap.jsp").forward(request, response);
    }

    /**
     * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Cấu hình tiếng Việt
        response.setContentType("text/html;charset=UTF-8");
        request.setCharacterEncoding("UTF-8");

        try {
            String user = request.getParameter("user");
            String pass = request.getParameter("pass");
            
            NguoiDungBo bo = new NguoiDungBo();
            NguoiDung a = bo.checkLogin(user, pass);
            
            if (a == null) {
                // Đăng nhập THẤT BẠI
                request.setAttribute("mess", "Sai tài khoản hoặc mật khẩu!");
                request.getRequestDispatcher("dangnhap.jsp").forward(request, response);
            } else {
                // Đăng nhập thành công
                HttpSession session = request.getSession();
                session.setAttribute("acc", a); 
                
                // --- KIỂM TRA QUYỀN ---
                
                // Lấy vai trò ra
                String role = a.getVaiTro(); 
                
                // So sánh với chuỗi "1"
                if (role != null && role.equals("1")) {
                    
                    // Nếu là 1 (Admin) -> Chuyển sang trang Admin
                    response.sendRedirect("AdminQuanLyCLBController"); 
                    
                }else {
                    
                    // Nếu KHÔNG PHẢI Admin (Thành viên, Quản lý CLB...) -> Chuyển sang trang chủ User
                    response.sendRedirect("TrangChuDaDangNhapController");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}