<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Quản lý thành viên</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
    <style>
        .avatar-sm { width: 40px; height: 40px; object-fit: cover; border-radius: 50%; border: 1px solid #dee2e6; }
        .table-custom th { background-color: #f1f3f5; color: #495057; font-weight: 600; text-transform: uppercase; font-size: 0.85rem; }
        
        /* Badge Roles chung */
        .badge-role { 
            font-size: 0.85em; 
            padding: 6px 12px; 
            border-radius: 20px; 
        }
        
        /* --- Role Quản lý (Chủ nhiệm/Phó CN) --- */
        .bg-role-admin { 
            background-color: #e7f5ff; 
            color: #000000 !important; 
            font-weight: 700; 
            border: 1px solid #a5d8ff; 
        }
        
        /* --- Role Thành viên --- */
        .bg-role-member { 
            background-color: #f8f9fa; 
            color: #000000 !important; 
            font-weight: 500; 
            border: 1px solid #dee2e6; 
        }

        /* Card styles */
        .card-hover:hover { transform: translateY(-2px); box-shadow: 0 .5rem 1rem rgba(0,0,0,.15)!important; transition: all 0.3s; }
        
        /* Hiệu ứng nhịp đập */
        @keyframes pulse-red {
            0% { box-shadow: 0 0 0 0 rgba(220, 53, 69, 0.7); }
            70% { box-shadow: 0 0 0 6px rgba(220, 53, 69, 0); }
            100% { box-shadow: 0 0 0 0 rgba(220, 53, 69, 0); }
        }
        .animate-pulse {
            animation: pulse-red 2s infinite;
        }
    </style>
</head>
<body>

    <jsp:include page="sidebar_header.jsp">
        <jsp:param name="active" value="thanhvien"/>
    </jsp:include>

    <div class="main-content-wrapper">
        <div class="container py-4">
            
            <div class="d-flex justify-content-between align-items-center mb-4">
                <h4 class="fw-bold m-0 text-primary"><i class="bi bi-people-fill me-2"></i>Quản lý thành viên: <span class="text-dark">${myClub.tenCLB}</span></h4>
            </div>

            <ul class="nav nav-tabs mb-4" id="memberTabs" role="tablist">
                <li class="nav-item" role="presentation">
                    <button class="nav-link active fw-bold" id="list-tab" data-bs-toggle="tab" data-bs-target="#list" type="button">
                        <i class="bi bi-list-ul me-1"></i> Danh sách chính thức <span class="badge bg-secondary ms-1 rounded-pill">${dsThanhVien.size()}</span>
                    </button>
                </li>
                <li class="nav-item" role="presentation">
<button class="nav-link fw-bold" id="pending-tab" data-bs-toggle="tab" data-bs-target="#pending" type="button">
                        <i class="bi bi-person-plus-fill me-1"></i> Yêu cầu tham gia 
                        <c:set var="totalPending" value="${dsChoDuyet.size() + dsDangKy.size()}" />
                        <c:if test="${totalPending > 0}">
                            <span class="badge bg-danger ms-1 rounded-pill animate-pulse">${totalPending}</span>
                        </c:if>
                        <c:if test="${totalPending == 0}">
                            <span class="badge bg-light text-dark ms-1 rounded-pill border">0</span>
                        </c:if>
                    </button>
                </li>
            </ul>

            <div class="tab-content" id="memberTabsContent">
                
                <div class="tab-pane fade show active" id="list" role="tabpanel">
                    <div class="card border-0 shadow-sm">
                        <div class="card-body p-0">
                            <div class="table-responsive">
                                <table class="table table-hover table-custom mb-0 align-middle">
                                    <thead>
                                        <tr>
                                            <th class="ps-4" style="min-width: 250px;">Thành viên</th>
                                            <th style="min-width: 150px;">Vai trò</th>
                                            <th>Ngày tham gia</th>
                                            <th>Email liên hệ</th>
                                            <th class="text-end pe-4">Hành động</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <c:forEach items="${dsThanhVien}" var="tv">
                                            <tr>
                                                <td class="ps-4">
                                                    <div class="d-flex align-items-center">
                                                        <img src="${empty tv.avatar ? 'https://ui-avatars.com/api/?name=' += tv.tenThanhVien : 'images/' += tv.avatar}" 
                                                             class="avatar-sm me-3" 
                                                             onerror="this.src='https://ui-avatars.com/api/?name=${tv.tenThanhVien}'">
                                                        <div>
                                                            <div class="fw-bold text-dark">${tv.tenThanhVien}</div>
                                                            <div class="small text-muted">ID: ${tv.maNguoiDung}</div> 
                                                        </div>
                                                    </div>
</td>
                                                <td>
                                                    <c:set var="isQuanLy" value="${tv.vaiTro.contains('Chủ nhiệm') || tv.vaiTro.contains('Phó')}" />
                                                    <span class="badge badge-role ${isQuanLy ? 'bg-role-admin' : 'bg-role-member'}">
                                                        <i class="bi ${isQuanLy ? 'bi-star-fill text-warning' : 'bi-person'} me-1"></i>${tv.vaiTro}
                                                    </span>
                                                </td>
                                                <td class="text-muted small">
                                                    <i class="bi bi-calendar3 me-1"></i>${tv.ngayThamGia}
                                                </td>
                                                <td class="text-muted small">
                                                    <a href="mailto:${tv.email}" class="text-decoration-none text-secondary">
                                                        <i class="bi bi-envelope me-1"></i>${tv.email}
                                                    </a>
                                                </td>
                                                <td class="text-end pe-4">
                                                    <c:if test="${!tv.vaiTro.contains('Chủ nhiệm')}">
                                                        <a href="XuLyThanhVienController?action=kick&idUser=${tv.maNguoiDung}&maCLB=${myClub.maCLB}" 
                                                           class="btn btn-outline-danger btn-sm fw-bold"
                                                           onclick="return confirm('CẢNH BÁO: Bạn có chắc chắn muốn mời thành viên [${tv.tenThanhVien}] ra khỏi CLB không?')">
                                                           <i class="bi bi-person-x-fill me-1"></i> Xóa khỏi CLB
                                                        </a>
                                                    </c:if>
                                                </td>
                                            </tr>
                                        </c:forEach>
                                    </tbody>
                                </table>
                            </div>
                        </div>
                    </div>
                </div>

                <div class="tab-pane fade" id="pending" role="tabpanel">
                    <c:if test="${empty dsChoDuyet && empty dsDangKy}">
                        <div class="text-center py-5 bg-white rounded shadow-sm">
                            <i class="bi bi-clipboard-check fs-1 text-success opacity-25"></i>
                            <p class="mt-3 text-muted fw-medium">Hiện không có yêu cầu tham gia nào.</p>
                        </div>
                    </c:if>
<c:if test="${not empty dsDangKy || not empty dsChoDuyet}">
                        <div class="row g-3">
                            <!-- Hiển thị đơn đăng ký từ bảng DANGKYCLB -->
                            <c:forEach items="${dsDangKy}" var="dk">
                                <div class="col-lg-6">
                                    <div class="card border-0 shadow-sm h-100 card-hover">
                                        <div class="card-body">
                                            <div class="d-flex justify-content-between mb-3">
                                                <div class="d-flex align-items-center">
                                                    <img src="https://ui-avatars.com/api/?name=${dk.tenThanhVien}&background=random" class="avatar-sm me-3">
                                                    <div>
                                                        <div class="fw-bold fs-6">${dk.tenThanhVien}</div>
                                                        <small class="text-muted"><i class="bi bi-clock me-1"></i>Gửi lúc: ${dk.thoiGianDangKy}</small>
                                                    </div>
                                                </div>
                                                <span class="badge bg-warning text-dark align-self-start">Chờ duyệt</span>
                                            </div>
                                            
                                            <div class="bg-light p-3 rounded mb-3 border border-light">
                                                <small class="text-muted d-block fw-bold mb-1 text-uppercase" style="font-size: 0.75rem;">Lời nhắn:</small>
                                                <span class="fst-italic text-dark">
                                                    "${not empty dk.lyDoDangKy ? dk.lyDoDangKy : 'Xin chào, cho mình tham gia CLB với ạ!'}"
                                                </span>
                                            </div>
                                            
                                            <div class="d-flex gap-2 pt-2 border-top">
                                                <a href="DuyetThanhVienController?action=duyet&idDon=${dk.maDangKy}&maCLB=${myClub.maCLB}" 
                                                   class="btn btn-success btn-sm flex-grow-1 fw-bold"
                                                   onclick="return confirm('Bạn có chắc chắn muốn duyệt thành viên ${dk.tenThanhVien} này?')">
                                                   <i class="bi bi-check-circle me-1"></i> Duyệt
                                                </a>
                                                <a href="DuyetThanhVienController?action=tuChoi&idDon=${dk.maDangKy}&maCLB=${myClub.maCLB}"
class="btn btn-light text-danger btn-sm flex-grow-1 fw-bold border"
                                                   onclick="return confirm('Bạn muốn từ chối yêu cầu của ${dk.tenThanhVien}?')">
                                                   <i class="bi bi-x-lg me-1"></i> Từ chối
                                                </a>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                            </c:forEach>
                            
                            <!-- Hiển thị các yêu cầu từ bảng THANHVIEN (nếu có) -->
                            <c:forEach items="${dsChoDuyet}" var="tv">
                                <div class="col-lg-6">
                                    <div class="card border-0 shadow-sm h-100 card-hover">
                                        <div class="card-body">
                                            <div class="d-flex justify-content-between mb-3">
                                                <div class="d-flex align-items-center">
                                                    <img src="${empty tv.avatar ? 'https://ui-avatars.com/api/?name=' += tv.tenThanhVien : 'images/' += tv.avatar}" 
                                                         class="avatar-sm me-3" 
                                                         onerror="this.src='https://ui-avatars.com/api/?name=${tv.tenThanhVien}'">
                                                    <div>
                                                        <div class="fw-bold fs-6">${tv.tenThanhVien}</div>
                                                        <small class="text-muted"><i class="bi bi-clock me-1"></i>Gửi lúc: ${tv.ngayThamGia}</small>
                                                    </div>
                                                </div>
                                                <span class="badge bg-warning text-dark align-self-start">Chờ duyệt</span>
                                            </div>
                                            
                                            <div class="bg-light p-3 rounded mb-3 border border-light">
                                                <small class="text-muted d-block fw-bold mb-1 text-uppercase" style="font-size: 0.75rem;">Lời nhắn:</small>
                                                <span class="fst-italic text-dark">
                                                    "${not empty tv.loiNhan ? tv.loiNhan : 'Xin chào, cho mình tham gia CLB với ạ!'}"
                                                </span>
                                            </div>
                                            
                                            <div class="d-flex gap-2 pt-2 border-top">
<a href="XuLyThanhVienController?action=duyet&maUser=${tv.maNguoiDung}&maCLB=${myClub.maCLB}" 
                                                   class="btn btn-success btn-sm flex-grow-1 fw-bold"
                                                   onclick="return confirm('Bạn có chắc chắn muốn duyệt thành viên ${tv.tenThanhVien} này?')">
                                                   <i class="bi bi-check-circle me-1"></i> Duyệt
                                                </a>
                                                <a href="XuLyThanhVienController?action=xoa&maUser=${tv.maNguoiDung}&maCLB=${myClub.maCLB}" 
                                                   class="btn btn-light text-danger btn-sm flex-grow-1 fw-bold border"
                                                   onclick="return confirm('Bạn muốn từ chối yêu cầu của ${tv.tenThanhVien}?')">
                                                   <i class="bi bi-x-lg me-1"></i> Từ chối
                                                </a>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                            </c:forEach>
                        </div>
                    </c:if>
                </div>

            </div>
        </div>
    </div>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
   
</body>
</html>