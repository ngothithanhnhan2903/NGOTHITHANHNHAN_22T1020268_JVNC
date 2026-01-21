package Controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class DoiMatKhauController
 */
@WebServlet("/DoiMatKhauController")
public class DoiMatKhauController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DoiMatKhauController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("doimatkhau.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    	    request.setCharacterEncoding("UTF-8");
    	    response.setCharacterEncoding("UTF-8");
    	    
    	    HttpSession session = request.getSession();
    	    modal.NguoiDung user = (modal.NguoiDung) session.getAttribute("acc");
    	    
    	    // Nếu session hết hạn hoặc chưa đăng nhập
    	    if (user == null) {
    	        response.sendRedirect("dangnhap.jsp");
    	        return;
    	    }
    	    
    	    String passOld = request.getParameter("txtPassOld");
    	    String passNew = request.getParameter("txtPassNew");
    	    String passConfirm = request.getParameter("txtPassConfirm");

    	    // LỖI HAY GẶP: Bạn nên in ra console để debug xem giá trị thực tế là gì
    	    // System.out.println("Pass nhap: " + passOld);
    	    // System.out.println("Pass trong Session: " + user.getMatKhau());

    	    // 1. Kiểm tra mật khẩu cũ (So sánh với Session)
    	    if (!passOld.equals(user.getMatKhau())) {
    	        request.setAttribute("error", "Mật khẩu hiện tại không chính xác!");
    	        request.getRequestDispatcher("doimatkhau.jsp").forward(request, response);
    	        return;
    	    }

    	    // 2. Kiểm tra mật khẩu mới và xác nhận (Bước này bạn đang thiếu)
    	    if (passNew == null || passNew.length() < 6) {
    	        request.setAttribute("error", "Mật khẩu mới phải từ 6 ký tự trở lên!");
    	        request.getRequestDispatcher("doimatkhau.jsp").forward(request, response);
    	        return;
    	    }

    	    if (!passNew.equals(passConfirm)) {
    	        request.setAttribute("error", "Xác nhận mật khẩu mới không khớp!");
    	        request.getRequestDispatcher("doimatkhau.jsp").forward(request, response);
    	        return;
    	    }

    	    // 3. Thực hiện cập nhật vào CSDL
    	    dao.NguoiDungDao userDsao = new dao.NguoiDungDao();
    	    int result = userDsao.DoiMatKhau(user.getMaNguoiDung(), passNew);

    	    if (result > 0) {
    	        // QUAN TRỌNG: Cập nhật lại đối tượng user trong Session ngay lập tức
    	        user.setMatKhau(passNew);
    	        session.setAttribute("acc", user);
    	        request.setAttribute("message", "Chúc mừng! Bạn đã đổi mật khẩu thành công.");
    	    } else {
    	        request.setAttribute("error", "Lỗi hệ thống: Không thể cập nhật mật khẩu lúc này.");
    	    }
    	    
    	    request.getRequestDispatcher("doimatkhau.jsp").forward(request, response);
    	}}