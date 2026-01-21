<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

<style>
.navbar {
        padding-top: 0.8rem;
        padding-bottom: 0.8rem;
        font-family: 'Segoe UI', sans-serif;
    }
    .navbar-brand {
        font-weight: 700;
        font-size: 1.25rem;
    }
    .nav-link {
        font-weight: 500;
        color: #333 !important;
        transition: color 0.2s;
    }
    .nav-link:hover {
        color: #0d6efd !important;
    }

    /* Style cho Avatar */
    .avatar-btn {
        border-radius: 50%;
        object-fit: cover;
        border: 2px solid #f1f1f1;
        box-shadow: 0 0 4px rgba(0,0,0,0.1);
        transition: transform 0.2s ease, box-shadow 0.2s ease;
    }
    .avatar-btn:hover {
        transform: scale(1.05);
        box-shadow: 0 0 8px rgba(0,0,0,0.15);
    }

    /* Dropdown Menu */
    .dropdown-menu-custom {
        width: 280px;
        overflow: hidden;
        border-radius: 1rem !important;
        border: none;
        box-shadow: 0 0.5rem 1rem rgba(0, 0, 0, 0.15) !important;
    }
    .dropdown-item {
        transition: background-color 0.2s;
    }
    .dropdown-item:active {
        background-color: #f8f9fa;
        color: inherit;
    }
    
    .btn-login-custom {
        background-color: #e7f1ff;
        color: #000;
        font-weight: 600;
        padding: 0.5rem 1.5rem;
        border: 1px solid #cce5ff;
        border-radius: 20px;
    }
    .btn-login-custom:hover {
        background-color: #cce5ff;
    }
</style>

<nav class="navbar navbar-expand-lg navbar-light bg-white shadow-sm fixed-top">
    <div class="container-fluid px-4"> <a class="navbar-brand d-flex align-items-center" href="trangchudadangnhap.jsp">
            <i class="bi bi-book-half text-primary me-2 fs-3"></i>
            Clubs
        </a>
        
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#collapsibleNavbar">
            <span class="navbar-toggler-icon"></span>
        </button>
        
        <div class="collapse navbar-collapse" id="collapsibleNavbar">
            
            <ul class="navbar-nav mx-auto mb-2 mb-lg-0">
                <li class="nav-item"><a class="nav-link px-3" href="trangchu.jsp">Đại học</a></li>
                <li class="nav-item"><a class="nav-link px-3" href="#">Tra cứu điểm chuẩn</a></li>
                
                <li class="nav-item dropdown px-3">
                    <a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown">
                        Câu lạc bộ
                    </a>
                    <ul class="dropdown-menu border-0 shadow">
                        <li><a class="dropdown-item" href="CauLacBoController">Danh sách CLB</a></li>
                        <li><a class="dropdown-item" href="#">CLB của tôi</a></li>
                        <li><hr class="dropdown-divider"></li>
                        <li><a class="dropdown-item" href="#">Đăng ký CLB mới</a></li>
                    </ul>
                </li>
                
                <li class="nav-item px-3"><a class="nav-link" href="SuKienController">Sự kiện</a></li>
                <li class="nav-item px-3"><a class="nav-link" href="TrangChuDaDangNhapController">Bài viết</a></li>
            </ul>
            <div class="d-flex align-items-center gap-2 ms-auto">
            
                <a class="nav-link fw-semibold" href="dangky.jsp">Đăng ký</a>
                <a class="btn btn-login-custom" href="dangnhap.jsp">Đăng nhập</a>
    
            </div>
            
        </div>
    </div>
</nav>

<div style="height: 80px;"></div>