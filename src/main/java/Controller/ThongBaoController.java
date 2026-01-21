package Controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bo.ThongBaoBo;
import modal.NguoiDung;
import modal.ThongBao;

/**
 * Servlet implementation class ThongBaoController
 */
@WebServlet("/ThongBaoController")
public class ThongBaoController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ThongBaoController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1. Cấu hình Tiếng Việt cho phản hồi
        response.setContentType("text/html;charset=UTF-8");
        request.setCharacterEncoding("UTF-8");
        
        PrintWriter out = response.getWriter();
        
        // 2. Lấy User từ Session
        HttpSession session = request.getSession();
        NguoiDung user = (NguoiDung) session.getAttribute("acc");

        if (user == null) {
            out.println("..."); 
            return;
        }

        // --- THÊM DÒNG NÀY ĐỂ KIỂM TRA ---
        System.out.println("DEBUG CONTROLLER: Đang lấy thông báo cho User ID = " + user.getMaNguoiDung());
        //---------------------------------

        ThongBaoBo bo = new ThongBaoBo();
        ArrayList<ThongBao> list = bo.getThongBaoCuaToi(user.getMaNguoiDung());

        // 3. Gọi BO để lấy dữ liệu
        ThongBaoBo tbbo = new ThongBaoBo();
        ArrayList<ThongBao> ds = bo.getThongBaoCuaToi(user.getMaNguoiDung());
        
        // 4. Xử lý hiển thị HTML trả về cho AJAX
        if (list == null || list.isEmpty()) {
            // --- TRƯỜNG HỢP: KHÔNG CÓ THÔNG BÁO ---
            out.println("<div class='text-center p-5'>");
            out.println("<i class='bi bi-bell-slash fs-1 text-secondary opacity-50'></i>");
            out.println("<h6 class='mt-3 fw-bold text-secondary'>Thông báo trống</h6>");
            out.println("<small class='text-muted'>Hiện tại bạn chưa có thông báo nào mới.</small>");
            out.println("</div>");
        } else {
            // --- TRƯỜNG HỢP: CÓ DỮ LIỆU ---
            out.println("<div class='list-group list-group-flush'>");
            
            // Định dạng ngày giờ: Ví dụ 12/12/2025 10:30
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
            
            for (ThongBao tb : list) {
                // Logic màu sắc: Chưa xem thì nền xám nhạt (bg-light), Đã xem thì nền trắng
                String bgClass = tb.isDaXem() ? "bg-white" : "bg-light";
                
                // Logic icon chấm tròn: Chưa xem thì hiện chấm xanh
                String statusDot = tb.isDaXem() ? "" : "<span class='position-absolute top-0 start-100 translate-middle p-1 bg-primary border border-light rounded-circle'></span>";
                
                // Tiêu đề đậm nếu chưa xem
                String titleClass = tb.isDaXem() ? "text-dark" : "text-primary fw-bold";

                out.println("<a href='#' class='list-group-item list-group-item-action " + bgClass + "'>");
                out.println("    <div class='d-flex w-100 justify-content-between align-items-center mb-1'>");
                
                // Hiển thị Loại thông báo làm Tiêu đề
                out.println("        <h6 class='mb-0 " + titleClass + " position-relative'>");
                out.println("            " + convertLoaiThongBao(tb.getLoaiThongBao())); // Hàm chuyển đổi tên cho đẹp
                out.println("            " + statusDot);
                out.println("        </h6>");
                
                out.println("        <small class='text-muted' style='font-size: 11px;'>" + sdf.format(tb.getThoiGian()) + "</small>");
                out.println("    </div>");
                
                // Nội dung thông báo
                out.println("    <p class='mb-1 small text-secondary' style='line-height: 1.4;'>" + tb.getNoiDung() + "</p>");
                out.println("</a>");
            }
            out.println("</div>"); // Kết thúc list-group
            
            // Footer "Đã đọc tất cả"
            out.println("<div class='p-2 border-top text-center bg-light'>");
            out.println("    <a href='#' class='text-decoration-none small fw-bold text-primary'>Đánh dấu tất cả là đã đọc</a>");
            out.println("</div>");
        }
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}
	// Hàm phụ: Chuyển mã loại thông báo thành Tiếng Việt dễ đọc
    private String convertLoaiThongBao(String loai) {
        if (loai == null) return "Thông báo hệ thống";
        switch (loai) {
            case "BaiViet": return "Bài viết mới";
            case "YeuCau": return "Yêu cầu tham gia";
            case "SuKien": return "Sự kiện sắp tới";
            case "HeThong": return "Hệ thống";
            case "TaiChinh": return "Tài chính & Quỹ";
            case "Report": return "Báo cáo vi phạm";
            default: return loai; // Nếu không khớp thì hiện nguyên gốc
        }
    }

}
