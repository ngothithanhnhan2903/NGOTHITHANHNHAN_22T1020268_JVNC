<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<c:if test="${sessionScope.acc == null}">
    <c:redirect url="dangnhap.jsp" />
</c:if>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Hồ sơ cá nhân</title>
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
        .form-control:focus { box-shadow: 0 0 0 3px rgba(13, 110, 253, 0.15); border-color: #0d6efd; }
        .bg-readonly { background-color: #f8f9fa; cursor: not-allowed; }
    </style>
</head>
<body ">
<jsp:include page="headerdadangnhap.jsp"></jsp:include>

    <div class="container mt-3 pt-3">
        <div class="modal-dialog modal-xl mx-auto"> <div class="modal-content shadow-lg" style="min-height: 600px;">
                <div class="row g-0 h-100">
                    
                    <div class="col-lg-3 profile-sidebar p-4 text-center d-flex flex-column">
                        <div class="mb-4">
                            <img src="https://ui-avatars.com/api/?name=${sessionScope.acc.hoTen}&background=0d6efd&color=fff&size=150" 
                                 class="rounded-circle mb-3 border border-3 border-light shadow-sm" width="120" height="120">
                            <h5 class="fw-bold mb-1">${sessionScope.acc.hoTen}</h5>
                            <p class="text-muted small">@${sessionScope.acc.tenDangNhap}</p>
                        </div>
                        
                        <div class="nav flex-column text-start w-100">
                            <a class="nav-link active" href="ThongTinCaNhanController"><i class="bi bi-person-vcard me-2"></i> Thông tin cá nhân</a>
                            <a class="nav-link" href="DoiMatKhauController"><i class="bi bi-shield-lock me-2"></i> Đổi mật khẩu</a>
                            <hr class="my-3 text-muted">
                            <a class="nav-link text-danger fw-bold" href="TrangChuDaDangNhapController"><i class="bi bi-arrow-left me-2"></i> Quay về trang chủ</a>
                        </div>
                    </div>

                    <div class="col-lg-9 p-5 bg-white">
                        <div class="d-flex justify-content-between align-items-center mb-4 border-bottom pb-3">
                            <h3 class="fw-bold text-dark m-0">Chỉnh sửa hồ sơ</h3>
                            <span class="badge bg-light text-dark border">Thành viên</span>
                        </div>
                        
                        <c:if test="${not empty param.msg}">
                            <div class="alert alert-${param.type == 'error' ? 'danger' : 'success'} alert-dismissible fade show mb-4">
                                <i class="bi bi-${param.type == 'error' ? 'exclamation-triangle' : 'check-circle'}-fill me-2"></i>
                                ${param.msg}
                                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                            </div>
                        </c:if>

                        <form action="ThongTinCaNhanController" method="post">
                            <div class="row g-4">
                                <div class="col-md-6">
                                    <label class="form-label">Họ và tên</label>
                                    <input type="text" name="txtHoTen" class="form-control" value="${sessionScope.acc.hoTen}" required>
                                </div>
                                <div class="col-md-6">
                                    <label class="form-label">Email</label>
                                    <input type="email" name="txtEmail" class="form-control" value="${sessionScope.acc.email}" required>
                                </div>

                                <div class="col-md-6">
                                    <label class="form-label">Tên đăng nhập</label>
                                    <input type="text" class="form-control bg-readonly" value="${sessionScope.acc.tenDangNhap}" readonly>
                                </div>
                                <div class="col-md-6">
                                    <label class="form-label">Số điện thoại</label>
                                    <input type="text" name="txtSDT" class="form-control" value="${sessionScope.acc.soDienThoai}" placeholder="Chưa cập nhật">
                                </div>

                                <div class="col-md-6">
                                    <label class="form-label">Ngày sinh</label>
                                    <input type="date" name="txtNgaySinh" class="form-control" value="${sessionScope.acc.ngaySinh}">
                                </div>
                                <div class="col-md-6">
                                    <label class="form-label">Trường / Đại học</label>
                                    <input type="text" name="txtTruong" class="form-control" value="${sessionScope.acc.truongHoc}" placeholder="Ví dụ: ĐH Bách Khoa...">
                                </div>

                                <div class="col-12">
                                    <label class="form-label">Chuyên ngành / Khoa</label>
                                    <input type="text" name="txtChuyenNganh" class="form-control" value="${sessionScope.acc.chuyenNganh}" placeholder="Ví dụ: Công nghệ thông tin">
                                </div>
                            </div>
                            
                            <div class="d-flex justify-content-end gap-2 mt-5 border-top pt-4">
                                <button type="reset" class="btn btn-light px-4 fw-bold">Hủy bỏ</button>
                                <button type="submit" class="btn btn-primary px-4 fw-bold shadow-sm">
                                    <i class="bi bi-save me-2"></i>Lưu thay đổi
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