package ControllerAdmin;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bo.NguoiDungBo;
import modal.NguoiDung;

/**
 * Servlet implementation class AdminSuaThongTinNDController
 */
@WebServlet("/AdminSuaThongTinNDController")
public class AdminSuaThongTinNDController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AdminSuaThongTinNDController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// HIỂN THỊ FORM SỬA
				String idStr = request.getParameter("id");
				if(idStr != null) {
					NguoiDungBo bo = new NguoiDungBo();
					NguoiDung nd = bo.laythongtinnguoidungtheoID(Integer.parseInt(idStr));
					
					request.setAttribute("userEdit", nd);
					request.getRequestDispatcher("Admin_SuaUser.jsp").forward(request, response);
				} else {
					response.sendRedirect("AdminQuanLyUserController");
				}
			}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// XỬ LÝ LƯU DỮ LIỆU
				request.setCharacterEncoding("UTF-8");
				
				try {
					int maND = Integer.parseInt(request.getParameter("maNguoiDung"));
					String hoTen = request.getParameter("hoTen");
					String email = request.getParameter("email");
					String sdt = request.getParameter("sdt");
					String vaiTro = request.getParameter("vaiTro");
					
					NguoiDungBo bo = new NguoiDungBo();
					bo.suathongtinnguoidung(maND, hoTen, email, sdt, vaiTro);
					
					// Lưu xong thì quay về danh sách
					response.sendRedirect("AdminQuanLyUserController");
					
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}