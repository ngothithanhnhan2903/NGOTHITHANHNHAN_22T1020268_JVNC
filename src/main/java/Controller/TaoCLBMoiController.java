package Controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bo.CauLacBoBo;
import dao.CauLacBoDao; // SỬA: Dùng DAO của Câu lạc bộ, không dùng DangKyCLBBo
import modal.NguoiDung;

@WebServlet("/TaoCLBMoiController")
public class TaoCLBMoiController extends HttpServlet {
    private static final long serialVersionUID = 1L;
       
    public TaoCLBMoiController() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        NguoiDung user = (NguoiDung) session.getAttribute("acc");

        // 1. Check đăng nhập
        if (user == null) {
            response.sendRedirect("dangnhap.jsp");
            return;
        }

        // 2. Check quy tắc "1 người 1 CLB"
        // Gọi DAO để kiểm tra xem user này có đang làm chủ nhiệm CLB nào không
        CauLacBoBo bo = new CauLacBoBo();
        boolean daLamChuNhiem = bo.kiemTraUserLaChuNhiem(user.getMaNguoiDung());

        if (daLamChuNhiem) {
            // Nếu đã làm chủ nhiệm rồi thì không cho tạo thêm
            request.setAttribute("errorMsg", "Bạn đã là chủ nhiệm của một CLB. Mỗi người chỉ được quản lý 1 CLB.");
            // Chuyển về trang nào đó để báo lỗi (ví dụ trang cá nhân hoặc trang báo lỗi)
            request.getRequestDispatcher("dang_ky_clb.jsp").forward(request, response);
        } else {
            // Nếu chưa, cho phép vào trang điền đơn
            request.getRequestDispatcher("dang_ky_clb.jsp").forward(request, response);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        
        HttpSession session = request.getSession();
        NguoiDung user = (NguoiDung) session.getAttribute("acc");

        // Check lại session cho chắc
        if (user == null) {
            response.sendRedirect("dangnhap.jsp");
            return;
        }

        // Lấy dữ liệu từ Form
        String tenCLB = request.getParameter("tenCLB");
        String moTa = request.getParameter("moTa");
        String loaiCLB = request.getParameter("loaiCLB"); 
        String lyDo = request.getParameter("lyDo"); 

        // Gọi DAO để tạo yêu cầu
        CauLacBoBo bo = new CauLacBoBo();
        
        // Hàm này Insert vào bảng CAULACBO với trạng thái 'ChoDuyet'
        boolean kq = bo.taoYeuCauThanhLapCLB(user.getMaNguoiDung(), tenCLB, moTa, loaiCLB, lyDo);

        if (kq) {
            // Thành công -> Về trang chủ báo tin vui
            response.sendRedirect("TrangChuDaDangNhapController?msg=GuiYeuCauThanhCong");
        } else {
            // Thất bại -> Ở lại trang cũ và báo lỗi
            request.setAttribute("errorMsg", "Có lỗi xảy ra trong quá trình gửi yêu cầu. Vui lòng thử lại.");
            // Giữ lại các thông tin đã nhập để người dùng đỡ phải gõ lại
            request.setAttribute("tenCLB", tenCLB);
            request.setAttribute("moTa", moTa);
            request.setAttribute("lyDo", lyDo);
            
            request.getRequestDispatcher("dang_ky_clb.jsp").forward(request, response);
        }
    }
}