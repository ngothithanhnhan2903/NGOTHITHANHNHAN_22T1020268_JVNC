<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<c:if test="${sessionScope.acc == null}">
    <c:redirect url="dangnhap.jsp" />
</c:if>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Đổi mật khẩu</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" rel="stylesheet">
    <style>
        body { background: #f0f2f5; font-family: 'Segoe UI', sans-serif; }
        .modal-content { border-radius: 15px; overflow: hidden; border: none; }
        .profile-sidebar { background: #fff; border-right: 1px solid #eee; }
        .nav-link.active { background: #e7f1ff; color: #0d6efd !important; border-radius: 8px; font-weight: 600; }
        .nav-link { color: #555; padding: 12px 20px; margin-bottom: 5px; transition: all 0.2s; }
        .nav-link:hover { background-color: #f8f9fa; color: #0d6efd; }
        .form-label { font-size: 0.85rem; font-weight: 700; color: #6c757d; text-transform: uppercase; letter-spacing: 0.5px; }
    </style>
</head>
<body>
<jsp:include page="headerdadangnhap.jsp"></jsp:include>

    <div class="container mt-3 pt-3">
        <div class="modal-dialog modal-xl mx-auto"> 
            <div class="modal-content shadow-lg" style="min-height: 600px;">
                <div class="row g-0 h-100">
                    <div class="col-lg-3 profile-sidebar p-4 text-center d-flex flex-column">
                        <div class="mb-4">
                            <img src="https://ui-avatars.com/api/?name=${sessionScope.acc.hoTen}&background=0d6efd&color=fff&size=150" 
                                 class="rounded-circle mb-3 border border-3 border-light shadow-sm" width="120" height="120">
                            <h5 class="fw-bold mb-1">${sessionScope.acc.hoTen}</h5>
                            <p class="text-muted small">@${sessionScope.acc.tenDangNhap}</p>
                        </div>
                        <div class="nav flex-column text-start w-100">
                            <a class="nav-link" href="ThongTinCaNhanController"><i class="bi bi-person-vcard me-2"></i> Thông tin cá nhân</a>
                            <a class="nav-link active" href="DoiMatKhauController"><i class="bi bi-shield-lock me-2"></i> Đổi mật khẩu</a>
                                                        <hr class="my-3 text-muted">
                            <a class="nav-link text-danger fw-bold" href="TrangChuDaDangNhapController"><i class="bi bi-arrow-left me-2"></i> Quay về trang chủ</a>
                        </div>
                    </div>

                    <div class="col-lg-9 p-5 bg-white">
                        <h3 class="fw-bold text-dark mb-4 border-bottom pb-3">Bảo mật tài khoản</h3>
                        
                        <c:if test="${not empty error}">
                            <div class="alert alert-danger shadow-sm"><i class="bi bi-exclamation-circle me-2"></i>${error}</div>
                        </c:if>
                        <c:if test="${not empty message}">
                            <div class="alert alert-success shadow-sm"><i class="bi bi-check-circle me-2"></i>${message}</div>
                        </c:if>

                        <form action="DoiMatKhauController" method="post" style="max-width: 500px;">
                            <div class="mb-4">
                                <label class="form-label">Mật khẩu hiện tại</label>
                                <input type="password" name="txtPassOld" class="form-control" required>
                            </div>
                            <div class="mb-4">
                                <label class="form-label">Mật khẩu mới</label>
                                <input type="password" name="txtPassNew" class="form-control" required>
                                <div class="form-text">Mật khẩu nên có ít nhất 6 ký tự.</div>
                            </div>
                            <div class="mb-4">
                                <label class="form-label">Xác nhận mật khẩu mới</label>
                                <input type="password" name="txtPassConfirm" class="form-control" required>
                            </div>
                            
                            <div class="pt-3 border-top mt-5">
                                <button type="submit" class="btn btn-primary px-5 fw-bold shadow-sm">
                                    Cập nhật mật khẩu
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