<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="modal.NguoiDung" %> 

<% 
    // Logic lấy Avatar dùng chung cho mọi trang include file này
    NguoiDung userCommon = (NguoiDung) session.getAttribute("acc");
    String avatarUrlCommon = "https://ui-avatars.com/api/?name=" + (userCommon != null ? userCommon.getHoTen() : "User") + "&background=random";
%>

<style>
    body { background-color: #f0f2f5; font-family: 'Inter', sans-serif; overflow-x: hidden; }
    
    /* Navbar */
    .navbar { z-index: 1040; height: 60px; }
    .navbar-brand { font-weight: 700; color: #0d6efd !important; }
    .avatar-header { width: 35px; height: 35px; border-radius: 50%; object-fit: cover; border: 1px solid #dee2e6; }

    /* Sidebar Fixed */
    .sidebar { position: fixed; top: 60px; bottom: 0; left: 0; z-index: 1000; padding: 0; border-right: 1px solid #dee2e6; background-color: #fff; overflow-y: auto; width: 240px; }
    
    /* Nav Links */
    .nav-link { color: #333; font-weight: 500; padding: 12px 20px; display: flex; align-items: center; }
    .nav-link:hover { background-color: #f2f2f2; color: #0d6efd; }
    .nav-link.active { color: #0d6efd; background-color: #e7f1ff; font-weight: 600; border-left: 4px solid #0d6efd; }
    .nav-link i { font-size: 1.25rem; margin-right: 12px; width: 24px; text-align: center; }
    
    /* Class giúp đẩy nội dung chính sang phải để không bị Sidebar che */
    .main-content-wrapper {
        margin-top: 60px;      /* Né Header */
        margin-left: 240px;    /* Né Sidebar (bằng width của sidebar) */
        padding: 24px;
        min-height: 100vh;
    }
    
    @media (max-width: 768px) {
        .sidebar { display: none; } 
        .main-content-wrapper { margin-left: 0; }
    }
</style>

<nav class="navbar navbar-expand-lg navbar-light bg-white border-bottom fixed-top px-3">
    <div class="container-fluid">
        <a class="navbar-brand d-flex align-items-center" href="TrangChuDaDangNhapController">
            <i class="bi bi-book-half me-2"></i> Clubs Manager
        </a>
        <div class="ms-auto d-flex align-items-center">
            <span class="d-none d-md-block me-3 text-muted small">Quản lý: <strong>${myClub.tenCLB}</strong></span>
            <div class="dropdown">
                <img src="<%= avatarUrlCommon %>" class="avatar-header" data-bs-toggle="dropdown">
                <ul class="dropdown-menu dropdown-menu-end shadow border-0 mt-2">
                    <li><h6 class="dropdown-header">Xin chào, ${sessionScope.acc.hoTen}</h6></li>
                    <li><a class="dropdown-item" href="TrangChuDaDangNhapController"><i class="bi bi-house me-2"></i> Về trang chủ</a></li>
                    <li><hr class="dropdown-divider"></li>
                    <li><a class="dropdown-item text-danger" href="DangXuatController"><i class="bi bi-box-arrow-right me-2"></i> Đăng xuất</a></li>
                </ul>
            </div>
        </div>
    </div>
</nav>

<nav class="sidebar shaadow-sm">
    <div class="position-sticky pt-3">
        <ul class="nav flex-column">
           <li class="nav-item">
                <a class="nav-link ${param.active == 'tongquan' ? 'active' : ''}" href="QuanLyCLBController">
                    <i class="bi bi-grid-1x2"></i> Tổng quan
                </a>
            </li>
            
             <li class="nav-item">
                <a class="nav-link ${param.active == 'thongtin' ? 'active' : ''}" href="ThongtinCLBController">
                    <i class="bi bi-info-circle"></i> Thông tin CLB
                </a>
            </li> 

            <li class="nav-item">
                <a class="nav-link ${param.active == 'thanhvien' ? 'active' : ''}" href="QuanLyThanhVienController?id=${myClub.maCLB}">
                    <i class="bi bi-people"></i> Duyệt thành viên
                    <c:if test="${soLuongTVCho > 0}">
                        <span class="badge bg-danger rounded-pill badge-notify ms-auto">${soLuongTVCho}</span>
                    </c:if>
                </a>
            </li>

            <!--  <li class="nav-item">
                <a class="nav-link ${param.active == 'baiviet' ? 'active' : ''}" href="QuanLyBaiVietController?id=${myClub.maCLB}">
                    <i class="bi bi-file-earmark-richtext"></i> Duyệt bài viết
                    <c:if test="${soLuongBaiCho > 0}">
                        <span class="badge bg-warning text-dark rounded-pill badge-notify ms-auto">${soLuongBaiCho}</span>
                    </c:if>
                </a>
            </li>-->

            <li class="nav-item">
                <a class="nav-link ${param.active == 'sukien' ? 'active' : ''}" href="QuanLySuKienController">
                    <i class="bi bi-calendar-check"></i> Quản lý sự kiện
                </a>
            </li>

            <li class="nav-item mt-4">
                <h6 class="sidebar-heading px-3 mt-4 mb-1 text-muted text-uppercase small" style="font-size: 0.75rem; font-weight: 700;">
                    Hệ thống
                </h6>
                <a class="nav-link text-danger" href="TrangChuDaDangNhapController">
                    <i class="bi bi-box-arrow-left"></i> Thoát quản lý
                </a>
            </li>
        </ul>
    </div>
</nav>