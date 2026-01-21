<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Admin - Tổng quan hệ thống</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
    
    <style>
        /* Hiệu ứng Card thống kê */
        .stat-card {
            transition: all 0.3s ease;
            border: none;
            overflow: hidden;
        }
        .stat-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 .5rem 1rem rgba(0,0,0,.15)!important;
        }
        .icon-box {
            width: 50px;
            height: 50px;
            display: flex;
            align-items: center;
            justify-content: center;
            border-radius: 12px;
            font-size: 1.5rem;
        }
        /* Màu nền nhạt cho Icon */
        .bg-blue-light { background-color: #e7f1ff; color: #0d6efd; }
        .bg-green-light { background-color: #d1e7dd; color: #198754; }
        .bg-yellow-light { background-color: #fff3cd; color: #ffc107; }
        .bg-red-light { background-color: #f8d7da; color: #dc3545; }
    </style>
</head>
<body>

    <jsp:include page="admin_sidebar.jsp">
        <jsp:param name="active" value="dashboard"/>
    </jsp:include>

    <div class="main-content-wrapper">
        
        <div class="mb-4">
            <h4 class="fw-bold mb-1">Tổng quan hệ thống</h4>
            <p class="text-muted small">Chào mừng quay trở lại, Administrator!</p>
        </div>

        <div class="row g-4 mb-4">
            <div class="col-md-3">
                <div class="card stat-card shadow-sm rounded-4 h-100">
                    <div class="card-body p-3 d-flex align-items-center justify-content-between">
                        <div>
                            <p class="text-muted small mb-1 fw-bold">TỔNG THÀNH VIÊN</p>
                            <h3 class="fw-bold mb-0 text-dark">${totalUser}</h3>
                        </div>
                        <div class="icon-box bg-blue-light">
                            <i class="bi bi-people-fill"></i>
                        </div>
                    </div>
                </div>
            </div>

            <div class="col-md-3">
                <div class="card stat-card shadow-sm rounded-4 h-100">
                    <div class="card-body p-3 d-flex align-items-center justify-content-between">
                        <div>
                            <p class="text-muted small mb-1 fw-bold">CÂU LẠC BỘ</p>
                            <h3 class="fw-bold mb-0 text-dark">${totalClub}</h3>
                        </div>
                        <div class="icon-box bg-green-light">
                            <i class="bi bi-houses-fill"></i>
                        </div>
                    </div>
                </div>
            </div>

            <div class="col-md-3">
                <div class="card stat-card shadow-sm rounded-4 h-100">
                    <div class="card-body p-3 d-flex align-items-center justify-content-between">
                        <div>
                            <p class="text-muted small mb-1 fw-bold">CLB CHỜ DUYỆT</p>
                            <h3 class="fw-bold mb-0 text-dark">${pendingClub}</h3>
                        </div>
                        <div class="icon-box bg-yellow-light">
                            <i class="bi bi-hourglass-split"></i>
                        </div>
                    </div>
                </div>
            </div>

            <div class="col-md-3">
                <div class="card stat-card shadow-sm rounded-4 h-100">
                    <div class="card-body p-3 d-flex align-items-center justify-content-between">
                        <div>
                            <p class="text-muted small mb-1 fw-bold">SỰ KIỆN THÁNG</p>
                            <h3 class="fw-bold mb-0 text-dark">12</h3>
                        </div>
                        <div class="icon-box bg-red-light">
                            <i class="bi bi-calendar-check-fill"></i>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <div class="row g-4">
            
            <div class="col-md-8">
                <div class="card border-0 shadow-sm rounded-4 h-100">
                    <div class="card-header bg-white border-0 py-3">
                        <h6 class="fw-bold mb-0"><i class="bi bi-graph-up-arrow text-primary me-2"></i>Thống kê hoạt động</h6>
                    </div>
                    <div class="card-body">
                        <canvas id="myChart" height="120"></canvas>
                    </div>
                </div>
            </div>

            <div class="col-md-4">
                <div class="card border-0 shadow-sm rounded-4 h-100">
                    <div class="card-header bg-white border-0 py-3 d-flex justify-content-between align-items-center">
                        <h6 class="fw-bold mb-0">CLB Mới tham gia</h6>
                        <a href="AdminQuanLyCLBController" class="text-decoration-none small fw-bold">Xem tất cả</a>
                    </div>
                    <div class="card-body p-0">
                        <ul class="list-group list-group-flush">
                            <c:forEach items="${top5Recent}" var="c">
                                <li class="list-group-item border-0 d-flex align-items-center px-4 py-3">
                                    <div class="me-3">
                                        <div class="rounded-circle bg-light d-flex align-items-center justify-content-center text-primary fw-bold" 
                                             style="width: 40px; height: 40px;">
                                            ${c.tenCLB.substring(0,1)}
                                        </div>
                                    </div>
                                    <div class="flex-grow-1">
                                        <div class="fw-bold text-dark" style="font-size: 0.9rem;">${c.tenCLB}</div>
                                        <div class="small text-muted">${c.ngayThanhLap}</div>
                                    </div>
                                    <span class="badge bg-success bg-opacity-10 text-success rounded-pill px-2">Mới</span>
                                </li>
                            </c:forEach>
                        </ul>
                    </div>
                </div>
            </div>
        </div>

    </div>

    <script>
        const ctx = document.getElementById('myChart').getContext('2d');
        const myChart = new Chart(ctx, {
            type: 'line', // Dạng biểu đồ đường
            data: {
                labels: ['T1', 'T2', 'T3', 'T4', 'T5', 'T6'], // Trục hoành
                datasets: [{
                    label: 'Lượt truy cập',
                    data: [${chartData}], // Dữ liệu từ Controller
                    borderColor: '#0d6efd',
                    backgroundColor: 'rgba(13, 110, 253, 0.1)',
                    tension: 0.4, // Độ cong của đường
                    fill: true
                }]
            },
            options: {
                responsive: true,
                plugins: {
                    legend: { display: false }
                },
                scales: {
                    y: { beginAtZero: true, grid: { borderDash: [5, 5] } },
                    x: { grid: { display: false } }
                }
            }
        });
    </script>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>