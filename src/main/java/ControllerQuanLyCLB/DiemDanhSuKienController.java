package ControllerQuanLyCLB;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bo.SuKienBo;

@WebServlet("/DiemDanhSuKienController")
public class DiemDanhSuKienController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String maThamGiaStr = request.getParameter("maThamGia");
        
        try {
            // KIỂM TRA NULL
            if (maThamGiaStr != null && !maThamGiaStr.isEmpty()) {
                int maThamGia = Integer.parseInt(maThamGiaStr);
                
                SuKienBo bo = new SuKienBo();
                bo.diemDanh(maThamGia);
                
                response.sendRedirect("QuanLySuKienController?msg=checkinSuccess");
            } else {
                // Nếu tham số null, không làm gì cả, chỉ quay về trang chủ
                System.out.println("Lỗi: Mã tham gia bị null");
                response.sendRedirect("QuanLySuKienController");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("QuanLySuKienController?error=checkinFailed");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}