package ControllerQuanLyCLB;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;

import bo.SuKienBo;
import modal.NguoiDung;
import modal.SuKien;

@WebServlet("/TaoSuKienController")
public class TaoSuKienController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Thêm hàm doGet để tránh lỗi 405 nếu ai đó gõ URL trực tiếp
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect("QuanLySuKienController");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        
        HttpSession session = request.getSession();
        NguoiDung user = (NguoiDung) session.getAttribute("acc");

        if (user == null) {
            response.sendRedirect("dangnhap.jsp");
            return;
        }

        String dirUrl = request.getServletContext().getRealPath("") + File.separator + "images";
        File dir = new File(dirUrl);
        if (!dir.exists()) dir.mkdir();

        SuKien sk = new SuKien();
        sk.setMaNguoiTao(user.getMaNguoiDung());
        sk.setTrangThai("Sắp diễn ra");

        try {
            DiskFileItemFactory factory = new DiskFileItemFactory();
            ServletFileUpload upload = new ServletFileUpload(factory);
            upload.setHeaderEncoding("UTF-8");
            
            // Kiểm tra xem form có đúng chuẩn multipart không
            if (!ServletFileUpload.isMultipartContent(request)) {
                return;
            }
            
            List<FileItem> fileItems = upload.parseRequest(request);

            for (FileItem item : fileItems) {
                if (item.isFormField()) {
                    String name = item.getFieldName();
                    String value = item.getString("UTF-8");
                    
                    switch (name) {
                        case "maCLB": 
                            if(value != null && !value.isEmpty()) 
                                sk.setMaCLB(Integer.parseInt(value)); 
                            break;
                        case "tenSuKien": sk.setTenSuKien(value); break;
                        
                        // --- SỬA LỖI Ở ĐÂY: setDiadiem (chữ d thường) ---
                        case "diaDiem": sk.setDiadiem(value); break; 
                        
                        case "moTa": sk.setMoTa(value); break;
                        case "thoiGianBatDau": 
                            if(value != null && !value.isEmpty()) {
                                // Fix lỗi định dạng ngày tháng từ HTML input
                                String tStart = value.replace("T", " ") + ":00";
                                sk.setNgayToChuc(Timestamp.valueOf(tStart));
                            }
                            break;
                    }
                } else {
                    if (item.getName() != null && !item.getName().isEmpty()) {
                        String cleanName = new File(item.getName()).getName();
                        String imgName = "Event_" + System.currentTimeMillis() + "_" + cleanName;
                        item.write(new File(dirUrl + File.separator + imgName));
                        sk.setHinhAnh(imgName);
                    }
                }
            }

            SuKienBo bo = new SuKienBo();
            bo.themSuKien(sk);
            
            // Redirect kèm ID để quay lại đúng trang CLB đó
            response.sendRedirect("QuanLySuKienController?id=" + sk.getMaCLB() + "&msg=addSuccess");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("QuanLySuKienController?error=system");
        }
    }
}