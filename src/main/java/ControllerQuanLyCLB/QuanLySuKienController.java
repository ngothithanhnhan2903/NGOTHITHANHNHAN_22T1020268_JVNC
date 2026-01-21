package ControllerQuanLyCLB;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bo.CauLacBoBo;
import bo.SuKienBo;
import modal.CauLacBo;
import modal.NguoiDung;
import modal.SuKien;

/**
 * Servlet implementation class QuanLySuKienController
 * Dùng để hiển thị danh sách sự kiện trong trang quản lý của Chủ nhiệm
 */
@WebServlet("/QuanLySuKienController")
public class QuanLySuKienController extends HttpServlet {
    private static final long serialVersionUID = 1L;
       
    public QuanLySuKienController() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession();
        NguoiDung user = (NguoiDung) session.getAttribute("acc");

        // 1. Kiểm tra đăng nhập
        if (user == null) {
            response.sendRedirect("dangnhap.jsp");
            return;
        }

        // 2. Xác định CLB cần quản lý
        CauLacBoBo clbBo = new CauLacBoBo();
        CauLacBo myClub = null;

        String idParam = request.getParameter("id");
        if (idParam != null && !idParam.isEmpty()) {
            myClub = clbBo.getCLBById(Integer.parseInt(idParam));
        } else {
            myClub = clbBo.getCLBCuaChuNhiem(user.getMaNguoiDung());
        }

        if (myClub == null) {
            request.setAttribute("errorMsg", "Bạn không có quyền quản lý sự kiện hoặc chưa là chủ nhiệm CLB nào.");
            request.getRequestDispatcher("thongbao_loi.jsp").forward(request, response);
            return;
        }

        // 3. Lấy dữ liệu 2 danh sách riêng biệt từ BO
        SuKienBo skBo = new SuKienBo();
        
        // --- QUAN TRỌNG: Gọi 2 hàm tách biệt ---
        ArrayList<SuKien> dsSapDienRa = skBo.getSuKienSapDienRa(myClub.getMaCLB());
        ArrayList<SuKien> dsDaKetThuc = skBo.getSuKienDaKetThuc(myClub.getMaCLB());

        // 4. Đẩy dữ liệu sang JSP (Phải khớp tên biến với JSP)
        request.setAttribute("myClub", myClub);          
        request.setAttribute("dsSapDienRa", dsSapDienRa); 
        request.setAttribute("dsDaKetThuc", dsDaKetThuc); 
        
        // 5. Chuyển hướng sang giao diện quản lý
        // ĐẢM BẢO TÊN FILE JSP LÀ CHÍNH XÁC (QL_sukien.jsp hay sukien.jsp?)
        // Theo code bạn gửi thì bạn đang dùng QL_sukien.jsp
        request.getRequestDispatcher("QL_sukien.jsp").forward(request, response);
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}