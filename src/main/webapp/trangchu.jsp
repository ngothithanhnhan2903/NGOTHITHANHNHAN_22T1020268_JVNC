<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Trang chủ - Clubs System</title>
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            color: #333;
            background-color: #fff;
        }

        /* Hero Section */
        .hero-section {
            padding: 80px 0;
        }
        
        .stat-number {
            font-size: 2.5rem;
            font-weight: 700;
            color: #0d6efd; /* Màu xanh chủ đạo */
            margin-bottom: 0;
            line-height: 1.2;
        }
        
        .stat-label {
            color: #6c757d;
            font-size: 0.9rem;
            font-weight: 500;
        }

        /* Members Section */
        .member-section {
            background-color: #f8f9fa; /* Nền xám rất nhạt */
            padding: 80px 0;
            text-align: center;
        }

        /* Club Cards */
        .club-card {
            border: none;
            border-radius: 12px;
            transition: transform 0.3s ease, box-shadow 0.3s ease;
            height: 100%;
            background: #fff;
        }

        .club-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 10px 20px rgba(0,0,0,0.08);
        }

        .club-img {
            height: 180px;
            object-fit: cover;
            border-top-left-radius: 12px;
            border-top-right-radius: 12px;
        }

        .tag-badge {
            background-color: #e8f5e9; /* Nền xanh lá nhạt */
            color: #198754;
            padding: 5px 12px;
            border-radius: 6px;
            font-size: 0.8rem;
            font-weight: 600;
            display: inline-block;
            margin-bottom: 10px;
        }

        .tag-badge.art {
            background-color: #fff3cd; /* Vàng nhạt */
            color: #856404;
        }

        /* Footer */
        .footer {
            padding-top: 60px;
            padding-bottom: 30px;
            border-top: 1px solid #eaeaea;
            font-size: 0.9rem;
        }
        
        .footer h5 {
            font-weight: 700;
            margin-bottom: 20px;
        }
        
        .footer ul li {
            margin-bottom: 10px;
        }
        
        .footer a {
            text-decoration: none;
            color: #555;
            transition: color 0.2s;
        }
        
        .footer a:hover {
            color: #0d6efd;
        }
    </style>
</head>
<body>

    <jsp:include page="header.jsp"></jsp:include>

    <div class="container hero-section">
        <div class="row align-items-center">
            <div class="col-lg-5">
                <span class="text-primary fw-bold text-uppercase small">Tổng quan</span>
                <h1 class="display-4 fw-bold mb-4 mt-2">Câu Lạc Bộ Của Bạn</h1>
                <p class="lead text-muted mb-5">
                    Nơi kết nối đam mê, phát triển kỹ năng và tạo nên những kỷ niệm đáng nhớ thời sinh viên.
                </p>

                <div class="row g-4">
                    <div class="col-6">
                        <div class="stat-number">10</div>
                        <div class="stat-label">Năm phát triển</div>
                    </div>
                    <div class="col-6">
                        <div class="stat-number">15</div>
                        <div class="stat-label">Chương trình</div>
                    </div>
                    <div class="col-6">
                        <div class="stat-number">50</div>
                        <div class="stat-label">Thành viên</div>
                    </div>
                    <div class="col-6">
                        <div class="stat-number">20</div>
                        <div class="stat-label">Nhà tài trợ</div>
                    </div>
                </div>
            </div>

            <div class="col-lg-7">
                <img src="https://img.freepik.com/free-vector/teamwork-concept-landing-page_52683-20165.jpg?w=996" class="img-fluid rounded-4" alt="Teamwork Illustration">
            </div>
        </div>
    </div>

    <section class="member-section">
        <div class="container">
            <h2 class="fw-bold mb-3">Thành viên Câu Lạc Bộ</h2>
            <div class="row justify-content-center">
                <div class="col-md-8">
                    <p class="text-muted mb-4">
                        Đây là phần thông tin chia sẻ từ thành viên tham gia hoạt động cho câu lạc bộ.
                        Bạn có thể tổng hợp một số chia sẻ nổi bật để giúp người dùng hiểu hơn.
                    </p>
                    <a href="dangky.jsp" class="btn btn-primary btn-lg rounded-pill px-5 fw-bold shadow-sm">Đăng ký thành viên</a>
                </div>
            </div>

            <div class="row mt-5 g-4">
                <div class="col-md-4">
                    <div class="card p-4 border-0 shadow-sm h-100 text-start">
                        <i class="bi bi-quote fs-1 text-warning"></i>
                        <p class="mt-2 text-muted">"Tham gia CLB giúp mình tự tin hơn rất nhiều trong giao tiếp và làm việc nhóm."</p>
                        <div class="mt-auto d-flex align-items-center">
                            <div class="fw-bold">Minh Hoa</div>
                            <span class="ms-2 text-muted small">- K18 IT</span>
                        </div>
                    </div>
                </div>
                <div class="col-md-4">
                    <div class="card p-4 border-0 shadow-sm h-100 text-start">
                        <i class="bi bi-quote fs-1 text-warning"></i>
                        <p class="mt-2 text-muted">"Một môi trường tuyệt vời để học hỏi và tìm kiếm những người bạn cùng đam mê."</p>
                        <div class="mt-auto d-flex align-items-center">
                            <div class="fw-bold">Thành Nam</div>
                            <span class="ms-2 text-muted small">- K19 MKT</span>
                        </div>
                    </div>
                </div>
                <div class="col-md-4">
                    <div class="card p-4 border-0 shadow-sm h-100 text-start">
                        <i class="bi bi-quote fs-1 text-warning"></i>
                        <p class="mt-2 text-muted">"Các sự kiện của CLB luôn được tổ chức chuyên nghiệp và bài bản."</p>
                        <div class="mt-auto d-flex align-items-center">
                            <div class="fw-bold">Hoàng Anh</div>
                            <span class="ms-2 text-muted small">- K20 QTKD</span>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </section>

    <div class="container py-5">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h3 class="fw-bold">Các Câu Lạc Bộ nổi bật</h3>
            <a href="#" class="text-decoration-none fw-bold">Tất cả Câu Lạc Bộ <i class="bi bi-arrow-right"></i></a>
        </div>

        <div class="row g-4">
            <div class="col-md-4">
                <div class="card club-card shadow-sm">
                    <img src="https://images.unsplash.com/photo-1529156069898-49953e39b3ac?ixlib=rb-1.2.1&auto=format&fit=crop&w=500&q=60" class="club-img" alt="CLB 1">
                    <div class="card-body">
                        <span class="tag-badge art">Nghệ thuật, Sáng tạo</span>
                        <h5 class="card-title fw-bold mt-2">Trường Làng Trong Phố</h5>
                        <div class="text-muted small mt-3">
                            <div class="mb-1"><i class="bi bi-geo-alt me-2"></i> Hà Nội</div>
                            <div><i class="bi bi-people me-2"></i> 98 thành viên</div>
                        </div>
                    </div>
                </div>
            </div>

            <div class="col-md-4">
                <div class="card club-card shadow-sm">
                    <img src="https://images.unsplash.com/photo-1511632765486-a01980e01a18?ixlib=rb-1.2.1&auto=format&fit=crop&w=500&q=60" class="club-img" alt="CLB 2">
                    <div class="card-body">
                        <span class="tag-badge art">Âm nhạc</span>
                        <h5 class="card-title fw-bold mt-2">PIC - Guitar Club</h5>
                        <div class="text-muted small mt-3">
                            <div class="mb-1"><i class="bi bi-geo-alt me-2"></i> TP.HCM</div>
                            <div><i class="bi bi-people me-2"></i> 150 thành viên</div>
                        </div>
                    </div>
                </div>
            </div>

            <div class="col-md-4">
                <div class="card club-card shadow-sm">
                    <img src="https://images.unsplash.com/photo-1523580494863-6f3031224c94?ixlib=rb-1.2.1&auto=format&fit=crop&w=500&q=60" class="club-img" alt="CLB 3">
                    <div class="card-body">
                        <span class="tag-badge">Học thuật</span>
                        <h5 class="card-title fw-bold mt-2">Debating Championship</h5>
                        <div class="text-muted small mt-3">
                            <div class="mb-1"><i class="bi bi-geo-alt me-2"></i> Đà Nẵng</div>
                            <div><i class="bi bi-people me-2"></i> 30 thành viên</div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <footer class="footer bg-white">
        <div class="container">
            <div class="row">
                <div class="col-md-5 mb-4">
                    <h5 class="text-primary"><i class="bi bi-people-fill me-2"></i>Clubs System</h5>
                    <p class="text-muted small">
                        Clubs là một nền tảng cho học sinh, sinh viên, các câu lạc bộ và các trường đại học kết nối và phát triển.
                    </p>
                    <p class="text-muted small">
                        &copy; 2024 Clubs System. Bảo lưu mọi quyền.
                    </p>
                </div>

                <div class="col-md-2 mb-4">
                    <h5>Liên kết</h5>
                    <ul class="list-unstyled">
                        <li><a href="#">Về chúng tôi</a></li>
                        <li><a href="#">Quy chế hoạt động</a></li>
                        <li><a href="#">Điều khoản sử dụng</a></li>
                    </ul>
                </div>

                <div class="col-md-2 mb-4">
                    <h5>Hỗ trợ</h5>
                    <ul class="list-unstyled">
                        <li><a href="#">Trung tâm trợ giúp</a></li>
                        <li><a href="#">Báo cáo sự cố</a></li>
                    </ul>
                </div>

                <div class="col-md-3 mb-4">
                    <h5>Liên hệ</h5>
                    <ul class="list-unstyled">
                        <li><i class="bi bi-envelope me-2"></i> support@clubs.com</li>
                        <li><i class="bi bi-telephone me-2"></i> 0905 123 456</li>
                    </ul>
                </div>
            </div>
        </div>
    </footer>

</body>
</html>
<!-- Người dungf sẽ bị ẩn phần đăng bài, chỉ có quản lý mới đăng được, nếu bạn là quản lý clb a thì khi đăng sẽ đăng lên trang chủ cảu clb a và cũng hiện lên trang chủ của tất cả người dùng -->