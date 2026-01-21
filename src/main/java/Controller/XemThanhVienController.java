package Controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bo.ThanhVienBo;
import modal.ThanhVien;
import modal.ThanhVienCLB;

/**
 * Servlet implementation class XemThanhVienController
 */
@WebServlet("/XemThanhVienController")
public class XemThanhVienController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public XemThanhVienController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1. Lấy mã CLB từ URL (ví dụ: XemThanhVienController?maCLB=1)
        String maCLBStr = request.getParameter("maCLB");
        
        if (maCLBStr != null) {
            try {
                int maCLB = Integer.parseInt(maCLBStr);
                
                // 2. Gọi BO để lấy danh sách
                ThanhVienBo bo = new ThanhVienBo();
                ArrayList<ThanhVien> listTV = bo.getDanhSachThanhVien(maCLB);
                
                // 3. Đóng gói dữ liệu để gửi sang JSP
                request.setAttribute("listTV", listTV);
                request.setAttribute("maCLB", maCLB); // Gửi lại mã CLB để dùng nếu cần (ví dụ nút Quay lại)
                
                // 4. Chuyển hướng sang trang hiển thị
                request.getRequestDispatcher("thanhvien.jsp").forward(request, response);
                
            } catch (Exception e) {
                e.printStackTrace();
                response.sendRedirect("CauLacBoController"); // Lỗi thì về trang chủ
            }
        } else {
            response.sendRedirect("CauLacBoController");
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
