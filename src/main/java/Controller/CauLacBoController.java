package Controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bo.ThanhVienBo;
import dao.CauLacBoDao;
import modal.CauLacBo;
import modal.NguoiDung;

/**
 * Servlet implementation class CauLacBoController
 */
@WebServlet("/CauLacBoController")
public class CauLacBoController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CauLacBoController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        // 1. Lấy tham số từ form tìm kiếm (nếu mới vào trang thì các biến này sẽ là null)
        String tuKhoa = request.getParameter("txtTuKhoa");
        String khuVuc = request.getParameter("khuVuc");
        String thuocTruong = request.getParameter("thuocTruong");
        String sapXep = request.getParameter("sapXep");

        // 2. Gọi DAO tìm kiếm
        // Lưu ý: Hàm timKiemCLB trong DAO đã xử lý: nếu tham số là null thì coi như chọn tất cả.
        CauLacBoDao dao = new CauLacBoDao();
        ArrayList<CauLacBo> list = dao.timKiemCLB(tuKhoa, khuVuc, thuocTruong, sapXep);

        // 3. Logic lấy trạng thái thành viên (Tham gia/Chờ duyệt...)
        HttpSession session = request.getSession();
        NguoiDung user = (NguoiDung) session.getAttribute("acc"); // Lấy user từ session

        if (user != null) {
            // Nếu đã đăng nhập, gọi BO để lấy map trạng thái
            ThanhVienBo tvBo = new ThanhVienBo();
            HashMap<Integer, String> mapTrangThai = tvBo.getTrangThaiThamGiaCuaUser(user.getMaNguoiDung());
            
            // Gửi map này sang JSP để hiển thị đúng nút bấm
            request.setAttribute("mapTrangThai", mapTrangThai);
        }

        // 4. Lưu lại các giá trị đã tìm kiếm để hiển thị lại trên thanh tìm kiếm (UX)
        request.setAttribute("tuKhoaDaTim", tuKhoa);
        request.setAttribute("khuVucDaChon", khuVuc);
        request.setAttribute("truongDaChon", thuocTruong);
        request.setAttribute("sapXepDaChon", sapXep);

        // 5. Đẩy dữ liệu danh sách CLB và chuyển trang
        request.setAttribute("listCLB", list);
        request.getRequestDispatcher("danhsachCLB.jsp").forward(request, response);
    }
	

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
