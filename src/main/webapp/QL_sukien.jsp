<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Quản lý sự kiện - ${myClub.tenCLB}</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
    
    <style>
        body { background-color: #f8f9fa; font-family: 'Segoe UI', sans-serif; }
        
        /* Thiết kế Card sự kiện */
        .event-card {
            border: none;
            border-radius: 16px;
            transition: all 0.3s ease;
            background: #fff;
            overflow: hidden;
            height: 100%;
        }
        .event-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 10px 25px rgba(0,0,0,0.1) !important;
        }
        
        /* Ô ngày tháng nổi bật */
        .date-badge {
            width: 65px;
            height: 65px;
            background: #fff;
            border-radius: 12px;
            display: flex;
            flex-direction: column;
            align-items: center;
            justify-content: center;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
            position: absolute;
            top: 15px;
            right: 15px;
            z-index: 10;
        }
        .date-month { font-size: 0.75rem; font-weight: 700; text-transform: uppercase; color: #dc3545; }
        .date-day { font-size: 1.6rem; font-weight: 800; line-height: 1; color: #212529; }
        
        /* Tabs điều hướng */
        .nav-pills .nav-link { 
            border-radius: 50px; 
            padding: 10px 25px; 
            font-weight: 600;
            color: #6c757d;
            background: #fff;
            border: 1px solid #dee2e6;
            margin-right: 10px;
        }
        .nav-pills .nav-link.active { 
            background-color: #0d6efd; 
            color: #fff; 
            border-color: #0d6efd;
            box-shadow: 0 4px 10px rgba(13, 110, 253, 0.3);
        }
        
        /* Hình ảnh sự kiện */
        .card-img-top {
            height: 180px;
            object-fit: cover;
            position: relative;
        }
        
        .overlay-status {
            position: absolute;
            bottom: 0;
            left: 0;
            right: 0;
            background: linear-gradient(to top, rgba(0,0,0,0.7), transparent);
            padding: 20px 15px 10px;
            color: white;
        }
    </style>
</head>
<body>

    <jsp:include page="sidebar_header.jsp">
        <jsp:param name="active" value="sukien"/>
    </jsp:include>

    <div class="main-content-wrapper" style="margin-left: 240px; padding: 30px;">
        <div class="container-fluid">
            
            <div class="d-flex justify-content-between align-items-center mb-5">
                <div>
                    <h3 class="fw-bold mb-1 text-dark">Quản lý Sự kiện</h3>
                    <p class="text-muted mb-0">CLB: <strong class="text-primary">${myClub.tenCLB}</strong></p>
                </div>
                <button class="btn btn-primary btn-lg shadow-sm fw-bold rounded-pill px-4" data-bs-toggle="modal" data-bs-target="#addEventModal">
                    <i class="bi bi-plus-lg me-2"></i>Tạo sự kiện
                </button>
            </div>

            <ul class="nav nav-pills mb-4" id="pills-tab" role="tablist">
                <li class="nav-item" role="presentation">
                    <button class="nav-link active" id="upcoming-tab" data-bs-toggle="pill" data-bs-target="#upcoming" type="button">
                        <i class="bi bi-fire me-2"></i>Sắp diễn ra 
                        <span class="badge bg-white text-primary ms-2 rounded-pill">${dsSapDienRa.size()}</span>
                    </button>
                </li>
                <li class="nav-item" role="presentation">
                    <button class="nav-link" id="past-tab" data-bs-toggle="pill" data-bs-target="#past" type="button">
                        <i class="bi bi-archive me-2"></i>Đã kết thúc
                    </button>
                </li>
            </ul>

            <div class="tab-content" id="pills-tabContent">
                
                <div class="tab-pane fade show active" id="upcoming" role="tabpanel">
                    
                    <c:if test="${empty dsSapDienRa}">
                        <div class="text-center py-5 bg-white rounded-4 shadow-sm">
                            <i class="bi bi-calendar-x text-muted opacity-50" style="font-size: 4rem;"></i>
                            <h5 class="text-muted mt-3">Chưa có sự kiện nào sắp tới</h5>
                            <p class="small text-muted">Hãy bấm nút "Tạo sự kiện" để bắt đầu hoạt động nhé!</p>
                        </div>
                    </c:if>

                    <div class="row g-4">
                        <c:forEach items="${dsSapDienRa}" var="sk">
                            <div class="col-md-6 col-xl-4">
                                <div class="card event-card shadow-sm">
                                    <div class="position-relative">
                                        <img src="${empty sk.hinhAnh ? 'https://placehold.co/600x400?text=Event' : 'images/'}${empty sk.hinhAnh ? '' : sk.hinhAnh}" 
                                             class="card-img-top" onerror="this.src='https://placehold.co/600x400?text=No+Image'">
                                        
                                        <div class="date-badge">
                                            <span class="date-month"><fmt:formatDate value="${sk.ngayToChuc}" pattern="MMM"/></span>
                                            <span class="date-day"><fmt:formatDate value="${sk.ngayToChuc}" pattern="dd"/></span>
                                        </div>
                                        
                                        <div class="overlay-status">
                                            <span class="badge bg-success rounded-pill"><i class="bi bi-clock-history me-1"></i>Sắp diễn ra</span>
                                        </div>
                                    </div>
                                    
                                    <div class="card-body p-4 pt-3">
                                        <h5 class="card-title fw-bold text-truncate mb-3" title="${sk.tenSuKien}">${sk.tenSuKien}</h5>
                                        
                                        <div class="d-flex align-items-center mb-2 text-secondary small">
                                            <i class="bi bi-clock me-2 text-primary"></i>
                                            <fmt:formatDate value="${sk.ngayToChuc}" pattern="HH:mm - dd/MM/yyyy"/>
                                        </div>
                                        <div class="d-flex align-items-center mb-3 text-secondary small">
                                            <i class="bi bi-geo-alt-fill me-2 text-danger"></i>
                                            ${sk.diadiem} </div>
                                        
                                        <p class="card-text small text-muted text-truncate">${sk.moTa}</p>
                                    </div>

                                    <div class="card-footer bg-white border-top-0 p-4 pt-0 d-flex justify-content-between align-items-center">
                                        <button class="btn btn-outline-primary btn-sm rounded-pill fw-bold px-3" 
                                                data-bs-toggle="modal" data-bs-target="#checkinModal" 
                                                data-name="${sk.tenSuKien}" data-id="${sk.maSuKien}">
                                            <i class="bi bi-qr-code-scan me-1"></i> Điểm danh
                                        </button>
                                        
                                        <div class="dropdown">
                                            <button class="btn btn-light btn-sm rounded-circle" type="button" data-bs-toggle="dropdown">
                                                <i class="bi bi-three-dots-vertical"></i>
                                            </button>
                                            <ul class="dropdown-menu dropdown-menu-end border-0 shadow">
                                                <li><a class="dropdown-item" href="#"><i class="bi bi-pencil me-2 text-primary"></i>Chỉnh sửa</a></li>
                                                <li>
                                                    <a class="dropdown-item text-danger" href="XoaSuKienController?id=${sk.maSuKien}&maCLB=${myClub.maCLB}" 
                                                       onclick="return confirm('Bạn chắc chắn muốn xóa sự kiện này?')">
                                                        <i class="bi bi-trash me-2"></i>Xóa sự kiện
                                                    </a>
                                                </li>
                                            </ul>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </c:forEach>
                    </div>
                </div>

                <div class="tab-pane fade" id="past" role="tabpanel">
                    <c:if test="${empty dsDaKetThuc}">
                        <div class="alert alert-light text-center border-0 bg-white shadow-sm rounded-4">Không có dữ liệu lịch sử.</div>
                    </c:if>
                    
                    <div class="list-group shadow-sm rounded-4">
                        <c:forEach items="${dsDaKetThuc}" var="sk">
                            <div class="list-group-item list-group-item-action p-3 border-0 border-bottom d-flex align-items-center">
                                <div class="text-center me-4 text-muted opacity-50" style="width: 60px;">
                                    <div class="small fw-bold text-uppercase"><fmt:formatDate value="${sk.ngayToChuc}" pattern="MMM"/></div>
                                    <div class="h3 fw-bold mb-0"><fmt:formatDate value="${sk.ngayToChuc}" pattern="dd"/></div>
                                </div>
                                <div class="flex-grow-1">
                                    <h6 class="mb-1 fw-bold text-secondary text-decoration-line-through">${sk.tenSuKien}</h6>
                                    <small class="text-muted"><i class="bi bi-geo-alt me-1"></i>${sk.diadiem}</small>
                                </div>
                                <div class="text-end">
                                    <span class="badge bg-secondary rounded-pill">Đã kết thúc</span>
                                    <a href="XoaSuKienController?id=${sk.maSuKien}&maCLB=${myClub.maCLB}" 
                                       class="btn btn-sm btn-link text-danger ms-2" title="Xóa lịch sử"
                                       onclick="return confirm('Xóa vĩnh viễn sự kiện này?')">
                                        <i class="bi bi-trash"></i>
                                    </a>
                                </div>
                            </div>
                        </c:forEach>
                    </div>
                </div>

            </div>
        </div>
    </div>

    <div class="modal fade" id="addEventModal" tabindex="-1" data-bs-backdrop="static">
        <div class="modal-dialog modal-lg modal-dialog-centered">
            <div class="modal-content border-0 shadow-lg rounded-4">
                <div class="modal-header bg-primary text-white rounded-top-4">
                    <h5 class="modal-title fw-bold"><i class="bi bi-calendar-plus me-2"></i>Tạo sự kiện mới</h5>
                    <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body p-4">
                    <form action="TaoSuKienController" method="post" enctype="multipart/form-data">
                        <input type="hidden" name="maCLB" value="${myClub.maCLB}">
                        <div class="row g-3">
                            <div class="col-12">
                                <label class="form-label fw-bold text-secondary small text-uppercase">Tên sự kiện</label>
                                <input type="text" class="form-control form-control-lg bg-light" name="tenSuKien" required placeholder="VD: Workshop Kỹ năng mềm...">
                            </div>
                            <div class="col-md-6">
                                <label class="form-label fw-bold text-secondary small text-uppercase">Bắt đầu</label>
                                <input type="datetime-local" class="form-control bg-light" name="thoiGianBatDau" required>
                            </div>
                            <div class="col-md-6">
                                <label class="form-label fw-bold text-secondary small text-uppercase">Kết thúc</label>
                                <input type="datetime-local" class="form-control bg-light" name="thoiGianKetThuc">
                            </div>
                            <div class="col-12">
                                <label class="form-label fw-bold text-secondary small text-uppercase">Địa điểm</label>
                                <div class="input-group">
                                    <span class="input-group-text bg-light border-end-0"><i class="bi bi-geo-alt text-danger"></i></span>
                                    <input type="text" class="form-control bg-light border-start-0" name="diadiem" required placeholder="VD: Phòng A101, Hội trường...">
                                </div>
                            </div>
                            <div class="col-12">
                                <label class="form-label fw-bold text-secondary small text-uppercase">Mô tả chi tiết</label>
                                <textarea class="form-control bg-light" name="moTa" rows="3" placeholder="Nội dung sự kiện..."></textarea>
                            </div>
                            <div class="col-12">
                                <label class="form-label fw-bold text-secondary small text-uppercase">Ảnh bìa (Poster)</label>
                                <input type="file" class="form-control" name="file" accept="image/*">
                            </div>
                        </div>
                        <div class="d-flex justify-content-end gap-2 mt-4 pt-3 border-top">
                            <button type="button" class="btn btn-light px-4 fw-bold" data-bs-dismiss="modal">Hủy</button>
                            <button type="submit" class="btn btn-primary px-4 fw-bold shadow-sm">Lưu sự kiện</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>

    <div class="modal fade" id="checkinModal" tabindex="-1">
        <div class="modal-dialog modal-dialog-centered">
            <div class="modal-content border-0 shadow rounded-4">
                <div class="modal-header border-bottom-0 pb-0">
                    <div>
                        <h5 class="modal-title fw-bold">Điểm danh tham gia</h5>
                        <div class="text-primary small fw-bold" id="eventNameCheckin">...</div>
                    </div>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body text-center py-5">
                    <div class="spinner-border text-primary mb-3" role="status"></div>
                    <p class="text-muted mb-0">Đang tải danh sách thành viên...</p>
                </div>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        // Script truyền tên sự kiện vào Modal Điểm Danh
        const checkinModal = document.getElementById('checkinModal')
        checkinModal.addEventListener('show.bs.modal', event => {
            const button = event.relatedTarget
            const name = button.getAttribute('data-name')
            checkinModal.querySelector('#eventNameCheckin').textContent = name
        })
    </script>
</body>
</html>