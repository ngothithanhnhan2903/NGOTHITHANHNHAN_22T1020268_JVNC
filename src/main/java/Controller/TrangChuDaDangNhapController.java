package Controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bo.BaiVietBo;
import bo.ThanhVienBo;
import modal.BaiViet;
import modal.NguoiDung;

/**
 * Servlet implementation class TrangChuDaDangNhapController
 */
@WebServlet("/TrangChuDaDangNhapController")
public class TrangChuDaDangNhapController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TrangChuDaDangNhapController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1. Lấy thông tin người dùng từ Session
				HttpSession session = request.getSession();
				
				// Ép kiểu về NguoiDung (Class modal của bạn)
				NguoiDung user = (NguoiDung) session.getAttribute("acc");

				int maNguoiDung = 0;
				boolean choPhepDangBai = false; // Mặc định là KHÔNG cho đăng

				// 2. Kiểm tra đăng nhập và Quyền hạn
				if(user != null) {
					maNguoiDung = user.getMaNguoiDung();
					
					// --- [PHẦN MỚI BỔ SUNG] ---
					// Gọi DAO để kiểm tra xem user này có phải là Cán bộ quản lý (Chủ nhiệm/Phó CN) không
					ThanhVienBo tvBo = new ThanhVienBo();
					choPhepDangBai = tvBo.checkLaQuanLy(maNguoiDung);
				}

				// 3. Gọi BO để lấy danh sách bài viết
				BaiVietBo bo = new BaiVietBo();
				ArrayList<BaiViet> list = bo.getAllBaiViet(maNguoiDung); 
				
				// 4. Đẩy dữ liệu sang JSP
				request.setAttribute("dsBaiViet", list);
				
				// --- [PHẦN MỚI BỔ SUNG] ---
				// Gửi biến allowPost sang JSP để ẩn/hiện nút đăng bài
				request.setAttribute("allowPost", choPhepDangBai);
				
				// 5. Chuyển hướng
				RequestDispatcher rd = request.getRequestDispatcher("trangchudadangnhap.jsp");
				rd.forward(request, response);
			}
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
