package Controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bo.ThanhVienBo;

/**
 * Servlet implementation class XuLyThanhVienController
 */
@WebServlet("/XuLyThanhVienController")
public class XuLyThanhVienController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public XuLyThanhVienController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// Lấy dữ liệu từ nút bấm
				String action = request.getParameter("action"); // "duyet" hoặc "xoa"
				String maUserStr = request.getParameter("maUser");
				String maCLBStr = request.getParameter("maCLB");
				
				if (maUserStr != null && maCLBStr != null) {
					int maUser = Integer.parseInt(maUserStr);
					int maCLB = Integer.parseInt(maCLBStr);
					
					ThanhVienBo bo = new ThanhVienBo();
					
					if ("duyet".equals(action)) {
						bo.duyetThanhVien(maUser, maCLB);
					} else if ("xoa".equals(action)) {
						bo.xoaThanhVien(maUser, maCLB);
					}
					
					// Xử lý xong thì load lại trang danh sách thành viên của CLB đó
					response.sendRedirect("XemThanhVienController?maCLB=" + maCLB);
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
