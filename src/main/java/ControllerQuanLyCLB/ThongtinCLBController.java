package ControllerQuanLyCLB;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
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

import bo.CauLacBoBo;
import modal.CauLacBo;
import modal.NguoiDung;

@WebServlet("/ThongtinCLBController")
public class ThongtinCLBController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ThongtinCLBController() {
        super();
    }

    // --- PHẦN 1: HIỂN THỊ GIAO DIỆN ---
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        NguoiDung user = (NguoiDung) session.getAttribute("acc");

        // 1. Kiểm tra đăng nhập
        if (user == null) {
            response.sendRedirect("dangnhap.jsp");
            return;
        }

        CauLacBoBo bo = new CauLacBoBo();
        CauLacBo myClub = null;

        // 2. Lấy thông tin CLB
        String maCLBParam = request.getParameter("maCLB");
        if (maCLBParam != null) {
            myClub = bo.getCLBById(Integer.parseInt(maCLBParam));
        } else {
            myClub = bo.getCLBCuaChuNhiem(user.getMaNguoiDung());
        }

        // 3. Nếu tìm thấy CLB, đẩy dữ liệu sang JSP
        if (myClub != null) {
            request.setAttribute("myClub", myClub);
            // SỬA: Trỏ đúng về file QL_TTCLB.jsp
            request.getRequestDispatcher("/QL_TTCLB.jsp").forward(request, response);
        } else {
            request.setAttribute("errorMsg", "Bạn chưa quản lý CLB nào hoặc không tìm thấy CLB.");
            request.getRequestDispatcher("thongbao_loi.jsp").forward(request, response);
        }
    }

    // --- PHẦN 2: XỬ LÝ CẬP NHẬT (DO POST) ---
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        int maCLB = 0;
        String tenCLB = "";
        String linhVuc = "";
        String ngayThanhLapStr = "";
        String moTa = "";
        
        // Các biến mới
        String emailLienHe = "";
        String hotline = "";
        String diaChi = "";
        String tinhThanh = "";
        String linkFB = "";
        String linkTiktok = "";
        String linkYT = "";
        String linkInsta = "";
        String linkTwitter = "";
        String linkLinkedin = "";
        String linkZalo = "";

        String logoName = null;
        String biaName = null;

        String dirUrl = request.getServletContext().getRealPath("") + File.separator + "images";
        File dir = new File(dirUrl);
        if (!dir.exists()) dir.mkdir();

        try {
            if (!ServletFileUpload.isMultipartContent(request)) {
                return;
            }

            DiskFileItemFactory factory = new DiskFileItemFactory();
            ServletFileUpload upload = new ServletFileUpload(factory);
            upload.setHeaderEncoding("UTF-8");

            List<FileItem> fileItems = upload.parseRequest(request);

            for (FileItem fileItem : fileItems) {
                if (fileItem.isFormField()) {
                    String fieldName = fileItem.getFieldName();
                    String fieldValue = fileItem.getString("UTF-8");

                    switch (fieldName) {
                        case "maCLB": maCLB = Integer.parseInt(fieldValue); break;
                        case "tenCLB": tenCLB = fieldValue; break;
                        case "linhVuc": linhVuc = fieldValue; break;
                        case "ngayThanhLap": ngayThanhLapStr = fieldValue; break;
                        case "moTa": moTa = fieldValue; break;
                        case "emailLienHe": emailLienHe = fieldValue; break;
                        case "hotline": hotline = fieldValue; break;
                        case "diaChi": diaChi = fieldValue; break;
                        case "tinhThanh": tinhThanh = fieldValue; break;
                        case "linkFB": linkFB = fieldValue; break;
                        case "linkTiktok": linkTiktok = fieldValue; break;
                        case "linkYT": linkYT = fieldValue; break;
                        case "linkInsta": linkInsta = fieldValue; break;
                        case "linkTwitter": linkTwitter = fieldValue; break;
                        case "linkLinkedin": linkLinkedin = fieldValue; break;
                        case "linkZalo": linkZalo = fieldValue; break;
                    }
                } else {
                    String fieldName = fileItem.getFieldName();
                    String nameImg = fileItem.getName();
                    if (nameImg != null && !nameImg.trim().isEmpty()) {
                        String cleanName = new File(nameImg).getName();
                        String newFileName = "clb_" + System.currentTimeMillis() + "_" + cleanName;
                        String savePath = dirUrl + File.separator + newFileName;
                        fileItem.write(new File(savePath));

                        if (fieldName.equals("logoCLB")) logoName = newFileName;
                        else if (fieldName.equals("biaCLB")) biaName = newFileName;
                    }
                }
            }

            CauLacBoBo bo = new CauLacBoBo();
            // Lấy thông tin cũ để nếu không up ảnh mới thì giữ nguyên ảnh cũ
            CauLacBo clbCu = bo.getCLBById(maCLB);

            if (logoName == null) logoName = clbCu.getLogo();
            if (biaName == null) biaName = clbCu.getAnhBia();

            Date ngayThanhLap = null;
            if (ngayThanhLapStr != null && !ngayThanhLapStr.isEmpty()) {
                ngayThanhLap = Date.valueOf(ngayThanhLapStr);
            } else {
                ngayThanhLap = clbCu.getNgayThanhLap();
            }

            // Gọi hàm cập nhật trong BO
            bo.capNhatThongTinCoBan(maCLB, tenCLB, moTa, logoName, biaName, linhVuc, ngayThanhLap);
            
            // Redirect về chính Controller này để hiển thị lại dữ liệu mới
            response.sendRedirect("ThongtinCLBController?maCLB=" + maCLB);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}