<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Đăng ký thành lập CLB</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

    <jsp:include page="headerdadangnhap.jsp"></jsp:include>

    <div class="container mt-5 pt-4">
        <div class="row justify-content-center">
            <div class="col-md-8">
                <div class="card shadow-sm border-0 rounded-4">
                    <div class="card-header bg-white border-bottom-0 pt-4 px-4">
                        <h4 class="fw-bold text-primary"><i class="bi bi-stars"></i> Đăng ký thành lập Câu Lạc Bộ mới</h4>
                        <p class="text-muted small">Hãy điền thông tin chi tiết để Ban quản lý nhà trường xét duyệt CLB của bạn.</p>
                    </div>
                    <div class="card-body px-4 pb-4">
                        
                        <c:if test="${not empty errorMsg}">
                            <div class="alert alert-danger">${errorMsg}</div>
                        </c:if>

                        <form action="TaoCLBMoiController" method="post">
                            <div class="mb-3">
                                <label class="form-label fw-bold">Tên Câu Lạc Bộ <span class="text-danger">*</span></label>
                                <input type="text" name="tenCLB" class="form-control" placeholder="Ví dụ: CLB Guitar, CLB Tin học..." required>
                            </div>

                            <div class="row">
                                <div class="col-md-6 mb-3">
                                    <label class="form-label fw-bold">Lĩnh vực hoạt động</label>
                                    <select name="loaiCLB" class="form-select">
                                        <option value="HocThuat">Học thuật / Nghiên cứu</option>
                                        <option value="VanNghe">Văn hóa / Văn nghệ</option>
                                        <option value="TheThao">Thể dục / Thể thao</option>
                                        <option value="TinhNguyen">Tình nguyện / Xã hội</option>
                                        <option value="Khac">Khác</option>
                                    </select>
                                </div>
                                <div class="col-md-6 mb-3">
                                    <label class="form-label fw-bold">Chủ nhiệm (Bạn)</label>
                                    <input type="text" class="form-control bg-light" value="${sessionScope.acc.hoTen}" readonly>
                                </div>
                            </div>

                            <div class="mb-3">
                                <label class="form-label fw-bold">Mô tả ngắn về CLB</label>
                                <textarea name="moTa" class="form-control" rows="3" placeholder="Mục tiêu, tầm nhìn, sứ mệnh..."></textarea>
                            </div>

                            <div class="mb-3">
                                <label class="form-label fw-bold">Lý do thành lập & Kế hoạch sơ bộ <span class="text-danger">*</span></label>
                                <textarea name="lyDo" class="form-control" rows="5" required placeholder="Tại sao nhà trường nên duyệt CLB này? Kế hoạch hoạt động trong 6 tháng tới?"></textarea>
                            </div>

                            <div class="d-grid gap-2 d-md-flex justify-content-md-end mt-4">
                                <a href="trangchudadangnhap.jsp" class="btn btn-light me-2">Hủy bỏ</a>
                                <button type="submit" class="btn btn-primary px-4 fw-bold">Gửi đơn đăng ký</button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>

</body>
</html>