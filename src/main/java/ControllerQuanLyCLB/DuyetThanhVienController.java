package ControllerQuanLyCLB;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bo.DangKyCLBBo;
import bo.ThanhVienBo;

/**
 * Servlet implementation class DuyetThanhVienController
 */
@WebServlet("/DuyetThanhVienController")
public class DuyetThanhVienController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DuyetThanhVienController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = request.getParameter("action");
		String maCLB = request.getParameter("maCLB");
		
		DangKyCLBBo dkBo = new DangKyCLBBo();
		ThanhVienBo tvBo = new ThanhVienBo();
		
		try {
			if (action.equals("duyet")) {
				// 1. Duyệt đơn
				int idDon = Integer.parseInt(request.getParameter("idDon"));
				// Logic: Update trạng thái DANGKYCLB -> 'Đã duyệt' VÀ Insert vào THANHVIEN
				// (Bạn cần viết hàm này trong BO)
				dkBo.duyetDonThamGia(idDon); 
				
			} else if (action.equals("tuChoi")) {
				// 2. Từ chối đơn
				int idDon = Integer.parseInt(request.getParameter("idDon"));
				dkBo.tuChoiDonThamGia(idDon);
				
			} else if (action.equals("kick")) {
				// 3. Đuổi thành viên (Xóa khỏi bảng THANHVIEN)
				int idUser = Integer.parseInt(request.getParameter("idUser"));
				int idClub = Integer.parseInt(maCLB);
				tvBo.xoaThanhVien(idUser, idClub);
			}
			
			// Xử lý xong thì quay lại trang quản lý thành viên
			response.sendRedirect("QuanLyThanhVienController");
			
		} catch (Exception e) {
			e.printStackTrace();
			response.sendRedirect("thongbao_loi.jsp");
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
