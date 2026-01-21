<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<c:set var="countPending" value="0" />
<c:forEach items="${dsCLB}" var="c">
    <c:if test="${c.trangThai == 'ChoDuyet'}">
        <c:set var="countPending" value="${countPending + 1}" />
    </c:if>
</c:forEach>

<!DOCTYPE html>
<html>
<head>
    <title>Admin - Quản lý CLB</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css" rel="stylesheet">
    <style>
        .nav-tabs .nav-link { color: #64748b; font-weight: 600; border: none; border-bottom: 2px solid transparent; padding: 12px 20px; }
        .nav-tabs .nav-link.active { color: #0d6efd; border-bottom: 2px solid #0d6efd; background: none; }
        .nav-tabs .nav-link:hover { color: #0d6efd; }
        .badge-notify { position: relative; top: -2px; margin-left: 5px; }
    </style>
</head>
<body>

    <jsp:include page="admin_sidebar.jsp">
        <jsp:param name="active" value="clb"/>
    </jsp:include>

    <div class="main-content-wrapper" style="padding-bottom: 100px;">
        
        <div class="d-flex justify-content-between align-items-center mb-4">
            <div>
                <h3 class="fw-bold mb-1" style="color: #1e293b;">Quản lý Câu Lạc Bộ</h3>
                <p class="text-muted small mb-0">Hệ thống quản lý CLB sinh viên</p>
            </div>
            <button class="btn btn-primary shadow-sm" data-bs-toggle="modal" data-bs-target="#addClubModal">
                <i class="bi bi-plus-lg"></i> Thêm CLB mới
            </button>
        </div>

        <div class="card border-0 shadow-sm rounded-4 overflow-hidden mb-4">
            <div class="card-header bg-white border-bottom p-0 px-3">
                <ul class="nav nav-tabs" id="clbTabs" role="tablist">
                    <li class="nav-item" role="presentation">
                        <button class="nav-link active" id="list-tab" data-bs-toggle="tab" data-bs-target="#list-pane" type="button" role="tab">
                            <i class="bi bi-list-ul me-2"></i> Danh sách CLB
                        </button>
                    </li>
                    <li class="nav-item" role="presentation">
                        <button class="nav-link" id="request-tab" data-bs-toggle="tab" data-bs-target="#request-pane" type="button" role="tab">
                            <i class="bi bi-hourglass-split me-2"></i> Yêu cầu duyệt
                            <c:if test="${countPending > 0}">
                                <span class="badge bg-danger rounded-pill badge-notify">${countPending}</span>
                            </c:if>
                        </button>
                    </li>
                </ul>
            </div>

            <div class="card-body p-0">
                <div class="tab-content" id="clbTabsContent">
                    
                    <div class="tab-pane fade show active" id="list-pane" role="tabpanel">
                        <div class="p-3 border-bottom bg-light bg-opacity-25">
                            <div class="row g-2">
                                <div class="col-md-4">
								    <form action="AdminQuanLyCLBController" method="get">
								        <div class="input-group">
								            <span class="input-group-text bg-white border-end-0">
								                <i class="bi bi-search text-muted"></i>
								            </span>
								            <input type="text" name="txtSearch" class="form-control border-start-0 ps-0" 
								                   placeholder="Tìm tên CLB..." value="${param.txtSearch}">
								            <button type="submit" class="btn btn-primary">Tìm</button>
								        </div>
								    </form>
								</div>
                                <div class="col-md-3">
                                    <select class="form-select">
                                        <option value="">Tất cả</option>
                                        <option value="1">Đang hoạt động</option>
                                        <option value="0">Đã khóa</option>
                                    </select>
                                </div>
                            </div>
                        </div>

                        <div class="table-responsive">
                            <table class="table table-hover align-middle mb-0">
                                <thead class="bg-light">
                                    <tr class="text-secondary small text-uppercase">
                                        <th class="ps-4 py-3">CLB</th>
                                        <th>Chủ nhiệm</th>
                                        <th>Ngày tạo</th>
                                        <th class="text-center">Trạng thái</th>
                                        <th class="text-end pe-4">Hành động</th>
                                    </tr>
                                </thead>
                                <tbody>
								    <c:forEach items="${dsCLB}" var="c">
								        <c:if test="${c.trangThai != 'ChoDuyet'}">
								            <tr>
								                <td class="ps-4">
								                    <div class="d-flex align-items-center">
								                        <div class="bg-primary bg-opacity-10 text-primary rounded-3 d-flex justify-content-center align-items-center me-3" 
								                             style="width: 40px; height: 40px; font-size: 1.2rem;">
								                            <i class="bi bi-people-fill"></i>
								                        </div>
								                        <div>
								                            <div class="fw-bold text-dark">${c.tenCLB}</div>
								                            <small class="text-muted">ID: #${c.maCLB}</small>
								                        </div>
								                    </div>
								                </td>
								                <td><i class="bi bi-person-circle text-muted"></i> ID: ${c.maChuNhiem}</td>
								                <td class="text-muted">${c.ngayThanhLap}</td>
								                
								                <td class="text-center">
								                    <c:choose>
								                        <c:when test="${c.trangThai == '1'}">
								                            <span class="badge rounded-pill bg-success bg-opacity-10 text-success border border-success px-3">
								                                <i class="bi bi-check-circle-fill"></i> Hoạt động
								                            </span>
								                        </c:when>
								                        <c:otherwise>
								                            <span class="badge rounded-pill bg-danger bg-opacity-10 text-danger border border-danger px-3">
								                                <i class="bi bi-lock-fill"></i> Đã khóa
								                            </span>
								                        </c:otherwise>
								                    </c:choose>
								                </td>
								
								                <td class="text-end pe-4">
								                    <div class="dropdown">
								                        <button class="btn btn-link text-secondary p-0" type="button" data-bs-toggle="dropdown">
								                            <i class="bi bi-three-dots-vertical"></i>
								                        </button>
								                        <ul class="dropdown-menu dropdown-menu-end border-0 shadow">
								                            <li>
								                                <a class="dropdown-item" href="#" onclick="openEditModal('${c.maCLB}', '${c.tenCLB}', '${c.maChuNhiem}', '${c.moTa}')">
								                                    <i class="bi bi-pencil-square text-primary me-2"></i> Chỉnh sửa
								                                </a>
								                            </li>
								                            <li><hr class="dropdown-divider"></li>
								                            
								                            <c:choose>
								                                <c:when test="${c.trangThai == '1'}">
								                                    <li>
								                                        <a class="dropdown-item text-danger" href="AdminQuanLyCLBController?action=khoa&id=${c.maCLB}" 
								                                           onclick="return confirm('Bạn chắc chắn muốn KHÓA hoạt động CLB này?')">
								                                            <i class="bi bi-lock-fill me-2"></i> Khóa hoạt động
								                                        </a>
								                                    </li>
								                                </c:when>
								                                <c:otherwise>
								                                    <li>
								                                        <a class="dropdown-item text-success fw-bold" href="AdminQuanLyCLBController?action=mokhoa&id=${c.maCLB}" 
								                                           onclick="return confirm('MỞ KHÓA cho CLB này hoạt động lại?')">
								                                            <i class="bi bi-unlock-fill me-2"></i> Mở khóa
								                                        </a>
								                                    </li>
								                                </c:otherwise>
								                            </c:choose>
								                        </ul>
								                    </div>
								                </td>
								            </tr>
								        </c:if>
								    </c:forEach>
								    
								    <c:if test="${empty dsCLB}">
								        <tr><td colspan="5" class="text-center py-4 text-muted">Không có dữ liệu.</td></tr>
								    </c:if>
								</tbody>
                            </table>
                        </div>
                    </div>

                    <div class="tab-pane fade" id="request-pane" role="tabpanel">
                        <c:if test="${countPending == 0}">
                            <div class="text-center py-5">
                                <div class="mb-3 text-muted"><i class="bi bi-check2-circle" style="font-size: 3rem;"></i></div>
                                <h5 class="text-muted">Không có yêu cầu nào đang chờ duyệt</h5>
                                <p class="small text-muted">Tất cả các câu lạc bộ đã được xử lý.</p>
                            </div>
                        </c:if>

                        <c:if test="${countPending > 0}">
                            <div class="table-responsive">
                                <table class="table table-hover align-middle mb-0">
                                    <thead class="bg-warning bg-opacity-10">
                                        <tr class="text-secondary small text-uppercase">
                                            <th class="ps-4 py-3">Thông tin Đăng ký</th>
                                            <th>Người đăng ký</th>
                                            <th>Ngày gửi</th>
                                            <th class="text-end pe-4">Xử lý</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <c:forEach items="${dsCLB}" var="c">
                                            <c:if test="${c.trangThai == 'ChoDuyet'}">
                                                <tr>
                                                    <td class="ps-4">
                                                        <div class="fw-bold text-dark mb-1" style="font-size: 1.1rem;">${c.tenCLB}</div>
                                                        <div class="text-muted small fst-italic">"${c.moTa}"</div>
                                                    </td>
                                                    <td>
                                                        <div class="d-flex align-items-center">
                                                            <div class="bg-light rounded-circle me-2 d-flex justify-content-center align-items-center" style="width: 35px; height: 35px;">
                                                                <i class="bi bi-person"></i>
                                                            </div>
                                                            <div>
                                                                <div class="fw-bold">ID: ${c.maChuNhiem}</div>
                                                                <div class="small text-muted">Sinh viên</div>
                                                            </div>
                                                        </div>
                                                    </td>
                                                    <td class="text-muted">${c.ngayThanhLap}</td>
                                                    <td class="text-end pe-4">
                                                        <div class="d-flex justify-content-end gap-2">
                                                            <a href="AdminQuanLyCLBController?action=duyet&id=${c.maCLB}" 
                                                               class="btn btn-success btn-sm d-flex align-items-center fw-bold"
                                                               onclick="return confirm('Xác nhận DUYỆT cho CLB này thành lập?')">
                                                                <i class="bi bi-check-lg me-1"></i> Duyệt
                                                            </a>
                                                            <a href="AdminQuanLyCLBController?action=khoa&id=${c.maCLB}" 
                                                               class="btn btn-outline-danger btn-sm d-flex align-items-center"
                                                               onclick="return confirm('Bạn muốn TỪ CHỐI yêu cầu này?')">
                                                                <i class="bi bi-x-lg me-1"></i> Từ chối
                                                            </a>
                                                        </div>
                                                    </td>
                                                </tr>
                                            </c:if>
                                        </c:forEach>
                                    </tbody>
                                </table>
                            </div>
                        </c:if>
                    </div>

                </div>
            </div>
        </div> 
    </div>

    <div class="modal fade" id="addClubModal" tabindex="-1" aria-hidden="true">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title fw-bold text-primary">Thêm Câu Lạc Bộ Mới</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <form action="AdminQuanLyCLBController" method="post">
                    <div class="modal-body">
                        <input type="hidden" name="action" value="add">
                        <div class="mb-3">
                            <label class="form-label fw-bold">Tên CLB</label>
                            <input type="text" name="tenCLB" class="form-control" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label fw-bold">Mã Chủ nhiệm</label>
                            <input type="number" name="maChuNhiem" class="form-control" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label fw-bold">Mô tả</label>
                            <textarea name="moTa" class="form-control" rows="3"></textarea>
                        </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Hủy</button>
                        <button type="submit" class="btn btn-primary">Thêm mới</button>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <div class="modal fade" id="editClubModal" tabindex="-1" aria-hidden="true">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title fw-bold text-primary">Cập nhật CLB</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <form action="AdminQuanLyCLBController" method="post">
                    <div class="modal-body">
                        <input type="hidden" name="action" value="edit">
                        <input type="hidden" name="maCLB" id="edit_maCLB">
                        <div class="mb-3">
                            <label class="form-label fw-bold">Tên CLB</label>
                            <input type="text" name="tenCLB" id="edit_tenCLB" class="form-control" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label fw-bold">Mã Chủ nhiệm</label>
                            <input type="number" name="maChuNhiem" id="edit_maChuNhiem" class="form-control" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label fw-bold">Mô tả</label>
                            <textarea name="moTa" id="edit_moTa" class="form-control" rows="3"></textarea>
                        </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Hủy</button>
                        <button type="submit" class="btn btn-primary">Lưu thay đổi</button>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        function openEditModal(maCLB, tenCLB, maChuNhiem, moTa) {
            document.getElementById('edit_maCLB').value = maCLB;
            document.getElementById('edit_tenCLB').value = tenCLB;
            document.getElementById('edit_maChuNhiem').value = maChuNhiem;
            document.getElementById('edit_moTa').value = moTa;
            var myModal = new bootstrap.Modal(document.getElementById('editClubModal'));
            myModal.show();
        }
    </script>
</body>
</html>