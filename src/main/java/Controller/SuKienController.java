package Controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bo.SuKienBo;
import dao.SuKienDao;
import modal.SuKien;

/**
 * Servlet implementation class SuKienController
 */
@WebServlet("/SuKienController")
public class SuKienController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SuKienController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1. Cấu hình tiếng Việt
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        // 2. Lấy tham số từ giao diện (Form)
        String tuKhoa = request.getParameter("txtSearch");
        String loaiSK = request.getParameter("loaiSuKien");
        String khuVuc = request.getParameter("khuVuc");
        String sapXep = request.getParameter("sapXep");

        // 3. Xử lý giá trị mặc định (tránh null)
        if (tuKhoa == null) tuKhoa = "";
        
        // Nếu user chưa chọn hoặc chọn "Tất cả" thì gán là All để DAO xử lý
        if (loaiSK == null || loaiSK.isEmpty()) loaiSK = "All";
        if (khuVuc == null || khuVuc.isEmpty()) khuVuc = "All";
        if (sapXep == null || sapXep.isEmpty()) sapXep = "moiNhat";

        // 4. Gọi DAO tìm kiếm/lọc
        SuKienBo skBo = new SuKienBo();
        ArrayList<SuKien> listSuKien = skBo.timKiemSuKien(tuKhoa, loaiSK, khuVuc, sapXep);

        // 5. Đẩy dữ liệu về JSP
        request.setAttribute("dsSuKien", listSuKien); // Danh sách kết quả
        request.setAttribute("count", listSuKien.size()); // Số lượng tìm thấy (số 6 màu xanh trong ảnh)
        
        // 6. Lưu lại trạng thái bộ lọc (để giữ nguyên lựa chọn sau khi load lại trang)
        request.setAttribute("searchKey", tuKhoa);
        request.setAttribute("selectedLoai", loaiSK);
        request.setAttribute("selectedKV", khuVuc);
        request.setAttribute("selectedSort", sapXep);

        request.getRequestDispatcher("sukien.jsp").forward(request, response);
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
