<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Thông báo lỗi</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
    
    <style>
        body {
            background-color: #f8f9fa;
            height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
        }
        .error-card {
            max-width: 500px;
            width: 100%;
            border: none;
            border-radius: 15px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.1);
        }
        .error-icon {
            font-size: 4rem;
            color: #dc3545;
        }
    </style>
</head>
<body>

    <div class="card error-card p-4 text-center">
        <div class="card-body">
            <div class="mb-3">
                <i class="bi bi-exclamation-octagon-fill error-icon"></i>
            </div>
            
            <h3 class="fw-bold text-danger mb-3">Rất tiếc, đã có lỗi xảy ra!</h3>

            <p class="text-muted mb-4 fs-5">
                <c:choose>
                    <c:when test="${param.msg == 'NoAccess'}">
                        Bạn không có quyền truy cập vào trang này.<br>
                        Vui lòng đăng nhập với tài khoản <strong>Admin</strong>.
                    </c:when>
                    <c:when test="${param.msg == 'LoginRequired'}">
                        Phiên đăng nhập đã hết hạn hoặc bạn chưa đăng nhập.<br>
                        Vui lòng đăng nhập lại.
                    </c:when>
                    <c:when test="${param.msg == 'DeleteFailed'}">
                        Không thể xóa dữ liệu này vì nó đang được sử dụng ở nơi khác.
                    </c:when>
                    <c:otherwise>
                        Hệ thống gặp sự cố không mong muốn.<br>
                        ${errorMsg} </c:otherwise>
                </c:choose>
            </p>

            <div class="d-flex gap-2 justify-content-center">
                <a href="javascript:history.back()" class="btn btn-outline-secondary px-4">
                    <i class="bi bi-arrow-left"></i> Quay lại
                </a>
                <a href="dangnhap.jsp" class="btn btn-primary px-4">
                    <i class="bi bi-box-arrow-in-right"></i> Đăng nhập
                </a>
            </div>
        </div>
    </div>

</body>
</html>