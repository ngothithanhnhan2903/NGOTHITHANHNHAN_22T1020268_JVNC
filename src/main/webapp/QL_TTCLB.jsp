<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Cập nhật thông tin CLB</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
    
    <style>
        /* --- TÙY CHỈNH CHUNG --- */
        body {
            background-color: #f8f9fa; /* Nền trang xám nhạt */
        }
        .form-section { 
            background: #fff; 
            border-radius: 16px; /* Bo góc nhiều hơn */
            padding: 35px; 
            margin-bottom: 30px; 
            box-shadow: 0 0.125rem 0.25rem rgba(0, 0, 0, 0.075); /* Bóng đổ nhẹ */
            border: 1px solid rgba(0,0,0,.05);
        }
        .section-title { 
            color: #0d6efd; 
            font-size: 1.35rem; 
            font-weight: 600; 
            margin-bottom: 25px; 
            padding-bottom: 15px;
            border-bottom: 2px solid #f0f2f5;
        }
        .form-label { 
            font-weight: 600; 
            color: #343a40; 
            font-size: 0.95rem; 
            margin-bottom: 0.75rem; 
        }
        .required { color: #dc3545; margin-left: 3px; }
        
        /* --- UPLOAD ZONE ĐẸP HƠN --- */
        .upload-zone { 
            border: 2px dashed #dee2e6; /* Viền nét đứt đậm hơn */
            border-radius: 12px; 
            padding: 30px 20px; 
            text-align: center; 
            cursor: pointer; 
            background: #fff; 
            height: 100%; 
            display: flex; 
            flex-direction: column; 
            justify-content: center; 
            align-items: center; 
            min-height: 250px; /* Tăng chiều cao tối thiểu */
            transition: all 0.3s ease;
            position: relative;
            overflow: hidden;
        }
        .upload-zone:hover { 
            border-color: #0d6efd; 
            background: #f1f8ff; /* Nền xanh nhạt khi hover */
            box-shadow: 0 .5rem 1rem rgba(0,0,0,.05);
        }
        
        /* --- KÍCH THƯỚC ẢNH PREVIEW --- */
        /* Ảnh Logo */
        .preview-logo-img { 
            width: 180px;   /* Tăng kích thước */
            height: 180px; 
            object-fit: contain; 
            border-radius: 12px;
            margin-bottom: 20px;
            border: 1px solid #f0f0f0;
            padding: 5px;
            background: #fff;
        }

        /* Ảnh Bìa */
        .preview-cover-img { 
            width: 100%; 
            height: 280px;  /* Tăng chiều cao */
            object-fit: cover; 
            border-radius: 12px;
            margin-bottom: 20px;
            box-shadow: 0 .25rem .5rem rgba(0,0,0,.05);
        }
        
        /* Placeholder cho Logo */
        .preview-placeholder-img {
             width: 120px; 
             height: 120px; 
             object-fit: contain; 
             opacity: 0.3; 
             margin-bottom: 20px;
        }
        /* Icon placeholder cho Ảnh Bìa */
        .cover-placeholder-icon {
            font-size: 5rem; /* Icon to */
            color: #ced4da;
            margin-bottom: 20px;
        }
        .small-text {
            font-size: 0.875rem;
            color: #6c757d;
        }
        
        /* ---------------------------------------- */
        
        /* Input Styling */
        .form-control, .form-select { 
            padding: 0.75rem 1rem; 
            border-color: #ced4da; 
            border-radius: 8px; 
            font-size: 1rem;
            transition: border-color 0.15s ease-in-out, box-shadow 0.15s ease-in-out;
        }
        .form-control:focus, .form-select:focus { 
            border-color: #86b7fe; 
            box-shadow: 0 0 0 4px rgba(13, 110, 253, 0.15); 
        }
        
        /* Social Media Inputs */
        .input-group-text { 
            background-color: #f8f9fa; 
            border-right: 0; 
            min-width: 150px; 
            justify-content: flex-start; 
            font-weight: 600;
            color: #495057;
            border-top-left-radius: 8px;
            border-bottom-left-radius: 8px;
        }
        .form-control-social { border-left: 0; }
        
        /* Action Bar */
        .action-bar { 
            position: fixed; 
            bottom: 0; 
            right: 0; 
            left: 240px; 
            background: #fff; 
            padding: 20px 40px; 
            border-top: 1px solid #dee2e6; 
            z-index: 1030; 
            display: flex; 
            justify-content: flex-end; 
            align-items: center; 
            gap: 20px;
            box-shadow: 0 -0.125rem 0.25rem rgba(0, 0, 0, 0.075);
        }
        .btn-save { 
            background-color: #0d6efd; /* Nút lưu màu xanh chủ đạo */
            border: none; 
            color: #fff; 
            font-weight: 600; 
            padding: 0.75rem 1.5rem;
            border-radius: 8px;
            transition: all 0.2s;
        }
        .btn-save:hover {
            background-color: #0b5ed7;
            box-shadow: 0 .25rem .5rem rgba(13, 110, 253, .3);
        }
        .btn-back {
            color: #6c757d;
            font-weight: 600;
            text-decoration: none;
            transition: color 0.2s;
        }
        .btn-back:hover {
            color: #343a40;
        }
        
        @media (max-width: 768px) { .action-bar { left: 0; padding: 15px 20px; } }
    </style>
</head>
<body>

    <jsp:include page="sidebar_header.jsp">
        <jsp:param name="active" value="thongtin"/>
    </jsp:include>

    <div class="main-content-wrapper">
        
        <form action="ThongtinCLBController" method="post" enctype="multipart/form-data">
            <input type="hidden" name="maCLB" value="${myClub.maCLB}">

            <div class="form-section">
                <h5 class="section-title"><i class="bi bi-info-circle-fill me-2"></i>Thông tin cơ bản</h5>
                
                <div class="row mb-5">
                    <div class="col-lg-4 mb-4 mb-lg-0">
                        <label class="form-label">Logo Câu Lạc Bộ <span class="required">*</span></label>
                        <div class="upload-zone" onclick="document.getElementById('fileLogo').click()">
                            <c:if test="${not empty myClub.logo}">
                                <img src="images/${myClub.logo}" class="preview-logo-img">
                                <div class="small-text text-success"><i class="bi bi-check-circle-fill me-1"></i>Đã có logo</div>
                            </c:if>
                            <c:if test="${empty myClub.logo}">
                                <img src="https://via.placeholder.com/150?text=LOGO" class="preview-placeholder-img">
                                <div class="fw-bold text-primary mb-1">Tải lên Logo</div>
                            </c:if>
                            <div class="small-text mt-2">Khuyến khích ảnh vuông (VD: 500x500px).</div>
                            <input type="file" id="fileLogo" name="logoCLB" hidden accept="image/*">
                        </div>
                    </div>
                    
                    <div class="col-lg-8">
                        <label class="form-label">Ảnh bìa Câu Lạc Bộ <span class="required">*</span></label>
                        <div class="upload-zone" onclick="document.getElementById('fileBia').click()">
                             <c:if test="${not empty myClub.anhBia}">
                                <img src="images/${myClub.anhBia}" class="preview-cover-img">
                                <div class="small-text text-success"><i class="bi bi-check-circle-fill me-1"></i>Đã có ảnh bìa</div>
                            </c:if>
                            <c:if test="${empty myClub.anhBia}">
                                <i class="bi bi-image cover-placeholder-icon"></i>
                                <div class="fw-bold text-primary mb-1">Tải lên Ảnh bìa</div>
                            </c:if>
                            <div class="small-text mt-2">Khuyến khích ảnh ngang (VD: 1200x600px) để hiển thị đẹp nhất.</div>
                            <input type="file" id="fileBia" name="biaCLB" hidden accept="image/*">
                        </div>
                    </div>
                </div>

                <div class="row g-4">
                    <div class="col-md-6">
                        <label class="form-label">Tên CLB <span class="required">*</span></label>
                        <input type="text" class="form-control" name="tenCLB" value="${myClub.tenCLB}" required placeholder="Nhập tên CLB của bạn">
                    </div>
                    <div class="col-md-6">
                        <label class="form-label">Lĩnh vực hoạt động <span class="required">*</span></label>
                        <select class="form-select" name="linhVuc">
                            <option value="Học thuật" ${myClub.tenPhanLoai == 'Học thuật' ? 'selected' : ''}>Học thuật, Chuyên môn</option>
                            <option value="Văn nghệ" ${myClub.tenPhanLoai == 'Văn nghệ' ? 'selected' : ''}>Văn nghệ, Nghệ thuật</option>
                            <option value="Thể thao" ${myClub.tenPhanLoai == 'Thể thao' ? 'selected' : ''}>Thể thao</option>
                            <option value="Tình nguyện" ${myClub.tenPhanLoai == 'Tình nguyện' ? 'selected' : ''}>Tình nguyện</option>
                        </select>
                    </div>
                    
                    <div class="col-md-6">
                        <label class="form-label">Ngày thành lập <span class="required">*</span></label>
                        <input type="date" class="form-control" name="ngayThanhLap" value="${myClub.ngayThanhLap}">
                    </div>
                    <div class="col-md-6">
                        <label class="form-label">Số lượng thành viên hiện tại</label>
                        <div class="input-group">
                            <input type="text" class="form-control bg-light" value="${myClub.soLuongThanhVien > 0 ? myClub.soLuongThanhVien : 'Chưa cập nhật'}" readonly>
                            <span class="input-group-text bg-light text-muted"><i class="bi bi-people-fill"></i></span>
                        </div>
                    </div>
                </div>
            </div>

            <div class="form-section">
                <h5 class="section-title"><i class="bi bi-file-text-fill me-2"></i>Giới thiệu Câu Lạc Bộ</h5>
                <label class="form-label">Mô tả chi tiết <span class="required">*</span></label>
                <textarea class="form-control" name="moTa" rows="8" placeholder="Hãy viết một đoạn giới thiệu thật hấp dẫn về CLB của bạn...">${myClub.moTa}</textarea>
                <div class="form-text text-muted mt-2">Mô tả này sẽ được hiển thị trên trang chi tiết của CLB để thu hút thành viên mới.</div>
            </div>

            <div class="form-section">
                <h5 class="section-title"><i class="bi bi-telephone-fill me-2"></i>Thông tin liên hệ</h5>
                
                <div class="row g-4 mb-4">
                    <div class="col-md-6">
                        <label class="form-label">Email liên hệ <span class="required">*</span></label>
                        <div class="input-group">
                            <span class="input-group-text"><i class="bi bi-envelope-fill text-primary"></i></span>
                            <input type="email" class="form-control border-start-0" name="emailLienHe" value="nhan290301@gmail.com" placeholder="example@email.com">
                        </div>
                    </div>
                    <div class="col-md-6">
                        <label class="form-label">Hotline <span class="required">*</span></label>
                        <div class="input-group">
                            <span class="input-group-text"><i class="bi bi-telephone-fill text-success"></i></span>
                            <input type="text" class="form-control border-start-0" name="hotline" value="0356340085" placeholder="Số điện thoại liên hệ">
                        </div>
                    </div>
                </div>

                <div class="row g-4">
                    <div class="col-md-8">
                        <label class="form-label">Địa chỉ trụ sở/Văn phòng</label>
                        <div class="input-group">
                            <span class="input-group-text"><i class="bi bi-geo-alt-fill text-danger"></i></span>
                            <input type="text" class="form-control border-start-0" name="diaChi" value="77 Nguyễn Huệ" placeholder="Nhập địa chỉ cụ thể">
                        </div>
                    </div>
                    <div class="col-md-4">
                        <label class="form-label">Tỉnh / Thành phố</label>
                        <select class="form-select" name="tinhThanh">
                            <option>Thừa Thiên Huế</option>
                            <option>Hà Nội</option>
                            <option>TP. Hồ Chí Minh</option>
                            <option>Đà Nẵng</option>
                            </select>
                    </div>
                </div>
            </div>

            <div class="form-section">
                <h5 class="section-title"><i class="bi bi-share-fill me-2"></i>Mạng xã hội</h5>
                <div class="row g-4">
                    <div class="col-md-6">
                        <label class="form-label visually-hidden">Facebook</label>
                        <div class="input-group">
                            <span class="input-group-text" style="color: #1877F2;"><i class="bi bi-facebook me-2 fs-5"></i> Facebook</span>
                            <input type="text" class="form-control form-control-social" name="linkFB" placeholder="Dán link Facebook CLB">
                        </div>
                    </div>
                    <div class="col-md-6">
                        <label class="form-label visually-hidden">Tiktok</label>
                        <div class="input-group">
                            <span class="input-group-text text-dark"><i class="bi bi-tiktok me-2 fs-5"></i> Tiktok</span>
                            <input type="text" class="form-control form-control-social" name="linkTiktok" placeholder="Dán link Tiktok CLB">
                        </div>
                    </div>
                    <div class="col-md-6">
                        <label class="form-label visually-hidden">Youtube</label>
                        <div class="input-group">
                            <span class="input-group-text" style="color: #FF0000;"><i class="bi bi-youtube me-2 fs-5"></i> Youtube</span>
                            <input type="text" class="form-control form-control-social" name="linkYT" placeholder="Dán link kênh Youtube">
                        </div>
                    </div>
                    <div class="col-md-6">
                        <label class="form-label visually-hidden">Instagram</label>
                        <div class="input-group">
                            <span class="input-group-text" style="color: #C13584;"><i class="bi bi-instagram me-2 fs-5"></i> Instagram</span>
                            <input type="text" class="form-control form-control-social" name="linkInsta" placeholder="Dán link Instagram">
                        </div>
                    </div>
                </div>
            </div>
            
            <div style="height: 100px;"></div>

            <div class="action-bar">
                <a href="QuanLyCLBController" class="btn-back me-4"><i class="bi bi-arrow-left me-1"></i> Về Dashboard</a>
                <button type="submit" class="btn btn-save px-4 py-2">
                    <i class="bi bi-floppy2-fill me-2"></i> Lưu thay đổi
                </button>
            </div>
        </form>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>