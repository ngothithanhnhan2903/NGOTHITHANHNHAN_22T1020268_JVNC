package Controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class DangXuatController
 */
@WebServlet("/DangXuatController")
public class DangXuatController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DangXuatController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1. Lấy session hiện tại
        // Tham số false nghĩa là: Nếu chưa có session thì đừng tạo mới (vì đang muốn xóa mà)
        HttpSession session = request.getSession(false);

        // 2. Nếu session tồn tại thì XÓA nó đi
        if (session != null) {
            session.invalidate(); // Đây là lệnh hủy toàn bộ dữ liệu trong session (acc, cart,...)
            // Hoặc nếu chỉ muốn xóa thông tin đăng nhập: session.removeAttribute("acc");
        }

        // 3. Chuyển hướng về trang đăng nhập hoặc trang chủ
        response.sendRedirect("trangchu.jsp");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
