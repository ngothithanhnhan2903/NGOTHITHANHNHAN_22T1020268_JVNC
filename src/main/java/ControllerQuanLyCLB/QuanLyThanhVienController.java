package ControllerQuanLyCLB;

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
import modal.CauLacBo;
import modal.DangKyCLB;
import modal.NguoiDung;
import modal.ThanhVien;
import modal.ThanhVienCLB;

/**
 * Servlet implementation class QuanLyThanhVienController
 */
@WebServlet("/QuanLyThanhVienController")
public class QuanLyThanhVienController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public QuanLyThanhVienController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        
        HttpSession session = request.getSession();
        NguoiDung user = (NguoiDung) session.getAttribute("acc");

        // 1. Check đăng nhập
        if (user == null) {
            response.sendRedirect("dangnhap.jsp");
            return;
        }

        // 2. Lấy thông tin CLB của chủ nhiệm này
        CauLacBoBo clbBo = new CauLacBoBo();
        CauLacBo myClub = clbBo.getCLBCuaChuNhiem(user.getMaNguoiDung());

        if (myClub == null) {
            request.setAttribute("errorMsg", "Bạn không có quyền quản lý thành viên CLB này.");
            request.getRequestDispatcher("thongbao_loi.jsp").forward(request, response);
            return;
        }

        // 3. Lấy dữ liệu Thành Viên
        ThanhVienBo tvBo = new ThanhVienBo();
        DangKyCLBBo dkBo = new DangKyCLBBo();
        
        // LẤY DANH SÁCH ĐÃ LÀ THÀNH VIÊN (từ bảng THANHVIEN)
        ArrayList<ThanhVien> listAll = tvBo.getDanhSachThanhVien(myClub.getMaCLB());
        
        // LẤY DANH SÁCH CHỜ DUYỆT (từ bảng DANGKYCLB)
        ArrayList<DangKyCLB> listDangKy = dkBo.getDanhSachChoDuyet(myClub.getMaCLB());
        
        // 4. Phân loại danh sách thành viên đã được duyệt
        ArrayList<ThanhVien> dsChinhThuc = new ArrayList<>();
        ArrayList<ThanhVien> dsChoDuyet = new ArrayList<>();

        for (ThanhVien tv : listAll) {
            if (tv.getTrangThai() != null && tv.getTrangThai().equals("ChoDuyet")) {
                dsChoDuyet.add(tv);
            } else {
                // Các trạng thái: DaDuyet, hoặc Vai trò Chủ nhiệm/Phó CN đều cho vào đây
                dsChinhThuc.add(tv);
            }
        }

        // 5. Đẩy sang JSP
request.setAttribute("myClub", myClub);
        
        // Gửi 2 danh sách riêng biệt
        request.setAttribute("dsThanhVien", dsChinhThuc); // Tab "Thành viên"
        request.setAttribute("dsChoDuyet", dsChoDuyet);   // Tab "Chờ duyệt" từ bảng THANHVIEN (nếu có)
        request.setAttribute("dsDangKy", listDangKy);     // Tab "Chờ duyệt" từ bảng DANGKYCLB (QUAN TRỌNG)
        
        request.getRequestDispatcher("QL_duyetthanhvien.jsp").forward(request, response);
    }
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}