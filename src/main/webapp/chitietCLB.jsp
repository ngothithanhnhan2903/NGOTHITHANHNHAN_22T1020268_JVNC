<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="modal.*" %>
<%@ page import="java.util.ArrayList" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>${clb.tenCLB} - Chi tiết</title>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700;800&display=swap" rel="stylesheet">
    
    <style>
        body { font-family: 'Inter', sans-serif; color: #333; background: #fff; }
        
        /* 1. HERO HEADER */
        .hero-section { padding: 80px 0 60px; }
        .clb-logo-large { width: 120px; height: 120px; border-radius: 20px; object-fit: cover; margin-bottom: 20px; box-shadow: 0 10px 30px rgba(0,0,0,0.1); }
        .hero-title { font-size: 2.5rem; font-weight: 800; margin-bottom: 10px; }
        
        .stat-box { margin-right: 50px; margin-top: 20px; }
        .stat-number { font-size: 2.5rem; font-weight: 700; color: #4361ee; line-height: 1; }
        .stat-label { color: #666; font-size: 0.9rem; margin-top: 5px; }

        /* Collage ảnh bên phải */
        .collage-grid { display: grid; grid-template-columns: repeat(3, 1fr); gap: 10px; height: 300px; }
        .collage-item { border-radius: 12px; object-fit: cover; width: 100%; height: 100%; }
        .collage-item:nth-child(1) { grid-column: span 2; grid-row: span 2; height: 100%; }

        /* 2. ABOUT SECTION */
        .section-title { font-size: 2rem; font-weight: 700; margin-bottom: 30px; }
        .tag-pill { background: #e0e7ff; color: #4361ee; padding: 6px 16px; border-radius: 30px; font-weight: 600; font-size: 0.85rem; display: inline-block; margin-bottom: 15px; }
        .about-text { font-size: 1.1rem; line-height: 1.8; color: #555; }

        /* 3. EVENTS */
        .event-card { border: none; border-radius: 16px; overflow: hidden; height: 100%; box-shadow: 0 4px 12px rgba(0,0,0,0.05); transition: 0.3s; }
        .event-card:hover { transform: translateY(-5px); }
        .event-img { height: 200px; object-fit: cover; }
        .event-body { padding: 20px; }

        /* 4. BOARD MEMBERS */
        .board-card { position: relative; border-radius: 16px; overflow: hidden; height: 350px; }
        .board-img { width: 100%; height: 100%; object-fit: cover; transition: 0.5s; }
        .board-card:hover .board-img { transform: scale(1.05); }
        .board-overlay {
            position: absolute; bottom: 0; left: 0; right: 0;
            background: linear-gradient(to top, rgba(0,0,0,0.9), transparent);
            padding: 20px; color: #fff;
        }
    </style>
</head>
<body>

    <jsp:include page="headerdadangnhap.jsp"></jsp:include>

    <div class="container hero-section">
        <div class="row align-items-center">
            <div class="col-lg-6">
                <img src="images/${clb.logo}" class="clb-logo-large" onerror="this.src='https://ui-avatars.com/api/?name=${clb.tenCLB}'">
                <h1 class="hero-title">${clb.tenCLB}</h1>
                <p class="text-muted lead mb-4">
                    <i class="bi bi-geo-alt-fill me-1"></i> ${clb.diaDiem}
                </p>
                
                <div class="d-flex flex-wrap">
                    <div class="stat-box">
                        <div class="stat-number">${yearsActive}</div>
                        <div class="stat-label">Năm phát triển</div>
                    </div>
                    <div class="stat-box">
                        <div class="stat-number">${not empty events ? events.size() + 5 : 5}</div> 
                        <div class="stat-label">Chương trình</div>
                    </div>
                    <div class="stat-box">
                        <div class="stat-number">${clb.soLuongThanhVien}</div>
                        <div class="stat-label">Thành viên</div>
                    </div>
                </div>
                
                <div class="mt-5">
                     <a href="DangKyThanhVienController?maCLB=${clb.maCLB}" 
                        class="btn btn-primary btn-lg fw-bold px-4 me-2"
                        onclick="return confirm('Bạn muốn đăng ký tham gia CLB này?');">
                        Đăng ký tham gia
                     </a>
                     <a href="#events" class="btn btn-light btn-lg fw-bold px-4">Xem hoạt động</a>
                </div>
            </div>

            <div class="col-lg-6 d-none d-lg-block">
                <div class="collage-grid">
                    <img src="images/${clb.anhBia}" class="collage-item shadow" onerror="this.src='https://placehold.co/400'">
                    
                    <c:forEach var="ev" items="${events}" begin="0" end="3">
                        <c:if test="${not empty ev.danhSachAnh}">
                             <img src="images/${ev.danhSachAnh[0]}" class="collage-item shadow" onerror="this.src='https://placehold.co/200'">
                        </c:if>
                    </c:forEach>
                    <img src="https://images.unsplash.com/photo-1511632765486-a01980e01a18" class="collage-item shadow">
                </div>
            </div>
        </div>
    </div>

    <div class="container py-5">
        <div class="row justify-content-center text-center">
            <div class="col-lg-8">
                <span class="tag-pill">Sứ mệnh & Tầm nhìn</span>
                <h2 class="section-title">Chúng tôi là ai?</h2>
                <div class="about-text">
                    ${clb.moTa}
                    <br><br>
                    ${clb.tenCLB} được thành lập vào ngày <strong>${clb.ngayThanhLap}</strong>. Chúng tôi là ngôi nhà chung cho những sinh viên năng động, sáng tạo và mong muốn phát triển bản thân. Tại đây, bạn không chỉ học hỏi kiến thức mà còn tìm thấy những người bạn đồng hành tuyệt vời.
                </div>
            </div>
        </div>
    </div>

    <div class="bg-light py-5" id="events">
        <div class="container">
            <div class="d-flex justify-content-between align-items-end mb-4">
                <div>
                    <h2 class="section-title mb-0">Sự kiện đã tổ chức</h2>
                    <p class="text-muted mt-2">Những hoạt động nổi bật của chúng tôi trong thời gian qua.</p>
                </div>
            </div>
            
            <div class="row g-4">
                <c:forEach var="ev" items="${events}">
                    <div class="col-md-4">
                        <div class="event-card bg-white h-100">
                            <img src="images/${not empty ev.danhSachAnh ? ev.danhSachAnh[0] : 'default.jpg'}" 
                                 class="event-img w-100" onerror="this.src='https://placehold.co/600x400'">
                            <div class="event-body">
                                <div class="text-muted small mb-2"><i class="bi bi-calendar3"></i> ${ev.ngayDang}</div>
                                <h5 class="fw-bold text-truncate">${ev.tieuDe}</h5>
                                <p class="text-muted small mb-0" style="display: -webkit-box; -webkit-line-clamp: 2; -webkit-box-orient: vertical; overflow: hidden;">
                                    ${ev.noiDung}
                                </p>
                            </div>
                        </div>
                    </div>
                </c:forEach>
                
                <c:if test="${empty events}">
                    <div class="col-12 text-center py-5">
                        <i class="bi bi-calendar-x display-4 text-muted opacity-50"></i>
                        <p class="mt-3 text-muted">Chưa có sự kiện nào được cập nhật.</p>
                    </div>
                </c:if>
            </div>
        </div>
    </div>

    <div class="container py-5">
        <div class="text-center mb-5">
            <span class="text-primary fw-bold text-uppercase small ls-1">Leadership</span>
            <h2 class="section-title mt-2">Ban quản trị Câu Lạc Bộ</h2>
        </div>

        <div class="row g-3 justify-content-center">
            <c:forEach var="mem" items="${bqt}">
                <div class="col-md-3 col-6">
                    <div class="board-card shadow-sm">
                        <img src="${mem.avatar}" class="board-img" onerror="this.src='https://ui-avatars.com/api/?name=${mem.tenThanhVien}&size=500&background=random'">
                        <div class="board-overlay">
                            <h5 class="fw-bold mb-1">${mem.tenThanhVien}</h5>
                            <span class="text-warning small fw-bold text-uppercase border border-warning px-2 py-1 rounded">
                                ${mem.vaiTro}
                            </span>
                        </div>
                    </div>
                </div>
            </c:forEach>
            
            <c:if test="${empty bqt}">
                 <div class="alert alert-light text-center w-100">Đang cập nhật danh sách Ban quản trị...</div>
            </c:if>
        </div>
    </div>

    <footer class="bg-white py-4 border-top text-center mt-5">
        <div class="container">
            <p class="text-muted mb-0">© 2024 Leaderbook. Kết nối sinh viên & CLB.</p>
        </div>
    </footer>

</body>
</html>