<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Đăng ký thành viên - Clubs</title>
    <style>
        body {
            background-color: #f8f9fa;
            font-family: 'Segoe UI', sans-serif;
        }
        .register-wrapper {
            min-height: 85vh;
            display: flex;
            align-items: center;
            justify-content: center;
            padding: 30px 20px;
        }
        .register-card {
            background: white;
            width: 100%;
            max-width: 500px; /* Rộng hơn form đăng nhập một chút */
            border-radius: 15px;
            box-shadow: 0 10px 25px rgba(0,0,0,0.05);
            padding: 40px;
            border: 1px solid #eaeaea;
        }
        .form-control {
            border-radius: 8px;
            padding: 12px;
            background-color: #f8f9fa;
            border: 1px solid #ced4da;
        }
        .form-control:focus {
            background-color: #fff;
            box-shadow: 0 0 0 3px rgba(13, 110, 253, 0.15);
        }
        .btn-register {
            width: 100%;
            padding: 12px;
            border-radius: 8px;
            font-weight: 600;
            background-color: #198754; /* Màu xanh lá cho nút đăng ký */
            border: none;
            color: white;
        }
        .btn-register:hover {
            background-color: #157347;
        }
    </style>
</head>
<body>

    <jsp:include page="header.jsp"></jsp:include>

    <div class="register-wrapper">
        <div class="register-card">
            <div class="text-center mb-4">
                <h3 class="fw-bold">Tạo tài khoản mới</h3>
                <p class="text-muted">Tham gia cộng đồng Clubs ngay hôm nay</p>
            </div>

            <c:if test="${not empty mess}">
                <div class="alert alert-danger text-center">
                    ${mess}
                </div>
            </c:if>

            <form action="DangKyController" method="get">
                <div class="mb-3">
                    <label class="form-label fw-bold">Họ và Tên</label>
                    <input type="text" name="hoten" class="form-control" placeholder="Ví dụ: Nguyễn Văn A" required>
                </div>

                <div class="mb-3">
                    <label class="form-label fw-bold">Email</label>
                    <input type="email" name="email" class="form-control" placeholder="name@example.com" required>
                </div>

                <div class="mb-3">
                    <label class="form-label fw-bold">Tên đăng nhập</label>
                    <input type="text" name="user" class="form-control" placeholder="Chọn tên đăng nhập..." required>
                </div>

                <div class="row">
                    <div class="col-md-6 mb-3">
                        <label class="form-label fw-bold">Mật khẩu</label>
                        <input type="password" name="pass" class="form-control" required>
                    </div>
                    <div class="col-md-6 mb-3">
                        <label class="form-label fw-bold">Nhập lại MK</label>
                        <input type="password" name="repass" class="form-control" required>
                    </div>
                </div>

                <div class="form-check mb-4">
                    <input class="form-check-input" type="checkbox" required>
                    <label class="form-check-label small text-muted">
                        Tôi đồng ý với <a href="#" class="text-decoration-none">Điều khoản dịch vụ</a> và <a href="#" class="text-decoration-none">Chính sách bảo mật</a>.
                    </label>
                </div>

                <button type="submit" class="btn btn-register shadow-sm">
                    Đăng Ký Tài Khoản
                </button>

                <div class="text-center mt-4">
                    <span class="text-muted small">Đã có tài khoản?</span>
                    <a href="dangnhap.jsp" class="fw-bold text-primary ms-1 text-decoration-none">Đăng nhập</a>
                </div>
            </form>
        </div>
    </div>

</body>
</html>