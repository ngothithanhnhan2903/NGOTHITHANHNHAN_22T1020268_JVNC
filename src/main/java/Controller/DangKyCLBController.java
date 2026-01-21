//package Controller;
//
//import java.io.IOException;
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import javax.servlet.http.HttpSession;
//
//import bo.CauLacBoBo;
//import modal.CauLacBo;
//import modal.NguoiDung;
//
///**
// * Servlet implementation class DangKyCLBController
// */
//@WebServlet("/DangKyCLBController")
//public class DangKyCLBController extends HttpServlet {
//	private static final long serialVersionUID = 1L;
//       
//    /**
//     * @see HttpServlet#HttpServlet()
//     */
//    public DangKyCLBController() {
//        super();
//        // TODO Auto-generated constructor stub
//    }
//
//	/**
//	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
//	 */
//	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		// Khi người dùng truy cập link, hiện Form JSP đã có của bạn
//        request.getRequestDispatcher("dang_ky_clb.jsp").forward(request, response);
//    }
//	/**
//	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
//	 */
//    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        request.setCharacterEncoding("UTF-8");
//        response.setCharacterEncoding("UTF-8");
//        
//        HttpSession session = request.getSession();
//        NguoiDung user = (NguoiDung) session.getAttribute("acc");
//
//        // 1. Kiểm tra đăng nhập
//        if (user == null) {
//            response.sendRedirect("dangnhap.jsp");
//            return;
//        }
//
//        // 2. Lấy dữ liệu từ các thẻ <input>, <textarea>, <select> trong Form JSP
//        String tenCLB = request.getParameter("tenCLB");
//        String loaiCLB = request.getParameter("loaiCLB");
//        String moTa = request.getParameter("moTa");
//        String lyDo = request.getParameter("lyDo");
//
//        // 3. Gọi hàm DAO bạn đã viết
//        CauLacBoBo clbBo = new CauLacBoBo();
//        boolean success = clbBo.taoYeuCauThanhLapCLB(user.getMaNguoiDung(), tenCLB, moTa, loaiCLB, lyDo);
//
//        // 4. Xử lý kết quả
//        if (success) {
//            session.setAttribute("mess", "Yêu cầu thành lập CLB '" + tenCLB + "' đã được gửi tới Admin!");
//            response.sendRedirect("CLBCuaToiController?tab=quanly"); // Chuyển về trang cá nhân
//        } else {
//            request.setAttribute("errorMsg", "Gửi yêu cầu thất bại. Vui lòng thử lại!");
//            request.getRequestDispatcher("dang_ky_clb.jsp").forward(request, response);
//        }
//    }
//
//}
