package Controller;

import java.io.IOException;
import java.util.Random;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bo.NguoiDungBo;

/**
 * Servlet implementation class DangKyController
 */
@WebServlet("/DangKyController")
public class DangKyController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DangKyController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html;charset=UTF-8");
        request.setCharacterEncoding("UTF-8");

        // 1. LẤY DỮ LIỆU TỪ URL (hoặc FORM GET)
    
        String hoten = request.getParameter("hoten");
        String email = request.getParameter("email");
        String user = request.getParameter("user"); 
        String pass = request.getParameter("pass"); 
        String rePass = request.getParameter("repass");

        // --- QUAN TRỌNG: KIỂM TRA XEM NGƯỜI DÙNG CÓ GỬI DỮ LIỆU KHÔNG ---
        
        // Nếu 'user' là null => Nghĩa là người dùng mới bấm vào link trang đăng ký
        // Chưa nhập gì cả => Chỉ hiển thị trang JSP thôi, KHÔNG xử lý gì thêm.
        if (user == null) {
            request.getRequestDispatcher("dangky.jsp").forward(request, response);
            return; // Dừng code tại đây, không chạy xuống dưới nữa
        }

        // --- NẾU CODE CHẠY ĐẾN ĐÂY, NGHĨA LÀ ĐANG XỬ LÝ ĐĂNG KÝ ---
        
        try {
            // 2. Kiểm tra mật khẩu nhập lại
            if (!pass.equals(rePass)) {
                request.setAttribute("mess", "Mật khẩu xác nhận không khớp!");
                // Lưu lại thông tin cũ để người dùng đỡ phải nhập lại
                request.setAttribute("hoTenValue", hoten);
                request.setAttribute("emailValue", email);
                request.setAttribute("userValue", user);
                
                request.getRequestDispatcher("dangky.jsp").forward(request, response);
                return;
            }

            // 3. Gọi BO xử lý
            NguoiDungBo bo = new NguoiDungBo();
           

            if (bo.datontaiTK(user)) {
                request.setAttribute("mess", "Tên đăng nhập đã tồn tại!");
                request.getRequestDispatcher("dangky.jsp").forward(request, response);
            } else {
            	// 1. Tạo ID ngẫu nhiên (nếu cần thiết cho hàm DAO của bạn)
                // Nếu hàm taikhoandangky tự xử lý ID rồi thì dòng này có thể bỏ qua
                Random rd = new Random();
                String maNguoiDung = String.valueOf(rd.nextInt(100000));

                // 2. Gọi hàm lưu vào Database
                bo.taikhoandangky(user, pass, email, hoten); 
                
                // 3. Thông báo thành công
                request.setAttribute("mess", "Đăng ký thành công! Vui lòng đăng nhập.");
                
                // 4. Chuyển hướng về trang Đăng Nhập (kèm theo dòng thông báo ở trên)
                // Dùng forward để giữ lại được cái attribute "mess"
                request.getRequestDispatcher("dangnhap.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            // Nếu lỗi thì hiện lại trang đăng ký kèm thông báo
            request.setAttribute("mess", "Lỗi hệ thống: " + e.getMessage());
            request.getRequestDispatcher("dangky.jsp").forward(request, response);
        }
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
