package Controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bo.BaiVietBo;
import dao.BaiVietDao;
import dao.LuotThichDao;
import modal.NguoiDung;

/**
 * Servlet implementation class LuotThichController
 */
@WebServlet("/LuotThichController")
public class LuotThichController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LuotThichController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1. Kiểm tra đăng nhập
		HttpSession session = request.getSession();
		Object obj = session.getAttribute("acc");
		if (obj == null) {
			response.sendRedirect("dangnhap.jsp");
			return;
		}

        try {
            // 2. Lấy User ID thật từ Session
            NguoiDung user = (NguoiDung) obj;
            int maNguoiDung = user.getMaNguoiDung();

            // 3. Lấy ID bài viết
            String maBaiVietStr = request.getParameter("maBaiViet");
            
            if (maBaiVietStr != null) {
                int maBaiViet = Integer.parseInt(maBaiVietStr);
                
                // SỬA: Gọi LuotThichDao thay vì BaiVietBo
                LuotThichDao dao = new LuotThichDao();
                
                // Logic: Kiểm tra đã like chưa? (Dùng hàm checkDaLike trong DAO mới)
                boolean daLike = dao.checkDaLike(maBaiViet, maNguoiDung);
                String status = "";

                if (daLike) {
                    // Nếu đã like -> Xóa like (UNLIKE)
                    dao.xoaLike(maBaiViet, maNguoiDung);
                    status = "UNLIKED";
                } else {
                    // Nếu chưa like -> Thêm like (LIKED)
                    dao.themLike(maBaiViet, maNguoiDung);
                    status = "LIKED";
                }
                
                // Lấy tổng số like mới nhất (Dùng hàm demSoLuotLike trong DAO mới)
                int soLuongMoi = dao.demSoLuotLike(maBaiViet);

                // 4. Trả về chuỗi đúng định dạng: "STATUS|COUNT"
                response.getWriter().print(status + "|" + soLuongMoi);
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().write("ERROR|Lỗi hệ thống");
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
