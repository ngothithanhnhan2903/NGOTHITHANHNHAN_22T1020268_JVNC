package ControllerAdmin;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bo.NguoiDungBo;

/**
 * Servlet implementation class AdminThemNguoiDungController
 */
@WebServlet("/AdminThemNguoiDungController")
public class AdminThemNguoiDungController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AdminThemNguoiDungController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// Nếu ai đó cố tình truy cập link này bằng GET, đẩy họ về trang quản lý
        response.sendRedirect("AdminQuanLyUserController");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
request.setCharacterEncoding("UTF-8");
		
		try {
			// Lấy dữ liệu từ Form Modal
			String user = request.getParameter("txtUser");
			String pass = request.getParameter("txtPass");
			String hoTen = request.getParameter("txtHoTen");
			String email = request.getParameter("txtEmail");
			String sdt = request.getParameter("txtSDT");
			String vaiTro = request.getParameter("slVaiTro");
			
			NguoiDungBo bo = new NguoiDungBo();
			
			// Gọi hàm thêm mới
			boolean kq = bo.themNguoiDungByAdmin(user, pass, hoTen, email, sdt, vaiTro);
			
			if (kq) {
				// Thêm thành công -> Quay về trang danh sách
				// Có thể thêm tham số ?msg=success để hiện thông báo
				response.sendRedirect("AdminThemNguoiDungController?msg=addSuccess");
			} else {
				// Thất bại (do trùng tên đăng nhập hoặc lỗi DB)
				// Quay về và báo lỗi (đơn giản nhất là dùng tham số URL)
				response.sendRedirect("AdminThemNguoiDungController?msg=addError");
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}


