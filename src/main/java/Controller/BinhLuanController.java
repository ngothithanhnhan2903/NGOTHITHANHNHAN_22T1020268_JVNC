package Controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bo.BinhLuanBo;
import dao.BaiVietDao;

/**
 * Servlet implementation class BinhLuanController
 */
@WebServlet("/BinhLuanController")
public class BinhLuanController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public BinhLuanController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response); // Chuyển hết về doPost xử lý cho gọn
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1. Cài đặt Tiếng Việt
				request.setCharacterEncoding("UTF-8");
				response.setCharacterEncoding("UTF-8");

				// 2. Kiểm tra Đăng Nhập (Dùng chung cho cả Thêm/Xóa/Sửa)
				HttpSession session = request.getSession();
				Object obj = session.getAttribute("acc");
				if (obj == null) {
					response.sendRedirect("dangnhap.jsp");
					return;
				}
				
				// Lấy ID người dùng hiện tại
				modal.NguoiDung user = (modal.NguoiDung) obj;
				int maNguoiDung = user.getMaNguoiDung();

				// 3. Phân loại hành động dựa vào tham số "action"
				// action có thể là: "them", "xoa", "sua"
				String action = request.getParameter("action");
				
				// Lấy maBaiViet để lát nữa redirect về đúng chỗ (quan trọng)
				String maBaiVietStr = request.getParameter("maBaiViet");
				BinhLuanBo bo = new BinhLuanBo();
				try {
					// --- TRƯỜNG HỢP 1: THÊM BÌNH LUẬN ---
					if (action == null || action.equals("them")) {
						String noiDung = request.getParameter("noiDung");
						if (maBaiVietStr != null && noiDung != null) {
							int maBaiViet = Integer.parseInt(maBaiVietStr);
							bo.themBinhLuan(maBaiViet, maNguoiDung, noiDung);
						}
					}
					
					// --- TRƯỜNG HỢP 2: XÓA BÌNH LUẬN ---
					else if (action.equals("xoa")) {
						String idBLStr = request.getParameter("idBL");
						if (idBLStr != null) {
							int maBinhLuan = Integer.parseInt(idBLStr);
							// (Nâng cao: Nên check xem maNguoiDung có phải chủ cmt không trước khi xóa)
							bo.xoaBinhLuan(maBinhLuan);
						}
					}
					
					// --- TRƯỜNG HỢP 3: SỬA BÌNH LUẬN ---
					else if (action.equals("sua")) {
						String idBLStr = request.getParameter("idBL");
						String noiDungMoi = request.getParameter("noiDungMoi");
						if (idBLStr != null && noiDungMoi != null) {
							int maBinhLuan = Integer.parseInt(idBLStr);
							bo.suaBinhLuan(maBinhLuan, noiDungMoi);
						}
					}

				} catch (Exception e) {
	                e.printStackTrace();
	            }

	            // 4. Quay về trang chủ và cuộn tới đúng bài viết
	            if (maBaiVietStr != null && !maBaiVietStr.isEmpty()) {
	                response.sendRedirect("TrangChuDaDangNhapController#post-" + maBaiVietStr);
	            } else {
	                response.sendRedirect("TrangChuDaDangNhapController");
	            }
	    }

}
