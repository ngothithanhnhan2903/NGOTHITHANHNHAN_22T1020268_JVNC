package Controller;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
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

import bo.BaiVietBo;
import dao.BaiVietDao;
// import modal.TaiKhoan; // Bỏ comment dòng này khi bạn có class TaiKhoan
import modal.NguoiDung;

@WebServlet("/DangBaiController")
public class DangBaiController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public DangBaiController() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	// Chặn truy cập trực tiếp, đẩy về trang chủ
        response.sendRedirect("TrangChuDaDangNhapController");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        // 1. KIỂM TRA ĐĂNG NHẬP (QUAN TRỌNG)
        HttpSession session = request.getSession();
        NguoiDung user = (NguoiDung) session.getAttribute("acc");

        if (user == null) {
            response.sendRedirect("dangnhap.jsp");
            return; // Dừng ngay nếu chưa đăng nhập
        }

        // Lấy ID người đang đăng bài
        int maNguoiDang = user.getMaNguoiDung();

        // 2. KHỞI TẠO CÁC BIẾN HỨNG DỮ LIỆU
        String tieuDe = "";
        String noiDung = "";
        ArrayList<String> dsAnh = new ArrayList<>();
        int maCLB = 1; // HARDCODE ĐỂ TEST (Sau này lấy từ session hoặc form chọn CLB)

        // 3. CHUẨN BỊ THƯ MỤC LƯU ẢNH
        String dirUrl = request.getServletContext().getRealPath("") + File.separator + "images";
        File dir = new File(dirUrl);
        if (!dir.exists()) {
            dir.mkdir();
        }

        try {
            // Kiểm tra form có phải multipart không
            if (!ServletFileUpload.isMultipartContent(request)) {
                response.getWriter().println("Lỗi: Form không đúng định dạng multipart/form-data");
                return;
            }

            DiskFileItemFactory factory = new DiskFileItemFactory();
            ServletFileUpload upload = new ServletFileUpload(factory);
            upload.setHeaderEncoding("UTF-8"); // Xử lý tên file tiếng Việt

            List<FileItem> fileItems = upload.parseRequest(request);

            // 4. DUYỆT CÁC ITEM GỬI LÊN
            for (FileItem fileItem : fileItems) {
                if (!fileItem.isFormField()) {
                    // >>> XỬ LÝ FILE ẢNH <<<
                    String nameimg = fileItem.getName();
                    if (nameimg != null && !nameimg.trim().isEmpty()) {
                        String cleanName = new File(nameimg).getName();
                        String newNameImg = System.currentTimeMillis() + "_" + cleanName;
                        String fileImgPath = dirUrl + File.separator + newNameImg;

                        File file = new File(fileImgPath);
                        fileItem.write(file); // Lưu file xuống ổ cứng
                        
                        dsAnh.add(newNameImg); // Thêm tên ảnh vào danh sách
                    }
                } else {
                    // >>> XỬ LÝ TEXT (Tiêu đề, Nội dung) <<<
                    String fieldName = fileItem.getFieldName();
                    if (fieldName.equals("txtTieuDe")) {
                        tieuDe = fileItem.getString("UTF-8");
                    }
                    if (fieldName.equals("txtNoiDung")) {
                        noiDung = fileItem.getString("UTF-8");
                    }
                }
            }

            // 5. GỌI BO ĐỂ LƯU VÀO CSDL
            BaiVietBo bo = new BaiVietBo();
            
            // Truyền đủ tham số: maCLB, maNguoiDang, tieuDe, noiDung, dsAnh
            boolean ketQua = bo.themBaiViet(maCLB, maNguoiDang, tieuDe, noiDung, dsAnh);

            if (ketQua) {
            	response.sendRedirect("TrangChuDaDangNhapController?msg=success");
            } else {
                response.getWriter().println("<h1>Lỗi: Không thể lưu bài viết vào CSDL! Kiểm tra log Console.</h1>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Lỗi hệ thống: " + e.getMessage());
        }
        
    }
}        