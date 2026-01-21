package Controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bo.NguoiDungBo;
import dao.NguoiDungDao;
import modal.NguoiDung;

/**
 * Servlet implementation class ThongTinCaNhanController
 */
@WebServlet("/ThongTinCaNhanController")
public class ThongTinCaNhanController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ThongTinCaNhanController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.getRequestDispatcher("thongtincanhan.jsp").forward(request, response);
	 	
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
	    
	    HttpSession session = request.getSession();
	    NguoiDung user = (NguoiDung) session.getAttribute("acc");
	    
	    NguoiDungBo bo = new NguoiDungBo();
	    
	    if (user != null) {
	        // 1. LẤY DỮ LIỆU TỪ JSP (Phải lấy đủ các trường)
	        String hoTenMoi = request.getParameter("txtHoTen");
	        String emailMoi = request.getParameter("txtEmail");
	        String sdtMoi = request.getParameter("txtSDT"); // Lấy SĐT
	        String truongMoi = request.getParameter("txtTruong"); // Lấy Trường
	        String chuyenNganhMoi = request.getParameter("txtChuyenNganh"); // Lấy Chuyên ngành (nếu có input)
	        
	        String ngaySinhStr = request.getParameter("txtNgaySinh");
	        java.sql.Date sqlNgaySinh = null;
	        
	        // Xử lý chuyển đổi ngày
	        if (ngaySinhStr != null && !ngaySinhStr.isEmpty()) {
	            try {
	                sqlNgaySinh = java.sql.Date.valueOf(ngaySinhStr); 
	            } catch (Exception e) { e.printStackTrace(); }
	        }
	        
	        // 2. GỌI BO ĐỂ LƯU XUỐNG SQL (Sửa lại đúng ID và thứ tự tham số)
	        // Thứ tự: ID, HoTen, Email, SDT, NgaySinh, ChuyenNganh, Truong
	        boolean result = bo.capNhatThongTin(
	            user.getMaNguoiDung(), // QUAN TRỌNG: Phải lấy ID của user hiện tại
	            hoTenMoi, 
	            emailMoi, 
	            sdtMoi, 
	            sqlNgaySinh, // Truyền biến Date đã convert, không truyền null
	            chuyenNganhMoi, 
	            truongMoi
	        );
	        
	        if (result) {
	            // 3. CẬP NHẬT LẠI SESSION (Để giao diện hiển thị ngay cái mới)
	            user.setHoTen(hoTenMoi);
	            user.setEmail(emailMoi);
	            user.setSoDienThoai(sdtMoi);
	            user.setNgaySinh(sqlNgaySinh); // Lưu ý: NguoiDung.java phải có setter nhận Date
	            user.setChuyenNganh(chuyenNganhMoi);
	            user.setTruongHoc(truongMoi);
	            
	            session.setAttribute("acc", user);
	            
	            String msg = java.net.URLEncoder.encode("Cập nhật thành công!", "UTF-8");
	            response.sendRedirect("ThongTinCaNhanController?msg=" + msg + "&type=success");
	        } else {
	        	String msg = java.net.URLEncoder.encode("Lỗi hệ thống!", "UTF-8");
	            response.sendRedirect("ThongTinCaNhanController?msg=" + msg + "&type=error");
	        }
	    } else {
	    	response.sendRedirect("dangnhap.jsp");
	    }
	}

}
