package ControllerQuanLyCLB;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bo.BaiVietBo;
import bo.CauLacBoBo;
import bo.DangKyCLBBo;
import dao.BaiVietDao;
import dao.CauLacBoDao;
import dao.DangKyCLBDao;
import modal.BaiViet;
import modal.CauLacBo;
import modal.DangKyCLB;
import modal.NguoiDung;

/**
 * Servlet implementation class QuanLyCLBController
 */
@WebServlet("/QuanLyCLBController")
public class QuanLyCLBController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public QuanLyCLBController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
        NguoiDung user = (NguoiDung) session.getAttribute("acc");

        // 1. CHẶN NGƯỜI CHƯA ĐĂNG NHẬP (Giữ nguyên)
        if (user == null) {
            response.sendRedirect("dangnhap.jsp");
            return;
        }

        // 2. LẤY ID CLB VÀ CHECK QUYỀN (Giữ nguyên logic cũ)
        String idParam = request.getParameter("id");
        int maCLBCanQuanLy = 0;
        
        CauLacBoBo bo = new CauLacBoBo();
        CauLacBo myClub = null;

        if(idParam != null) {
            maCLBCanQuanLy = Integer.parseInt(idParam);
            myClub = bo.getCLBById(maCLBCanQuanLy);
            if(myClub == null || myClub.getMaChuNhiem() != user.getMaNguoiDung()) {
                 request.setAttribute("errorMsg", "Bạn không có quyền quản lý CLB này!");
                 request.getRequestDispatcher("thongbao_loi.jsp").forward(request, response);
                 return;
            }
        } else {
            myClub = bo.getCLBCuaChuNhiem(user.getMaNguoiDung());
            if(myClub == null) {
                 request.setAttribute("errorMsg", "Bạn chưa làm chủ nhiệm CLB nào.");
                 request.getRequestDispatcher("thongbao_loi.jsp").forward(request, response);
                 return;
            }
        }

        // 3. LẤY DỮ LIỆU
        DangKyCLBBo dkbo = new DangKyCLBBo();
        BaiVietBo bvbo = new BaiVietBo();

        // a) Lấy danh sách CHỜ DUYỆT (Để hiện thông báo số lượng)
        ArrayList<DangKyCLB> dsThanhVienCho = dkbo.getDanhSachChoDuyet(myClub.getMaCLB());
        ArrayList<BaiViet> dsBaiVietCho = bvbo.getBaiVietChoDuyet(myClub.getMaCLB());

        // --- [MỚI THÊM] b) Lấy danh sách bài viết ĐÃ ĐĂNG (Để hiện lên Newsfeed quản lý) ---
        // Gọi hàm getDSBaiVietDaDuyetCuaCLB mà chúng ta đã viết ở BaiVietBo
        ArrayList<BaiViet> dsBaiVietDaDang = bvbo.getDSBaiVietDaDuyetCuaCLB(myClub.getMaCLB(), user.getMaNguoiDung());


        // 4. ĐẨY RA JSP
        request.setAttribute("myClub", myClub);
        request.setAttribute("dsThanhVienCho", dsThanhVienCho);
        request.setAttribute("dsBaiVietCho", dsBaiVietCho);
        
        // --- [MỚI THÊM] Đẩy danh sách bài đã đăng ---
        request.setAttribute("dsBaiVietDaDang", dsBaiVietDaDang); 
        
        request.setAttribute("soLuongTVCho", dsThanhVienCho.size());
        request.setAttribute("soLuongBaiCho", dsBaiVietCho.size());

        request.getRequestDispatcher("QL_dashboard.jsp").forward(request, response);
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
