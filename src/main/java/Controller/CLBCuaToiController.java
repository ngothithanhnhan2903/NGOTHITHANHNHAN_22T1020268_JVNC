package Controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bo.CauLacBoBo;
import bo.DangKyCLBBo;
import bo.ThanhVienBo;
import dao.CauLacBoDao;
import dao.DangKyCLBDao;
import modal.CLBCuaToi;
import modal.NguoiDung;

/**
 * Servlet implementation class CLBCuaToiController
 */
@WebServlet("/CLBCuaToiController")
public class CLBCuaToiController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CLBCuaToiController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
        NguoiDung user = (NguoiDung) session.getAttribute("acc");

        // 1. Kiểm tra đăng nhập
        if (user == null) {
            response.sendRedirect("dangnhap.jsp");
            return;
        }

        int maUser = user.getMaNguoiDung();
        
        // 1. Lấy danh sách ĐÃ DUYỆT (từ bảng THANHVIEN)
        bo.ThanhVienBo tvBo = new bo.ThanhVienBo();
        ArrayList<CLBCuaToi> listActive = tvBo.getHoatDongCuaUser(maUser);

        ArrayList<CLBCuaToi> listQuanLy = new ArrayList<>();
        ArrayList<CLBCuaToi> listThamGia = new ArrayList<>();

        for (CLBCuaToi hd : listActive) {
            String vaiTro = (hd.getVaiTro() != null) ? hd.getVaiTro() : "";
            if (vaiTro.contains("Chủ nhiệm") || vaiTro.contains("Phó")) {
                listQuanLy.add(hd);
            } else {
                listThamGia.add(hd);
            }
        }

        // 2. Lấy danh sách ĐANG CHỜ DUYỆT (từ bảng DANGKYCLB)
        DangKyCLBDao dkBo = new DangKyCLBDao();
        ArrayList<CLBCuaToi> listChoDuyet = dkBo.getDanhSachChoDuyetCuaUser(maUser);

        // 3. Đẩy ra JSP
        request.setAttribute("listQuanLy", listQuanLy);
        request.setAttribute("listThamGia", listThamGia);
        request.setAttribute("listChoDuyet", listChoDuyet);

        request.getRequestDispatcher("CLBCuaToi.jsp").forward(request, response);
    }
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
