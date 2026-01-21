<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Đăng nhập - Clubs</title>
    <style>
    /* --- FIX LỖI NHẢY HEADER (Chỉ áp dụng cho trang này) --- */
        html {
            overflow-y: scroll; /* Luôn hiện thanh cuộn để header không bị lệch */
        }
        body {
            /* Màu nền xám nhạt sạch sẽ */
            background-color: #f8f9fa; 
            font-family: 'Segoe UI', sans-serif;
        }

        .login-wrapper {
            min-height: 85vh; /* Chiều cao để căn giữa màn hình */
            display: flex;
            align-items: center;
            justify-content: center;
            padding: 20px;
        }

        .login-card {
            background: white;
            width: 100%;
            max-width: 450px; /* Độ rộng tối đa của khung đăng nhập */
            border-radius: 15px;
            /* Đổ bóng nhẹ tạo chiều sâu */
            box-shadow: 0 10px 25px rgba(0,0,0,0.05);
            padding: 40px;
            border: 1px solid #eaeaea;
        }

        .login-header {
            text-align: center;
            margin-bottom: 30px;
        }

        .login-header h3 {
            font-weight: 700;
            color: #333;
            margin-top: 10px;
        }

        .login-icon {
            font-size: 50px;
            color: #0d6efd; /* Màu xanh chủ đạo */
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

        .btn-submit {
            width: 100%;
            padding: 12px;
            border-radius: 8px;
            font-weight: 600;
            font-size: 16px;
            margin-top: 10px;
            background-color: #0d6efd;
            border: none;
        }
        
        .btn-submit:hover {
            background-color: #0b5ed7;
        }

        .captcha-area {
            background: #f1f1f1;
            padding: 15px;
            border-radius: 8px;
            text-align: center;
            margin-bottom: 15px;
        }
        
        .captcha-img {
            max-width: 100%;
            height: auto;
            border-radius: 5px;
            border: 1px solid #ccc;
        }

        .link-text {
            text-decoration: none;
            font-size: 14px;
        }
    </style>
</head>
<body>

    <jsp:include page="header.jsp"></jsp:include>

    <div class="login-wrapper">
        <div class="login-card">
            
            <div class="login-header">
                <i class="bi bi-person-circle login-icon"></i>
                <h3>Đăng Nhập</h3>
                <p class="text-muted">Chào mừng trở lại với Clubs</p>
            </div>

            <c:if test="${not empty mess}">
                <div class="alert alert-danger d-flex align-items-center" role="alert">
                    <i class="bi bi-exclamation-triangle-fill me-2"></i>
                    <div>${mess}</div>
                </div>
            </c:if>
            
            <c:set var="count" value="${sessionScope.demDangnhap}" />
            <c:if test="${empty count}">
                <c:set var="count" value="0" />
            </c:if>

            <form action="login" method="post">
                <div class="mb-3">
                    <label class="form-label fw-bold">Tên đăng nhập</label>
                    <div class="input-group">
                        <span class="input-group-text bg-white border-end-0"><i class="bi bi-person"></i></span>
                        <input type="text" name="user" class="form-control border-start-0" placeholder="Nhập username..." required>
                    </div>
                </div>

                <div class="mb-3">
                    <label class="form-label fw-bold">Mật khẩu</label>
                    <div class="input-group">
                        <span class="input-group-text bg-white border-end-0"><i class="bi bi-lock"></i></span>
                        <input type="password" name="pass" class="form-control border-start-0" placeholder="Nhập mật khẩu..." required>
                    </div>
                </div>

                <c:if test="${count >= 3}">
                    <div class="captcha-area">
                        <p class="small text-danger mb-2">Bạn đã nhập sai quá nhiều lần!</p>
                        <img src="dangnhapCaptcha" alt="Mã xác thực" class="captcha-img mb-2">
                        <input type="text" name="captchaInput" placeholder="Nhập mã Captcha ở trên" class="form-control text-center" required>
                    </div>
                </c:if>
                
                <div class="d-flex justify-content-between mb-4">
                    <div class="form-check">
                        <input class="form-check-input" type="checkbox" id="rememberMe">
                        <label class="form-check-label small" for="rememberMe">Ghi nhớ tôi</label>
                    </div>
                    <a href="#" class="link-text text-primary">Quên mật khẩu?</a>
                </div>

                <button type="submit" class="btn btn-primary btn-submit shadow-sm">
                    Đăng nhập ngay
                </button>
                
                <div class="text-center mt-4">
                    <span class="text-muted small">Chưa có tài khoản?</span>
                    <a href="dangky.jsp" class="link-text fw-bold text-primary ms-1">Đăng ký tham gia</a>
                </div>
            </form>
        </div>
    </div>

</body>
</html>