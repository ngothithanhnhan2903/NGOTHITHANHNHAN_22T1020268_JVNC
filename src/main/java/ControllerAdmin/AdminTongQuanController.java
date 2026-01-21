package ControllerAdmin;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bo.CauLacBoBo;
import bo.NguoiDungBo;
import modal.CauLacBo;

/**
 * Servlet implementation class AdminTongQuanController
 */
@WebServlet("/AdminTongQuanController")
public class AdminTongQuanController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AdminTongQuanController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        // 1. Khởi tạo nghiệp vụ
        NguoiDungBo ndBo = new NguoiDungBo();
        CauLacBoBo clbBo = new CauLacBoBo();

        // 2. Lấy số liệu thống kê
        int totalUser = ndBo.demTatCaNguoiDung(); // Đảm bảo hàm này đã có trong NguoiDungBo
        int totalClub = clbBo.countAll();
        int pendingClub = clbBo.demCLBtheotrangthai("ChoDuyet");

        // 3. Danh sách CLB mới
        ArrayList<CauLacBo> top5Recent = clbBo.laytop5CLB();

        // 4. Dữ liệu biểu đồ giả lập (6 tháng gần nhất)
        String chartData = "15, 30, 25, 45, 60, 85"; 

        // 5. Đẩy dữ liệu ra Request
        request.setAttribute("totalUser", totalUser);
        request.setAttribute("totalClub", totalClub);
        request.setAttribute("pendingClub", pendingClub);
        request.setAttribute("top5Recent", top5Recent);
        request.setAttribute("chartData", chartData);

        // 6. Chuyển hướng (Đảm bảo viết đúng tên file JSP của bạn)
        request.getRequestDispatcher("AD_TongQuan.jsp").forward(request, response);
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
