<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="modal.CLBCuaToi" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Câu lạc bộ của tôi</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
    
    <style>
        body { font-family: 'Inter', sans-serif; background-color: #f8f9fa; }
        
        .nav-tabs .nav-link { color: #666; font-weight: 600; border: none; padding: 12px 20px; }
        .nav-tabs .nav-link.active { color: #0d6efd; border-bottom: 3px solid #0d6efd; background: none; }
        .nav-tabs { border-bottom: 1px solid #ddd; margin-bottom: 20px; }

        .clb-card { 
            background: #fff; border-radius: 12px; overflow: hidden; 
            border: 1px solid #eee; transition: 0.2s; height: 100%;
        }
        .clb-card:hover { transform: translateY(-3px); box-shadow: 0 5px 15px rgba(0,0,0,0.05); }
        
        .clb-cover { height: 120px; object-fit: cover; width: 100%; }
        .clb-body { padding: 15px; position: relative; }
        .clb-logo { 
            width: 60px; height: 60px; border-radius: 12px; border: 3px solid #fff; 
            position: absolute; top: -30px; left: 15px; object-fit: cover; box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }
        
        .role-badge { 
            font-size: 0.75rem; padding: 4px 10px; border-radius: 20px; 
            font-weight: 600; float: right; 
        }
        .bg-role-admin { background: #fff4e6; color: #fd7e14; }
        .bg-role-member { background: #e7f5ff; color: #0d6efd; }
        .bg-role-wait { background: #fff9db; color: #fcc419; }
    </style>
</head>
<body>

    <jsp:include page="headerdadangnhap.jsp"></jsp:include>

    <div class="container py-4">
        <h3 class="fw-bold mb-4">Câu lạc bộ của tôi</h3>

        <ul class="nav nav-tabs" id="myTab" role="tablist">
            <li class="nav-item" role="presentation">
                <button class="nav-link active" id="thamgia-tab" data-bs-toggle="tab" data-bs-target="#thamgia" type="button" role="tab">
                    Đã tham gia <span class="badge bg-secondary ms-1 rounded-pill">${listThamGia.size()}</span>
                </button>
            </li>
            <li class="nav-item" role="presentation">
                <button class="nav-link" id="quanly-tab" data-bs-toggle="tab" data-bs-target="#quanly" type="button" role="tab">
                    Quản lý <span class="badge bg-danger ms-1 rounded-pill">${listQuanLy.size()}</span>
                </button>
            </li>
            <li class="nav-item" role="presentation">
                <button class="nav-link" id="choduyet-tab" data-bs-toggle="tab" data-bs-target="#choduyet" type="button" role="tab">
                    Đang chờ duyệt <span class="badge bg-warning text-dark ms-1 rounded-pill">${listChoDuyet.size()}</span>
                </button>
            </li>
        </ul>

        <div class="tab-content" id="myTabContent">
            
            <div class="tab-pane fade show active" id="thamgia" role="tabpanel">
                <div class="row g-3">
                    <c:forEach var="clb" items="${listThamGia}">
    <div class="col-lg-3 col-md-4 col-sm-6">
        <div class="clb-card">
            <img src="images/${clb.anhBia}" class="clb-cover" onerror="this.src='https://placehold.co/400x150'">
            <div class="clb-body pt-4 mt-2">
                <img src="images/${clb.logo}" class="clb-logo">
                <span class="role-badge bg-role-member">Thành viên</span>
                
                <h6 class="fw-bold text-truncate mt-1 mb-1">${clb.tenCLB}</h6>
                
                <p class="text-muted small mb-3">Gia nhập: ${clb.ngayThamGia}</p>
                
                <a href="ChiTietCauLacBoController?id=${clb.maCLB}" class="btn btn-outline-primary btn-sm w-100 fw-bold">Truy cập</a>
            </div>
        </div>
    </div>
</c:forEach>
                    <c:if test="${empty listThamGia}">
                        <div class="text-center py-5 text-muted">Bạn chưa tham gia CLB nào. <a href="CauLacBoController">Khám phá ngay!</a></div>
                    </c:if>
                </div>
            </div>

            <div class="tab-pane fade" id="quanly" role="tabpanel">
                <div class="row g-3">
                    <c:forEach var="clb" items="${listQuanLy}">
                        <div class="col-lg-3 col-md-4 col-sm-6">
                            <div class="clb-card border-warning">
                                <img src="images/${clb.anhBia}" class="clb-cover" onerror="this.src='https://placehold.co/400x150'">
                                <div class="clb-body pt-4 mt-2">
                                    <img src="images/${clb.logo}" class="clb-logo" onerror="this.src='https://ui-avatars.com/api/?name=${clb.tenCLB}'">
                                    <span class="role-badge bg-role-admin">${clb.vaiTro}</span>
                                    
                                    <h6 class="fw-bold text-truncate mt-1 mb-1">${clb.tenCLB}</h6>
                                     <p class="text-muted small mb-3">${clb.soLuongThanhVien} thành viên</p> 
                                    
                                    <div class="d-flex gap-2">
                                        <a href="ChiTietCauLacBoController?id=${clb.maCLB}" class="btn btn-light btn-sm flex-grow-1">Xem</a>
                                        <a href="QuanLyCLBController" class="btn btn-primary btn-sm flex-grow-1">Quản lý</a>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </c:forEach>
                    <c:if test="${empty listQuanLy}">
                        <div class="text-center py-5 text-muted">Bạn chưa quản lý CLB nào.</div>
                    </c:if>
                </div>
            </div>

			<div class="tab-pane fade" id="choduyet" role="tabpanel">
			    <div class="row g-3">
			        <c:forEach var="clb" items="${listChoDuyet}">
			            <div class="col-lg-3 col-md-4 col-sm-6">
			                <div class="clb-card opacity-75">
			                    <img src="images/${clb.anhBia}" class="clb-cover" onerror="this.src='https://placehold.co/400x150'">
			                    <div class="clb-body pt-4 mt-2">
			                        <img src="images/${clb.logo}" class="clb-logo" onerror="this.src='https://ui-avatars.com/api/?name=${clb.tenCLB}'">
			                        <span class="role-badge bg-role-wait"><i class="bi bi-hourglass-split"></i> Chờ duyệt</span>
			                        <h6 class="fw-bold text-truncate mt-1 mb-1">${clb.tenCLB}</h6>
			                        <p class="text-muted small mb-3">Ngày gửi: ${clb.ngayThamGia}</p>
			                        <button class="btn btn-secondary btn-sm w-100 disabled">Đang chờ phê duyệt</button>
			                    </div>
			                </div>
			            </div>
			        </c:forEach>
			    </div>
			</div>

        </div>
    </div>


</body>
</html>