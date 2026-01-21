<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Dashboard: ${myClub.tenCLB}</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
    <style>
        /* CSS cho bài viết giống Facebook */
        .card-post { border: none; border-radius: 12px; box-shadow: 0 1px 2px rgba(0,0,0,0.1); margin-bottom: 20px; background: #fff; }
        .post-header { padding: 12px 16px; display: flex; align-items: center; }
        .avatar-post { width: 40px; height: 40px; border-radius: 50%; object-fit: cover; margin-right: 10px; }
        .post-content { padding: 0 16px 16px 16px; }
        .post-image { width: 100%; height: auto; display: block; }
        .post-actions { border-top: 1px solid #f0f2f5; padding: 4px; display: flex; }
        .action-btn { flex: 1; border: none; background: transparent; padding: 8px; color: #65676b; font-weight: 600; border-radius: 4px; transition: 0.2s; }
        .action-btn:hover { background-color: #f2f2f2; }
    </style>
</head>
<body>

    <jsp:include page="sidebar_header.jsp">
        <jsp:param name="active" value="tongquan"/>
    </jsp:include>

    <!-- <div class="main-content-wrapper">
	    <div class="container py-4">
	        <div class="row">
	            
	            <div class="col-lg-8 mx-auto">
	                
	                <div class="card card-post mb-4 p-3">
	                    <form action="DangBaiController" method="post" enctype="multipart/form-data">
	                        <input type="hidden" name="maCLB" value="${myClub.maCLB}"> 
	                        
	                        <div class="d-flex align-items-center mb-2">
	                            <img src="https://ui-avatars.com/api/?name=${myClub.tenCLB}&background=random" class="avatar-post">
	                            <input type="text" name="txtTieuDe" class="form-control rounded-pill bg-light border-0 fw-bold" placeholder="Tiêu đề bài viết..." required>
	                        </div>
	                        <div class="mb-2 ms-5">
	                             <textarea name="txtNoiDung" class="form-control bg-light border-0" rows="2" placeholder="Nội dung bài viết..." required></textarea>
	                        </div>
	                        <div class="ms-5 mb-2">
	                             <input type="file" name="file" class="form-control form-control-sm" multiple>
	                        </div>
	                        <div class="d-flex justify-content-end pt-2 border-top">
	                             <button type="submit" class="btn btn-primary btn-sm fw-bold px-4">Đăng ngay</button>
	                        </div>
	                    </form>
	                </div>
	
	                <h5 class="mb-3 text-muted fw-bold">Bảng tin CLB</h5>
	
	                <c:forEach items="${dsBaiVietDaDang}" var="bv">
	                    <div class="card card-post">
	                        <div class="post-header">
	                            <img src="images/${myClub.logo}" onerror="this.src='https://ui-avatars.com/api/?name=${myClub.tenCLB}'" class="avatar-post border">
	                            <div>
	                                <h6 class="mb-0 fw-bold text-dark">${myClub.tenCLB}</h6>
	                                <small class="text-muted" style="font-size: 0.8rem;">
	                                    ${bv.ngayDang} <i class="bi bi-dot"></i> <i class="bi bi-globe-americas"></i>
	                                </small>
	                            </div>
	                            <div class="ms-auto">
	                                <div class="dropdown">
	                                    <button class="btn btn-light btn-sm rounded-circle" data-bs-toggle="dropdown"><i class="bi bi-three-dots"></i></button>
	                                    <ul class="dropdown-menu dropdown-menu-end border-0 shadow">
	                                        <li><a class="dropdown-item text-danger" href="XuLyDuyetController?loai=baiviet&action=xoa&id=${bv.maBaiViet}&maCLB=${myClub.maCLB}" onclick="return confirm('Xóa bài này?')">Xóa bài viết</a></li>
	                                    </ul>
	                                </div>
	                            </div>
	                        </div>
	
	                        <div class="post-content">
	                            <h6 class="fw-bold">${bv.tieuDe}</h6>
	                            <p class="mb-2">${bv.noiDung}</p>
	                        </div>
	
	                        <c:if test="${not empty bv.danhSachAnh}">
	                            <img src="images/${bv.danhSachAnh[0]}" class="post-image" style="max-height: 400px; object-fit: cover;">
	                        </c:if>
	
	                        <div class="px-3 py-2 d-flex justify-content-between text-muted small border-bottom">
	                            <span><i class="bi bi-hand-thumbs-up-fill text-primary"></i> ${bv.soLuongLike}</span>
	                            <span>${bv.danhSachBinhLuan.size()} bình luận</span>
	                        </div>
	
	                        <div class="post-actions">
	                            <button class="action-btn ${bv.daLike ? 'text-primary' : ''}"><i class="bi bi-hand-thumbs-up${bv.daLike ? '-fill' : ''}"></i> Thích</button>
	                            <button class="action-btn"><i class="bi bi-chat-square"></i> Bình luận</button>
	                            <button class="action-btn"><i class="bi bi-share"></i> Chia sẻ</button>
	                        </div>
	                    </div>
	                </c:forEach> -->
	
	                <!--<c:if test="${empty dsBaiVietDaDang}">
	                    <div class="text-center py-5 text-muted bg-white rounded">
	                        <i class="bi bi-newspaper fs-1 opacity-25"></i>
	                        <p class="mt-2">CLB chưa có bài viết nào được đăng.</p>
	                    </div>
	                </c:if>-->
	
	            </div>
	        </div>
	    </div>
	</div>`
   
</body>
</html>