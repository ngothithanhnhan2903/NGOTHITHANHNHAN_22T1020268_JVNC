<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="modal.ThanhVienCLB" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Danh sách Thành viên</title>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
    
    <style>
        body { font-family: 'Inter', sans-serif; background-color: #f8f9fa; }
        
        .card-custom {
            border: none;
            border-radius: 12px;
            box-shadow: 0 2px 12px rgba(0,0,0,0.08);
            overflow: hidden;
        }
        
        .table-custom th {
            background-color: #f1f3f5;
            color: #495057;
            font-weight: 600;
            padding: 16px;
        }
        
        .table-custom td {
            vertical-align: middle;
            padding: 16px;
            border-bottom: 1px solid #f1f3f5;
        }

        .avatar-circle {
            width: 48px; height: 48px;
            border-radius: 50%;
            object-fit: cover;
            border: 2px solid #fff;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
        }

        /* Badge trạng thái */
        .badge-status { font-size: 0.8rem; padding: 6px 12px; border-radius: 20px; font-weight: 500; }
        .status-wait { background-color: #fff3cd; color: #856404; } /* Vàng - Chờ duyệt */
        .status-ok { background-color: #d4edda; color: #155724; }   /* Xanh - Đã duyệt */

        /* Badge vai trò */
        .badge-role { font-size: 0.75rem; padding: 4px 8px; border-radius: 6px; font-weight: 600; text-transform: uppercase; }
        .role-admin { background-color: #ffe8cc; color: #fd7e14; }
        .role-member { background-color: #e7f5ff; color: #0d6efd; }
    </style>
</head>
<body>

    <jsp:include page="headerdadangnhap.jsp"></jsp:include>

    <div class="container py-4">
        
        <div class="mb-3">
            <a href="CauLacBoController" class="text-decoration-none text-muted fw-bold">
                <i class="bi bi-arrow-left me-1"></i> Quay lại Danh sách CLB
            </a>
        </div>

        <div class="row justify-content-center">
            <div class="col-lg-10">
                <div class="card card-custom bg-white">
                    
                    <div class="card-header bg-white p-4 border-bottom-0 d-flex justify-content-between align-items-center">
                        <div>
                            <h3 class="fw-bold mb-1">Thành viên Câu Lạc Bộ</h3>
                            <p class="text-muted small mb-0">Danh sách các thành viên hiện tại và yêu cầu tham gia.</p>
                        </div>
                        
                        <% 
                            ArrayList<ThanhVienCLB> list = (ArrayList<ThanhVienCLB>) request.getAttribute("listTV");
                            int count = (list != null) ? list.size() : 0;
                        %>
                        <span class="badge bg-light text-dark border px-3 py-2 rounded-pill"><%= count %> thành viên</span>
                    </div>

                    <div class="card-body p-0">
                        <div class="table-responsive">
                            <table class="table table-custom table-hover mb-0">
                                <thead>
                                    <tr>
                                        <th class="ps-4">Thành viên</th>
                                        <th>Vai trò</th>
                                        <th>Ngày tham gia</th>
                                        <th>Lời nhắn</th>
                                        <th>Trạng thái</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <%
                                        if (list != null && !list.isEmpty()) {
                                            for (ThanhVienCLB tv : list) {
                                                // Xác định trạng thái để tô màu
                                                boolean isApproved = "DaDuyet".equals(tv.getTrangThai());
                                                String statusClass = isApproved ? "status-ok" : "status-wait";
                                                String statusText = isApproved ? "Chính thức" : "Chờ duyệt";
                                                String iconStatus = isApproved ? "bi-check-circle-fill" : "bi-clock-fill";
                                    %>
                                    <tr>
                                        <td class="ps-4">
                                            <div class="d-flex align-items-center">
                                                <img src="<%= (tv.getAvatar() != null && !tv.getAvatar().isEmpty()) ? tv.getAvatar() : "https://ui-avatars.com/api/?name=" + tv.getTenThanhVien() %>" 
                                                     class="avatar-circle me-3" alt="Avatar">
                                                <div>
                                                    <div class="fw-bold text-dark"><%= tv.getTenThanhVien() %></div>
                                                    <div class="small text-muted"><%= tv.getEmail() %></div>
                                                </div>
                                            </div>
                                        </td>
                                        
                                        <td>
                                            <% if (tv.getVaiTro() != null && (tv.getVaiTro().contains("Chủ nhiệm") || tv.getVaiTro().contains("Phó"))) { %>
                                                <span class="badge-role role-admin"><i class="bi bi-star-fill me-1"></i> <%= tv.getVaiTro() %></span>
                                            <% } else { %>
                                                <span class="badge-role role-member"><%= tv.getVaiTro() %></span>
                                            <% } %>
                                        </td>

                                        <td class="text-muted small">
                                            <%= tv.getNgayThamGia() %>
                                        </td>
                                        
                                        <td class="text-muted small fst-italic text-truncate" style="max-width: 150px;" title="<%= tv.getLoiNhan() %>">
                                            "<%= tv.getLoiNhan() %>"
                                        </td>

                                        <td>
                                            <span class="badge-status <%= statusClass %>">
                                                <i class="bi <%= iconStatus %> me-1"></i> <%= statusText %>
                                            </span>
                                        </td>
                                    </tr>
                                    <% 
                                            }
                                        } else {
                                    %>
                                        <tr>
                                            <td colspan="5" class="text-center py-5">
                                                <div class="text-muted">
                                                    <i class="bi bi-people display-4 d-block mb-3 opacity-50"></i>
                                                    Chưa có thành viên nào trong danh sách.
                                                </div>
                                            </td>
                                        </tr>
                                    <% } %>
                                </tbody>
                            </table>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <script>
        // Kiểm tra URL xem có msg=registered không
        document.addEventListener("DOMContentLoaded", function() {
            const urlParams = new URLSearchParams(window.location.search);
            const msg = urlParams.get('msg');
            const maCLB = urlParams.get('maCLB');

            if (msg === 'registered') {
                // 1. Hiển thị thông báo chào mừng
                alert("🎉 Đăng ký thành công!\n\nYêu cầu của bạn đã được gửi. Vui lòng chờ Ban chủ nhiệm phê duyệt để trở thành thành viên chính thức.");
                
                // 2. Xóa chữ msg trên thanh địa chỉ để reload trang không bị hiện lại
                // Giữ lại maCLB để không bị lỗi trang
                if (maCLB) {
                    const newUrl = window.location.pathname + "?maCLB=" + maCLB;
                    window.history.replaceState({}, document.title, newUrl);
                }
            }
        });
    </script>

</body>
</html>