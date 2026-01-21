<%@page import="Utils.TimeUtils"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList" %>
<%@ page import="modal.BaiViet" %>
<%@ page import="modal.BinhLuan" %>
<%@ page import="modal.NguoiDung" %> 
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Bảng tin - Clubs</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
    
    <style>
        body { font-family: 'Inter', sans-serif; background-color: #f6f8fa; }
        .card { border-radius: 12px; border: none; box-shadow: 0 1px 2px rgba(0,0,0,0.05); }
        .nav-link { font-weight: 500; }
        .carousel-img-custom { 
            height: 400px; object-fit: cover; object-position: center; background-color: #eee; 
        }
        .post-trigger:hover { background-color: #f0f2f5; cursor: pointer; }
        .comment-scroll { scrollbar-width: thin; scrollbar-color: #ccc #f1f1f1; }
        
        /* CSS CHO ICON 3 CHẤM */
        .btn-options-comment {
            color: #65676b;
            opacity: 0; /* Mặc định ẩn */
            transition: opacity 0.2s;
            cursor: pointer;
            padding: 0 5px;
        }
        .group-comment:hover .btn-options-comment { opacity: 1; /* Hiện khi di chuột vào comment */ }
        .btn-options-comment:hover { color: #000; background-color: #f0f2f5; border-radius: 50%; }

        /* Dropdown menu tùy chỉnh nhỏ gọn */
        .dropdown-menu-sm { min-width: 120px; font-size: 0.9rem; }
        
        .reply-text { font-size: 12px; font-weight: 600; color: #65676b; cursor: pointer; text-decoration: none; }
        .reply-text:hover { text-decoration: underline; }
        .time-text { font-size: 12px; color: #65676b; }
    </style>
</head>
<body>

    <% 
        int myId = -1;
        if (session.getAttribute("acc") == null) {
            response.sendRedirect("dangnhap.jsp");
            return;
        } else {
            Object obj = session.getAttribute("acc");
            if (obj instanceof NguoiDung) {
                NguoiDung user = (NguoiDung) obj;
                myId = user.getMaNguoiDung(); 
            }
        }
    %>

    <jsp:include page="headerdadangnhap.jsp"></jsp:include>

    <div class="container-fluid mt-3">
        <div class="row justify-content-center">
            
            <div class="col-lg-3 d-none d-lg-block">
                <div class="list-group shadow-sm rounded-4 border-0 position-fixed" style="width: inherit; max-width: 23%;">
                    <a href="TrangChuDaDangNhapController" class="list-group-item list-group-item-action fw-bold border-0 py-3 active"><i class="bi bi-newspaper me-2"></i> Bảng tin</a>
                    <a href="SuKienController" class="list-group-item list-group-item-action border-0 py-3"><i class="bi bi-calendar-event me-2"></i> Sự kiện sắp tới</a>
                    <a href="CLBCuaToiController" class="list-group-item list-group-item-action border-0 py-3"><i class="bi bi-people me-2"></i> Nhóm của tôi</a>
                </div>
            </div>

            <div class="col-lg-6">
                
                <c:if test="${allowPost == true}">
                    <div class="card shadow-sm mb-4">
                        <div class="card-body">
                            <div class="d-flex gap-2 align-items-center post-trigger p-2 rounded" data-bs-toggle="modal" data-bs-target="#dangBaiModal">
                                <img src="https://ui-avatars.com/api/?name=${sessionScope.acc.hoTen}&background=random" class="rounded-circle" width="40" height="40">
                                <div class="form-control rounded-pill bg-light border-0 text-muted" style="cursor: pointer;">
                                    Bạn đang nghĩ gì, ${sessionScope.acc.hoTen}? (Đăng tin CLB)
                                </div>
                            </div>
                            <div class="d-flex border-top mt-3 pt-2 justify-content-around">
                                <button class="btn btn-light btn-sm fw-bold text-muted" data-bs-toggle="modal" data-bs-target="#dangBaiModal"><i class="bi bi-image text-success"></i> Ảnh/Video</button>
                                <button class="btn btn-light btn-sm fw-bold text-muted"><i class="bi bi-emoji-smile text-warning"></i> Cảm xúc</button>
                            </div>
                        </div>
                    </div>
                </c:if>

                <c:if test="${allowPost == false}">
                    <div class="alert alert-light shadow-sm mb-4 border-0 text-center py-4 bg-white rounded-3">
                        <h5 class="fw-bold text-primary mb-1">👋 Xin chào ${sessionScope.acc.hoTen}!</h5>
                        <p class="text-muted small mb-0">Chúc bạn có một ngày hoạt động thật năng nổ.</p>
                    </div>
                </c:if>
                <%
                    ArrayList<BaiViet> ds = (ArrayList<BaiViet>) request.getAttribute("dsBaiViet");
                    if (ds != null && !ds.isEmpty()) {
                        for (BaiViet b : ds) {
                %>
                    <div class="card mb-4 shadow-sm" id="post-<%= b.getMaBaiViet() %>">
                        <div class="card-body pb-0">
                            <div class="d-flex align-items-center mb-3">
                                <img src="https://ui-avatars.com/api/?name=<%= b.getTenCLB() %>&background=random&color=fff" class="rounded-circle me-2" width="45" height="45">
                                <div>
                                    <h6 class="mb-0 fw-bold"><%= b.getTenCLB() %></h6>
                                    <small class="text-muted"><%= b.getNgayDang() %> <i class="bi bi-dot"></i> <i class="bi bi-globe"></i></small>
                                </div>
                            </div>
                            
                            <h5 class="fw-bold mb-2"><%= b.getTieuDe() %></h5>
                            <p class="card-text"><%= b.getNoiDung() %></p>
                        </div>

                        <% if (b.getDanhSachAnh() != null && !b.getDanhSachAnh().isEmpty()) { 
                                String carouselId = "carousel-" + b.getMaBaiViet(); %>
                            <div id="<%= carouselId %>" class="carousel slide mb-3 bg-light" data-bs-ride="carousel">
                                <div class="carousel-inner">
                                    <% ArrayList<String> listAnh = b.getDanhSachAnh();
                                       for (int i = 0; i < listAnh.size(); i++) {
                                            String imgLink = listAnh.get(i);
                                            String activeClass = (i == 0) ? "active" : ""; %>
                                        <div class="carousel-item <%= activeClass %>">
                                            <img src="images/<%= imgLink %>" class="d-block w-100 carousel-img-custom" alt="Ảnh bài viết">
                                        </div>
                                    <% } %>
                                </div>
                                <% if (listAnh.size() > 1) { %>
                                    <button class="carousel-control-prev" type="button" data-bs-target="#<%= carouselId %>" data-bs-slide="prev">
                                        <span class="carousel-control-prev-icon" aria-hidden="true"></span>
                                    </button>
                                    <button class="carousel-control-next" type="button" data-bs-target="#<%= carouselId %>" data-bs-slide="next">
                                        <span class="carousel-control-next-icon" aria-hidden="true"></span>
                                    </button>
                                <% } %>
                            </div>
                        <% } %>

                        <div class="card-body pt-0">
                            <div class="d-flex justify-content-between text-muted small mb-2 px-1">
                                <span id="like-count-<%= b.getMaBaiViet() %>">
                                    <i class="bi bi-hand-thumbs-up-fill text-primary"></i> <%= b.getSoLuongLike() %> thích
                                </span>
                                <span><%= b.getDanhSachBinhLuan().size() %> bình luận</span>
                            </div>

                            <div class="d-flex border-top pt-2">
                                <button class="btn btn-light flex-grow-1 fw-bold <%= b.isDaLike() ? "text-primary" : "text-muted" %>" 
                                        onclick="bamLike(<%= b.getMaBaiViet() %>, this)">
                                    <i class="bi bi-hand-thumbs-up"></i> Thích
                                </button>
                                
                                <button class="btn btn-light flex-grow-1 text-muted fw-bold" type="button" data-bs-toggle="collapse" data-bs-target="#box-comment-<%= b.getMaBaiViet() %>">
                                    <i class="bi bi-chat"></i> Bình luận
                                </button>
                                
                                <button class="btn btn-light flex-grow-1 text-muted fw-bold"><i class="bi bi-share"></i> Chia sẻ</button>
                            </div>

                            <div class="collapse mt-3" id="box-comment-<%= b.getMaBaiViet() %>">
                                <div class="bg-light p-3 rounded mb-2 comment-scroll" style="max-height: 250px; overflow-y: auto;">
                                    <% 
                                    if(b.getDanhSachBinhLuan() != null && !b.getDanhSachBinhLuan().isEmpty()) {
                                        for(BinhLuan bl : b.getDanhSachBinhLuan()) { 
                                    %>
                                        <div class="d-flex mb-3 group-comment position-relative align-items-start">
                                            <img src="https://ui-avatars.com/api/?name=<%= bl.getTenNguoiBinhLuan() %>&background=random&size=32" class="rounded-circle me-2 mt-1" width="32" height="32">
                                            
                                            <div class="w-100">
                                                <div class="d-flex align-items-center">
                                                    <div class="bg-white p-2 px-3 rounded-4 shadow-sm d-inline-block">
                                                        <div class="fw-bold small"><%= bl.getTenNguoiBinhLuan() %></div>
                                                        <div class="text-dark small" id="content-bl-<%= bl.getMaBinhLuan() %>"><%= bl.getNoiDung() %></div>
                                                    </div>

                                                    <% if (bl.getMaNguoiDung() == myId) { %>
                                                <div class="dropdown ms-2">
                                                    <div class="btn-options-comment" data-bs-toggle="dropdown" aria-expanded="false">
                                                        <i class="bi bi-three-dots"></i>
                                                    </div>
                                                    
                                                    <ul class="dropdown-menu shadow border-0 p-1" style="min-width: auto;">
                                                        <li class="d-flex gap-1">
                                                            <a class="btn btn-sm btn-light text-primary py-1 px-2" href="#" 
                                                               onclick="openEditModal(<%= bl.getMaBinhLuan() %>, '<%= bl.getNoiDung() %>', <%= b.getMaBaiViet() %>); return false;"
                                                               title="Sửa">
                                                               <i class="bi bi-pencil-square"></i>
                                                            </a>
                                            
                                                            <a class="btn btn-sm btn-light text-danger py-1 px-2" 
                                                               href="BinhLuanController?action=xoa&idBL=<%= bl.getMaBinhLuan() %>&maBaiViet=<%= b.getMaBaiViet() %>"
                                                               title="Xóa" onclick="return confirm('Bạn chắc chắn muốn xóa bình luận này?');">
                                                               <i class="bi bi-trash3-fill"></i>
                                                            </a>
                                                        </li>
                                                    </ul>
                                                </div>
                                            <% } %>
                                                </div>

                                                <div class="ms-2 mt-1">
                                                    <span class="time-text me-3"><%= TimeUtils.getThoiGianTuongDoi(bl.getNgayBinhLuan()) %></span>
                                                    <span class="reply-text" onclick="focusInputComment(<%= b.getMaBaiViet() %>)">Trả lời</span>
                                                </div>
                                            </div>
                                        </div>
                                    <%  } 
                                    } else { %>
                                        <p class="text-center text-muted small fst-italic mb-0">Chưa có bình luận nào. Hãy là người đầu tiên!</p>
                                    <% } %>
                                </div>

                                <form action="BinhLuanController" method="post" class="d-flex gap-2 align-items-center">
                                    <img src="https://ui-avatars.com/api/?name=${sessionScope.acc.hoTen}&background=random" class="rounded-circle" width="32" height="32">
                                    <input type="hidden" name="maBaiViet" value="<%= b.getMaBaiViet() %>">
                                    <input type="text" id="input-bl-<%= b.getMaBaiViet() %>" name="noiDung" class="form-control form-control-sm rounded-pill bg-light" placeholder="Viết bình luận..." required>
                                    <button type="submit" class="btn btn-primary btn-sm rounded-circle"><i class="bi bi-send-fill"></i></button>
                                </form>
                            </div>
                        </div>
                    </div>
                <%      } 
                    } else { %>
                    <div class="alert alert-info text-center rounded-4 shadow-sm">
                        Hiện chưa có bài viết nào được hiển thị.
                    </div>
                <% } %>
            </div>

            <div class="col-lg-3 d-none d-lg-block">
                </div>

        </div>
    </div>

    <div class="modal fade" id="editCommentModal" tabindex="-1" aria-hidden="true">
        <div class="modal-dialog modal-dialog-centered">
            <div class="modal-content">
                <div class="modal-header py-2">
                    <h6 class="modal-title fw-bold">Chỉnh sửa bình luận</h6>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                
                <form action="BinhLuanController" method="post">
                    <div class="modal-body">
                        <input type="hidden" name="action" value="sua">
                        <input type="hidden" name="maBaiViet" id="edit-maBaiViet">
                        <input type="hidden" name="idBL" id="edit-maBL">
                        <textarea name="noiDungMoi" id="edit-noiDung" class="form-control" rows="3" required></textarea>
                    </div>
                    <div class="modal-footer py-1">
                        <button type="button" class="btn btn-secondary btn-sm" data-bs-dismiss="modal">Hủy</button>
                        <button type="submit" class="btn btn-primary btn-sm">Lưu thay đổi</button>
                    </div>
                </form>
                
            </div>
        </div>
    </div>

    <div class="modal fade" id="dangBaiModal" tabindex="-1" aria-hidden="true">
        <div class="modal-dialog modal-lg modal-dialog-centered">
            <div class="modal-content">
                
                <div class="modal-header border-bottom-0 pb-0">
                    <h5 class="modal-title fw-bold">Tạo bài viết</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
    
                <div class="modal-body">
                    <form action="DangBaiController" method="post" enctype="multipart/form-data">
                        
                        <div class="d-flex align-items-center mb-3">
                            <img src="https://ui-avatars.com/api/?name=${sessionScope.acc.hoTen}&background=random&color=fff" 
                                 class="rounded-circle me-2" width="45" height="45">
                            <div>
                                <h6 class="fw-bold mb-0">${sessionScope.acc.hoTen}</h6>
                                <span class="badge bg-light text-dark border">Thành viên CLB</span>
                            </div>
                        </div>
    
                        <div class="mb-3">
                            <input type="text" name="txtTieuDe" class="form-control fw-bold border-0 fs-5 px-0" 
                                   placeholder="Tiêu đề bài viết..." required style="box-shadow: none;">
                        </div>
    
                        <div class="mb-3">
                            <textarea name="txtNoiDung" class="form-control border-0 px-0" rows="5" 
                                      placeholder="Bạn đang nghĩ gì thế?" required style="box-shadow: none; resize: none;"></textarea>
                        </div>
    
                        <div class="mb-3 border rounded p-3 bg-light">
                            <label class="form-label fw-bold small text-muted">Thêm vào bài viết</label>
                            <input type="file" name="file" class="form-control" multiple accept="image/*">
                        </div>
    
                        <div class="d-grid mt-3">
                            <button type="submit" class="btn btn-primary fw-bold py-2">Đăng bài</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
        
   
    <script>
        // Hàm mở Modal sửa bình luận
        function openEditModal(maBL, noiDungCu, idBaiViet) {
            document.getElementById('edit-maBL').value = maBL;
            document.getElementById('edit-noiDung').value = noiDungCu;
            document.getElementById('edit-maBaiViet').value = idBaiViet;
            
            var myModal = new bootstrap.Modal(document.getElementById('editCommentModal'));
            myModal.show();
        }

        // Hàm focus vào ô bình luận
        function focusInputComment(idBaiViet) {
            document.getElementById('input-bl-' + idBaiViet).focus();
        }

        // Hàm xử lý Like
        function bamLike(idBaiViet, nutBam) {
            fetch('LuotThichController?maBaiViet=' + idBaiViet)
                .then(response => response.text())
                .then(data => {
                    if(data.startsWith("ERROR")) {
                        alert(data.split("|")[1]); 
                        return;
                    }

                    let result = data.split("|");
                    let status = result[0];
                    let soLuongMoi = result[1];

                    let spanCount = document.getElementById('like-count-' + idBaiViet);
                    if (spanCount) {
                        spanCount.innerHTML = '<i class="bi bi-hand-thumbs-up-fill text-primary"></i> ' + soLuongMoi + ' thích';
                    }

                    if (status === "LIKED") {
                        nutBam.classList.add("text-primary");
                        nutBam.classList.remove("text-muted");
                    } else {
                        nutBam.classList.remove("text-primary");
                        nutBam.classList.add("text-muted");
                    }
                })
                .catch(error => console.error('Lỗi:', error));
        }
    </script>
</body>
</html>