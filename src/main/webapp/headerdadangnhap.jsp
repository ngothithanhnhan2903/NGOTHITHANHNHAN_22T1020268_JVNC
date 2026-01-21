<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="bo.ThongBaoBo" %>
<%@ page import="modal.NguoiDung" %>

<%
    // Lấy số lượng thông báo chưa đọc
    int soLuongChuaDoc = 0;
    if(session.getAttribute("acc") != null) {
        NguoiDung user = (NguoiDung) session.getAttribute("acc");
        ThongBaoBo tbBo = new ThongBaoBo();
        soLuongChuaDoc = tbBo.demSoLuongChuaDoc(user.getMaNguoiDung());
    }
%>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

<style>
    .navbar { padding: 0.8rem 0; font-family: 'Segoe UI', sans-serif; }
    .navbar-brand { font-weight: 700; font-size: 1.25rem; }
    .nav-link { font-weight: 500; color: #333 !important; transition: color 0.2s; }
    .nav-link:hover { color: #0d6efd !important; }

    /* Nút tròn */
    .btn-icon-circle {
        width: 40px; height: 40px; border-radius: 50%;
        display: flex; align-items: center; justify-content: center;
        transition: all 0.2s; border: none; background-color: #f8f9fa; color: #333;
    }
    .btn-icon-circle:hover, .btn-icon-circle[aria-expanded="true"] {
        background-color: #e9ecef; color: #0d6efd;
    }

    /* Avatar */
    .avatar-btn {
        width: 40px; height: 40px; border-radius: 50%; object-fit: cover;
        border: 2px solid #fff; box-shadow: 0 0 0 1px #dee2e6; cursor: pointer;
    }
    .avatar-btn:hover { transform: scale(1.05); box-shadow: 0 0 0 2px #0d6efd; }

    /* Dropdown */
    .dropdown-menu-custom {
        width: 280px; border-radius: 1rem !important; border: none;
        box-shadow: 0 0.5rem 1rem rgba(0, 0, 0, 0.15) !important; margin-top: 10px !important;
    }
    .dropdown-item { padding: 12px 20px; display: flex; align-items: center; }
    .dropdown-item i { font-size: 1.2rem; margin-right: 15px; }
    .dropdown-toggle.hide-arrow::after { display: none !important; }
    .notification-dropdown { width: 350px; max-height: 500px; overflow-y: auto; }
</style>

<nav class="navbar navbar-expand-lg navbar-light bg-white shadow-sm fixed-top">
    <div class="container-fluid px-4"> 
        <a class="navbar-brand d-flex align-items-center" href="TrangChuDaDangNhapController">
            <i class="bi bi-book-half text-primary me-2 fs-3"></i> Clubs
        </a>
        
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#collapsibleNavbar">
            <span class="navbar-toggler-icon"></span>
        </button>
        
        <div class="collapse navbar-collapse" id="collapsibleNavbar">
            <ul class="navbar-nav mx-auto mb-2 mb-lg-0">
                <li class="nav-item"><a class="nav-link px-3" href="">Đại học</a></li>
                <li class="nav-item"><a class="nav-link px-3" href="#">Tra cứu điểm chuẩn</a></li>
                <li class="nav-item dropdown px-3">
                    <a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown">Câu lạc bộ</a>
                    <ul class="dropdown-menu border-0 shadow">
                        <li><a class="dropdown-item" href="CauLacBoController">Danh sách CLB</a></li>
                        <li><a class="dropdown-item" href="CLBCuaToiController">CLB của tôi</a></li>
                        <li><hr class="dropdown-divider"></li>
                        <li><a class="dropdown-item" href="TaoCLBMoiController">Đăng ký CLB mới</a></li>
                    </ul>
                </li>
                <li class="nav-item px-3"><a class="nav-link" href="SuKienController">Sự kiện</a></li>
                <li class="nav-item px-3"><a class="nav-link" href="TrangChuDaDangNhapController">Bài viết</a></li>
            </ul>

            <div class="d-flex align-items-center gap-3 ms-auto">
                <button class="btn btn-icon-circle position-relative">
                    <i class="bi bi-chat-dots-fill fs-5"></i>
                    <span class="position-absolute top-0 start-100 translate-middle badge rounded-pill bg-danger border border-light"></span>
                </button>

                <div class="dropdown">
				    <button class="btn btn-icon-circle position-relative" type="button" id="bellBtn" data-bs-toggle="dropdown" aria-expanded="false">
				        <i class="bi bi-bell-fill fs-5"></i>
				        
				        <% if (soLuongChuaDoc > 0) { %>
				            <span class="position-absolute top-0 start-100 translate-middle badge rounded-pill bg-danger border border-light">
				                <%= soLuongChuaDoc > 99 ? "99+" : soLuongChuaDoc %>
				                <span class="visually-hidden">unread messages</span>
				            </span>
				        <% } %>
				        
				    </button>
				    <div class="dropdown-menu dropdown-menu-end dropdown-menu-custom notification-dropdown p-0" aria-labelledby="bellBtn">
				        <div class="p-3 border-bottom d-flex justify-content-between align-items-center bg-white sticky-top">
				            <h6 class="m-0 fw-bold">Thông báo</h6>
				            <a href="#" class="small text-decoration-none">Đánh dấu đã đọc</a>
				        </div>
				        <div id="notificationContent">
				            <div class="text-center p-4">
				                <div class="spinner-border text-primary" role="status"><span class="visually-hidden">Loading...</span></div>
				            </div>
				        </div>
				    </div>
				</div>

                <div class="dropdown">
                    <div class="dropdown-toggle hide-arrow" type="button" id="userDropdown" data-bs-toggle="dropdown" aria-expanded="false">
                        <img src="https://ui-avatars.com/api/?name=${sessionScope.acc.hoTen}&background=random&color=fff&size=128" 
                             alt="Avatar" class="avatar-btn" title="${sessionScope.acc.hoTen}">
                    </div>
                    <div class="dropdown-menu dropdown-menu-end dropdown-menu-custom p-0" aria-labelledby="userDropdown">
                        <div class="p-3 border-bottom bg-white d-flex align-items-center">
                            <img src="https://ui-avatars.com/api/?name=${sessionScope.acc.hoTen}&background=random&color=fff&size=128" 
                                 width="50" height="50" class="rounded-circle me-3 border shadow-sm">
                            <div style="overflow: hidden;">
                                <div class="fw-bold text-dark text-truncate">${sessionScope.acc.hoTen}</div>
                                <div class="text-muted small text-truncate">${sessionScope.acc.email}</div>
                            </div>
                        </div>
                        <div class="p-2">
                            <a href="CLBCuaToiController" class="dropdown-item rounded"><i class="bi bi-building text-primary me-2"></i> CLB của tôi</a>
                            <a href="ThongTinCaNhanController" class="dropdown-item rounded mt-1"><i class="bi bi-person-gear text-secondary me-2"></i> Tài khoản</a>
                            <hr class="dropdown-divider my-2">
                            <a href="DangXuatController" class="dropdown-item rounded text-danger fw-semibold"><i class="bi bi-box-arrow-right me-2"></i> Đăng xuất</a>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</nav>

<div style="height: 70px;"></div>

<script>
    var bellBtn = document.getElementById('bellBtn');
    if (bellBtn) {
        bellBtn.addEventListener('show.bs.dropdown', function () {
            // Đảm bảo tên Controller đúng với file Java bạn đã tạo (ThongBaoController hoặc AjaxThongBaoController)
            fetch('${pageContext.request.contextPath}/ThongBaoController')
                .then(response => {
                    if (!response.ok) throw new Error('Network response was not ok');
                    return response.text();
                })
                .then(data => {
                    document.getElementById('notificationContent').innerHTML = data;
                })
                .catch(error => {
                    console.error('Lỗi tải thông báo:', error);
                    document.getElementById('notificationContent').innerHTML = '<div class="p-3 text-center text-danger">Lỗi kết nối server</div>';
                });
        });
    }
</script>