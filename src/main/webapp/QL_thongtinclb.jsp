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
        .form-section { background: #fff; border-radius: 12px; padding: 30px; margin-bottom: 25px; box-shadow: 0 1px 3px rgba(0,0,0,0.05); }
        .section-title { color: #0d6efd; font-size: 1.25rem; font-weight: 500; margin-bottom: 20px; }
        .form-label { font-weight: 500; color: #555; font-size: 0.95rem; margin-bottom: 0.5rem; }
        .required { color: #dc3545; margin-left: 3px; }
        
        /* Upload Zone giống hình */
        .upload-zone { border: 1px dashed #ced4da; border-radius: 8px; padding: 10px; text-align: center; cursor: pointer; background: #fff; height: 100%; display: flex; flex-direction: column; justify-content: center; align-items: center; min-height: 120px;}
        .upload-zone:hover { border-color: #0d6efd; background: #f8f9fa; }
        .upload-preview { max-width: 100%; max-height: 100%; object-fit: contain; }
        
        /* Input giống hình */
        .form-control, .form-select { padding: 0.7rem 1rem; border-color: #dee2e6; border-radius: 6px; }
        .form-control:focus, .form-select:focus { border-color: #86b7fe; box-shadow: 0 0 0 4px rgba(13, 110, 253, 0.1); }
        
        /* Social Media Inputs */
        .input-group-text { background-color: #f8f9fa; border-right: 0; min-width: 140px; justify-content: flex-start; font-weight: 500; }
        .form-control-social { border-left: 0; }
        
        /* Action Bar */
        .action-bar { position: fixed; bottom: 0; right: 0; left: 240px; background: #fff; padding: 15px 30px; border-top: 1px solid #dee2e6; z-index: 1030; display: flex; justify-content: flex-end; align-items: center; gap: 15px; }
        .btn-save { background-color: #f0f2f5; border: none; color: #65676b; font-weight: 600; }
        
        @media (max-width: 768px) { .action-bar { left: 0; } }
    </style>
</head>
<body>

    <jsp:include page="sidebar_header.jsp">
        <jsp:param name="active" value="thongtin"/>
    </jsp:include>

    <div class="main-content-wrapper">
        
        <form action="CapNhatThongTinCLBController" method="post" enctype="multipart/form-data">
            <input type="hidden" name="maCLB" value="${myClub.maCLB}">

            <div class="form-section">
                <h5 class="section-title text-primary">Thông tin cơ bản</h5>
                
                <div class="row mb-4">
                    <div class="col-md-3">
                        <label class="form-label">Logo Câu Lạc Bộ <span class="required">*</span></label>
                        <div class="upload-zone" onclick="document.getElementById('fileLogo').click()">
                            <c:if test="${not empty myClub.logo}">
                                <img src="images/${myClub.logo}" class="upload-preview mb-2" style="height: 80px;">
                            </c:if>
                            <c:if test="${empty myClub.logo}">
                                <img src="https://via.placeholder.com/100?text=LOGO" class="upload-preview mb-2" style="height: 80px; opacity: 0.5">
                            </c:if>
                            <div class="small text-muted" style="font-size: 0.75rem;">* Khuyến khích ảnh 100x100px</div>
                            <input type="file" id="fileLogo" name="logoCLB" hidden>
                        </div>
                    </div>
                    
                    <div class="col-md-9">
                        <label class="form-label">Ảnh bìa Câu Lạc Bộ <span class="required">*</span></label>
                        <div class="upload-zone" onclick="document.getElementById('fileBia').click()">
                             <c:if test="${not empty myClub.anhBia}">
                                <img src="images/${myClub.anhBia}" class="upload-preview mb-2" style="height: 120px;">
                            </c:if>
                            <c:if test="${empty myClub.anhBia}">
                                <div class="text-secondary"><i class="bi bi-image fs-1"></i></div>
                            </c:if>
                            <div class="small text-muted" style="font-size: 0.75rem;">* Khuyến khích ảnh 800x600px để hiển thị tốt nhất.</div>
                            <input type="file" id="fileBia" name="biaCLB" hidden>
                        </div>
                    </div>
                </div>

                <div class="row g-4">
                    <div class="col-md-6">
                        <label class="form-label">Tên CLB <span class="required">*</span></label>
                        <input type="text" class="form-control" name="tenCLB" value="${myClub.tenCLB}" required placeholder="Nhập tên CLB">
                    </div>
                    <div class="col-md-6">
                        <label class="form-label">Lĩnh vực hoạt động <span class="required">*</span></label>
                        <select class="form-select" name="linhVuc">
                            <option value="Học thuật" ${myClub.theLoai == 'Học thuật' ? 'selected' : ''}>Học thuật, Chuyên môn</option>
                            <option value="Văn nghệ" ${myClub.theLoai == 'Văn nghệ' ? 'selected' : ''}>Văn nghệ, Nghệ thuật</option>
                            <option value="Thể thao" ${myClub.theLoai == 'Thể thao' ? 'selected' : ''}>Thể thao</option>
                            <option value="Tình nguyện" ${myClub.theLoai == 'Tình nguyện' ? 'selected' : ''}>Tình nguyện</option>
                        </select>
                    </div>
                    
                    <div class="col-md-6">
                        <label class="form-label">Ngày thành lập <span class="required">*</span></label>
                        <input type="date" class="form-control" name="ngayThanhLap" value="${myClub.ngayThanhLap}">
                    </div>
                    <div class="col-md-6">
                        <label class="form-label">Số lượng thành viên <span class="required">*</span></label>
                        <input type="text" class="form-control" value="29" readonly style="background-color: #f8f9fa;">
                    </div>
                </div>
            </div>

            <div class="form-section">
                <h5 class="section-title text-primary">Mô tả / Giới thiệu Câu Lạc Bộ</h5>
                <label class="form-label">Giới thiệu CLB <span class="required">*</span></label>
                <textarea class="form-control" name="moTa" rows="8" placeholder="Nhập nội dung giới thiệu...">${myClub.moTa}</textarea>
            </div>

            <div class="form-section">
                <h5 class="section-title text-primary">Thông tin liên hệ</h5>
                
                <div class="mb-4">
                    <label class="form-label">Email liên hệ <span class="required">*</span></label>
                    <div class="input-group">
                        <span class="input-group-text bg-white border-end-0"><i class="bi bi-envelope"></i></span>
                        <input type="email" class="form-control border-start-0 ps-0" name="emailLienHe" value="nhan290301@gmail.com">
                    </div>
                </div>

                <div class="mb-4">
                    <label class="form-label">Hotline <span class="required">*</span></label>
                    <div class="input-group">
                        <span class="input-group-text bg-white border-end-0"><i class="bi bi-telephone"></i></span>
                        <input type="text" class="form-control border-start-0 ps-0" name="hotline" value="0356340085">
                    </div>
                    <div class="mt-2 text-primary small" style="cursor: pointer;"><i class="bi bi-plus"></i> Thêm số Hotline</div>
                </div>

                <div class="row g-4">
                    <div class="col-md-8">
                        <label class="form-label">Địa chỉ liên hệ <span class="required">*</span></label>
                        <div class="input-group">
                            <span class="input-group-text bg-white border-end-0"><i class="bi bi-geo-alt"></i></span>
                            <input type="text" class="form-control border-start-0 ps-0" name="diaChi" value="77 Nguyễn Huệ">
                        </div>
                    </div>
                    <div class="col-md-4">
                        <label class="form-label">Tỉnh / Thành <span class="required">*</span></label>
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
                <h5 class="section-title">Mạng xã hội</h5>
                <div class="row g-4">
                    <div class="col-md-6">
                        <div class="input-group">
                            <span class="input-group-text"><i class="bi bi-facebook text-primary me-2"></i> Facebook</span>
                            <input type="text" class="form-control form-control-social" name="linkFB" placeholder="Nhập link Facebook">
                        </div>
                    </div>
                    <div class="col-md-6">
                        <div class="input-group">
                            <span class="input-group-text"><i class="bi bi-tiktok text-dark me-2"></i> Tiktok</span>
                            <input type="text" class="form-control form-control-social" name="linkTiktok" placeholder="Nhập link Tiktok">
                        </div>
                    </div>
                    <div class="col-md-6">
                        <div class="input-group">
                            <span class="input-group-text"><i class="bi bi-youtube text-danger me-2"></i> Youtube</span>
                            <input type="text" class="form-control form-control-social" name="linkYT" placeholder="Nhập link Youtube">
                        </div>
                    </div>
                    <div class="col-md-6">
                        <div class="input-group">
                            <span class="input-group-text"><i class="bi bi-instagram text-danger me-2"></i> Instagram</span>
                            <input type="text" class="form-control form-control-social" name="linkInsta" placeholder="Nhập link Instagram">
                        </div>
                    </div>
                     <div class="col-md-6">
                        <div class="input-group">
                            <span class="input-group-text"><i class="bi bi-twitter-x me-2"></i> X (Twitter)</span>
                            <input type="text" class="form-control form-control-social" name="linkTwitter" placeholder="Nhập link X">
                        </div>
                    </div>
                    <div class="col-md-6">
                        <div class="input-group">
                            <span class="input-group-text"><i class="bi bi-linkedin text-primary me-2"></i> Linkedin</span>
                            <input type="text" class="form-control form-control-social" name="linkLinkedin" placeholder="Nhập link Linkedin">
                        </div>
                    </div>
                    <div class="col-md-6">
                        <div class="input-group">
                            <span class="input-group-text"><i class="bi bi-chat-dots text-primary me-2"></i> Zalo</span>
                            <input type="text" class="form-control form-control-social" name="linkZalo" placeholder="Nhập link Zalo">
                        </div>
                    </div>
                </div>
            </div>
            
            <div style="height: 80px;"></div>

            <div class="action-bar shadow">
                <a href="QuanLyCLBController" class="text-decoration-none text-muted me-3">Về Dashboard</a>
                <button type="submit" class="btn btn-light btn-save border px-4">
                    <i class="bi bi-save me-2"></i> Lưu thông tin
                </button>
            </div>
        </form>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>