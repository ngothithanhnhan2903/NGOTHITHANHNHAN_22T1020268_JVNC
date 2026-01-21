<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%-- Kiểm tra quyền Admin (Giả sử vai trò là 1 hoặc chuỗi "Admin") --%>
<c:if test="${sessionScope.acc == null || sessionScope.acc.vaiTro != 'Admin'}">
    <c:redirect url="dangnhap.jsp" />
</c:if>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Hồ sơ Quản trị viên</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" rel="stylesheet">
    <style>
        body { background: #f4f7f6; font-family: 'Segoe UI', sans-serif; }
        .modal-content { border-radius: 15px; overflow: hidden; border: none; }
        .profile-sidebar { background: #1a1d20; color: #fff; } /* Sidebar tối màu cho Admin */
        .profile-sidebar .nav-link { color: #adb5bd; padding: 12px 20px; border-radius: 8px; margin-bottom: 5px; }
        .profile-sidebar .nav-link:hover { background: #2d3238; color: #fff; }
        .profile-sidebar .nav-link.active { background: #dc3545; color: #fff !important; font-weight: 600; }
        .form-label { font-size: 0.8rem; font-weight: 700; color: #6c757d; text-transform: uppercase; }
        .admin-stat-card { background: #f8f9fa; border-radius: 10px; border-left: 4px solid #dc3545; }
    </style>
</head>
<body>
<jsp:include page="admin_sidebar.jsp"></jsp:include>

    <div class="container mt-4">
        <div class="modal-dialog modal-xl mx-auto">
            <div class="modal-content shadow-lg">
                <div class="row g-0 h-100">
                    
                    <%-- SIDEBAR DÀNH RIÊNG CHO ADMIN --%>
                    <div class="col-lg-3 profile-sidebar p-4 d-flex flex-column" style="min-height: 700px;">
                        <div class="text-center mb-4">
                            <img src="https://ui-avatars.com/api/?name=${sessionScope.acc.hoTen}&background=dc3545&color=fff&size=150" 
                                 class="rounded-circle mb-3 border border-3 border-dark shadow" width="100" height="100">
                            <h5 class="fw-bold mb-0">${sessionScope.acc.hoTen}</h5>
                            <span class="badge bg-danger mb-3">Quản trị viên</span>
                        </div>
                        
                        <div class="nav flex-column text-start w-100">
                            <small class="text-uppercase text-muted fw-bold mb-2 px-3" style="font-size: 0.7rem;">Cá nhân</small>
                            <a class="nav-link active" href="#"><i class="bi bi-person-badge me-2"></i> Thông tin cá nhân</a>
                            <a class="nav-link" href="DoiMatKhauController"><i class="bi bi-shield-lock me-2"></i> Bảo mật</a>
                            
                            <small class="text-uppercase text-muted fw-bold mt-4 mb-2 px-3" style="font-size: 0.7rem;">Quản trị hệ thống</small>
                            <a class="nav-link" href="AdminUserManagement"><i class="bi bi-people me-2"></i> Quản lý Người dùng</a>
                            <a class="nav-link" href="AdminClubManagement"><i class="bi bi-building me-2"></i> Quản lý Câu lạc bộ</a>
                            <a class="nav-link" href="AdminReportController"><i class="bi bi-flag me-2"></i> Báo cáo vi phạm</a>
                            <a class="nav-link" href="AdminSystemSettings"><i class="bi bi-gear me-2"></i> Cấu hình hệ thống</a>
                            
                            <hr class="my-3 border-secondary">
                            <a class="nav-link text-warning fw-bold" href="TrangChuController"><i class="bi bi-arrow-left me-2"></i> Thoát quản trị</a>
                        </div>
                    </div>

                    <%-- NỘI DUNG CHÍNH --%>
                    <div class="col-lg-9 p-5 bg-white">
                        <div class="d-flex justify-content-between align-items-center mb-4 border-bottom pb-3">
                            <h3 class="fw-bold text-dark m-0">Hồ sơ Admin</h3>
                            <div class="text-end">
                                <small class="text-muted d-block">ID Nhân viên: ADM-${sessionScope.acc.maNguoiDung}</small>
                                <small class="text-muted">Ngày đăng nhập: 09/01/2026</small>
                            </div>
                        </div>

                        <%-- Thống kê nhanh dành cho Admin --%>
                        <div class="row mb-5 g-3">
                            <div class="col-md-4">
                                <div class="admin-stat-card p-3 shadow-sm">
                                    <small class="text-muted">Tổng người dùng</small>
                                    <h4 class="fw-bold m-0 text-dark">${totalUsers != null ? totalUsers : '1.240'}</h4>
                                </div>
                            </div>
                            <div class="col-md-4">
                                <div class="admin-stat-card p-3 shadow-sm" style="border-left-color: #198754;">
                                    <small class="text-muted">CLB đang hoạt động</small>
                                    <h4 class="fw-bold m-0 text-dark">${totalClubs != null ? totalClubs : '45'}</h4>
                                </div>
                            </div>
                            <div class="col-md-4">
                                <div class="admin-stat-card p-3 shadow-sm" style="border-left-color: #ffc107;">
                                    <small class="text-muted">Báo cáo chờ duyệt</small>
                                    <h4 class="fw-bold m-0 text-dark">12</h4>
                                </div>
                            </div>
                        </div>

                        <form action="UpdateAdminProfileController" method="post">
                            <div class="row g-4">
                                <div class="col-md-6">
                                    <label class="form-label">Tên hiển thị Quản trị</label>
                                    <input type="text" name="txtHoTen" class="form-control" value="${sessionScope.acc.hoTen}" required>
                                </div>
                                <div class="col-md-6">
                                    <label class="form-label">Email công vụ</label>
                                    <input type="email" name="txtEmail" class="form-control" value="${sessionScope.acc.email}" required>
                                </div>

                                <div class="col-md-6">
                                    <label class="form-label">Mã định danh (Read-only)</label>
                                    <input type="text" class="form-control bg-light" value="${sessionScope.acc.tenDangNhap}" readonly>
                                </div>
                                <div class="col-md-6">
                                    <label class="form-label">Số điện thoại liên lạc</label>
                                    <input type="text" name="txtSDT" class="form-control" value="${sessionScope.acc.soDienThoai}">
                                </div>

                                <div class="col-12">
                                    <label class="form-label">Ghi chú quản trị (Nội bộ)</label>
                                    <textarea class="form-control" rows="3" placeholder="Thông tin thêm về nhiệm vụ quản trị..."></textarea>
                                </div>
                            </div>
                            
                            <div class="d-flex justify-content-end gap-2 mt-5 border-top pt-4">
                                <button type="submit" class="btn btn-danger px-5 fw-bold shadow">
                                    <i class="bi bi-shield-check me-2"></i>Cập nhật thông tin Admin
                                </button>
                            </div>
                        </form>
                    </div>
                    
                </div>
            </div>
        </div>
    </div>
</body>
</html>