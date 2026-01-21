package ControllerQuanLyCLB;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bo.SuKienBo;

@WebServlet("/XoaSuKienController")
public class XoaSuKienController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idStr = request.getParameter("id");
        String maCLBStr = request.getParameter("maCLB");
        
        try {
            // KIỂM TRA NULL TRƯỚC KHI ÉP KIỂU SỐ
            if (idStr != null && !idStr.isEmpty()) {
                int maSuKien = Integer.parseInt(idStr);
                SuKienBo bo = new SuKienBo();
                bo.xoaSuKien(maSuKien);
            } else {
                System.out.println("Lỗi: Không tìm thấy ID sự kiện để xóa");
            }
            
            // Chuyển hướng thông minh
            if (maCLBStr != null && !maCLBStr.isEmpty()) {
                response.sendRedirect("QuanLySuKienController?id=" + maCLBStr + "&msg=deleteSuccess");
            } else {
                response.sendRedirect("QuanLySuKienController");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("QuanLySuKienController?error=deleteFailed");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}