<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="modal.NguoiDung" %> 

<% 
    // Logic lấy Avatar dùng chung
    NguoiDung userCommon = (NguoiDung) session.getAttribute("acc");
    String avatarUrlCommon = "https://ui-avatars.com/api/?name=" + (userCommon != null ? userCommon.getHoTen() : "Admin") + "&background=0d6efd&color=fff";
%>

<style>
    /* Font chữ */
    @import url('https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700&display=swap');
    
    body { 
        background-color: #f0f2f5; 
        font-family: 'Inter', sans-serif; 
        overflow-x: hidden; 
    }
    
    /* 1. Navbar (Header) */
    .navbar { 
        z-index: 1040; 
        height: 60px; 
        background-color: #fff;
        box-shadow: 0 1px 2px 0 rgba(0, 0, 0, 0.05);
    }
    
    .navbar-brand { 
        font-weight: 700; 
        color: #0d6efd !important; 
        font-size: 1.25rem;
    }
    
    .avatar-header { 
        width: 35px; 
        height: 35px; 
        border-radius: 50%; 
        object-fit: cover; 
        border: 1px solid #dee2e6;
        cursor: pointer;
    }

    /* 2. Sidebar Fixed (Cột trái) */
    .sidebar { 
        position: fixed; 
        top: 60px; /* Nằm ngay dưới Navbar */
        bottom: 0; 
        left: 0; 
        z-index: 1000; 
        padding: 0; 
        border-right: 1px solid #dee2e6; 
        background-color: #fff; 
        overflow-y: auto; 
        width: 240px; 
    }
    
    /* Nav Links trong Sidebar */
    .nav-link { 
        color: #4b5563; /* Màu xám đậm */
        font-weight: 500; 
        padding: 12px 20px; 
        display: flex; 
        align-items: center; 
        transition: all 0.2s;
        margin: 4px 8px;
        border-radius: 6px;
    }
    
    .nav-link:hover { 
        background-color: #f3f4f6; 
        color: #0d6efd; 
    }
    
    /* Trạng thái Active */
    .nav-link.active { 
        color: #0d6efd; 
        background-color: #e7f1ff; 
        font-weight: 600; 
    }
    
    .nav-link i { 
        font-size: 1.25rem; 
        margin-right: 12px; 
        width: 24px; 
        text-align: center; 
    }
    
    /* 3. Main Content Wrapper (Đẩy nội dung sang phải) */
    /* Các trang Admin khác khi include file này phải đặt nội dung trong class này */
    .main-content-wrapper {
        margin-top: 60px;      /* Né Header */
        margin-left: 240px;    /* Né Sidebar */
        padding: 24px;
        min-height: 100vh;
    }
    
    /* Responsive cho Mobile */
    @media (max-width: 768px) {
        .sidebar { display: none; } /* Ẩn sidebar trên mobile (cần thêm nút toggle nếu muốn hiện) */
        .main-content-wrapper { margin-left: 0; }
    }
</style>

<nav class="navbar navbar-expand-lg fixed-top px-3 border-bottom">
    <div class="container-fluid">
        <a class="navbar-brand d-flex align-items-center" href="AdminDashboardController">
            <i class="bi bi-shield-lock-fill me-2"></i> Admin Panel
        </a>

        <div class="ms-auto d-flex align-items-center">
            <a href="#" class="text-secondary me-3 position-relative">
                <i class="bi bi-bell" style="font-size: 1.2rem;"></i>
                <span class="position-absolute top-0 start-100 translate-middle p-1 bg-danger border border-light rounded-circle"></span>
            </a>

            <div class="vr me-3 d-none d-md-block"></div>

            <div class="dropdown">
                <div class="d-flex align-items-center" data-bs-toggle="dropdown" style="cursor: pointer;">
                    <div class="text-end me-2 d-none d-md-block line-height-sm">
                        <div class="fw-bold text-dark small">${sessionScope.acc.hoTen}</div>
                        <div class="text-muted" style="font-size: 0.7rem;">Administrator</div>
                    </div>
                    <img src="<%= avatarUrlCommon %>" class="avatar-header">
                </div>
                
                <ul class="dropdown-menu dropdown-menu-end shadow border-0 mt-2">
                    <li><h6 class="dropdown-header">Tài khoản Admin</h6></li>
                    <li><a class="dropdown-item" href="#"><i class="bi bi-person-gear me-2"></i> Hồ sơ cá nhân</a></li>
                    <li><hr class="dropdown-divider"></li>
                    <li><a class="dropdown-item text-danger" href="DangXuatController"><i class="bi bi-box-arrow-right me-2"></i> Đăng xuất</a></li>
                </ul>
            </div>
        </div>
    </div>
</nav>

<nav class="sidebar">
    <div class="position-sticky pt-3">
        <ul class="nav flex-column">
            <li class="nav-item">
                <a class="nav-link ${param.active == 'dashboard' ? 'active' : ''}" href="AdminTongQuanController">
                    <i class="bi bi-speedometer2"></i> Tổng quan
                </a>
            </li>
            
            <li class="nav-item">
                <a class="nav-link ${param.active == 'clb' ? 'active' : ''}" href="AdminQuanLyCLBController">
                    <i class="bi bi-people-fill"></i> Quản lý CLB
                </a>
            </li>

            <li class="nav-item">
                <a class="nav-link ${param.active == 'user' ? 'active' : ''}" href="AdminQuanLyUserController">
                    <i class="bi bi-person-badge"></i> Quản lý User
                </a>
            </li>

           
        </ul>

        <h6 class="sidebar-heading px-3 mt-4 mb-2 text-muted text-uppercase small" style="font-size: 0.75rem; font-weight: 700; letter-spacing: 0.5px;">
            Hệ thống
        </h6>
        
        <ul class="nav flex-column">
            
            <li class="nav-item">
                <a class="nav-link text-danger" href="DangXuatController">
                    <i class="bi bi-box-arrow-right"></i> Đăng xuất
                </a>
            </li>
        </ul>
    </div>
</nav>