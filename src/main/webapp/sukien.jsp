<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Sự kiện - Clubs</title>
    
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
    
    <style>
        body { background-color: #fff; font-family: 'Segoe UI', sans-serif; color: #333; }
        
        /* HERO SECTION */
        .event-hero { padding: 40px 0 20px; text-align: center; }
        .event-hero h1 { font-weight: 800; font-size: 2.5rem; color: #000; margin-bottom: 40px; }
        
        /* CATEGORY ICONS */
        .cat-item {
            display: flex; flex-direction: column; align-items: center;
            margin: 0 15px; cursor: pointer; transition: all 0.3s ease;
            text-decoration: none; color: #333; border: none; background: none;
        }
        .cat-item:hover { transform: translateY(-5px); color: #65a30d; }
        .cat-circle {
            width: 70px; height: 70px; border-radius: 50%;
            border: 2px solid #84cc16;
            display: flex; align-items: center; justify-content: center;
            font-size: 1.8rem; color: #65a30d; margin-bottom: 12px;
            background: white; transition: all 0.3s;
        }
        .cat-item:hover .cat-circle {
            background-color: #f7fee7; box-shadow: 0 4px 10px rgba(132, 204, 22, 0.3);
        }
        .cat-name { font-size: 0.9rem; font-weight: 600; text-align: center; line-height: 1.3; max-width: 100px; }

        /* SEARCH BAR */
        .search-wrapper { margin-top: 40px; margin-bottom: 50px; }
        .input-custom { border-radius: 8px; border: 1px solid #e5e7eb; padding: 10px 15px; font-size: 0.95rem; }
        .input-custom:focus { border-color: #84cc16; box-shadow: 0 0 0 3px rgba(132, 204, 22, 0.1); }
        .btn-filter { background-color: #f3f4f6; border: 1px solid #e5e7eb; color: #4b5563; font-weight: 600; }
        .btn-filter:hover { background-color: #e5e7eb; }

        /* EVENT CARD */
        .event-card {
            border: 1px solid #f0f0f0; border-radius: 16px; overflow: hidden;
            transition: all 0.3s; height: 100%; background: #fff;
        }
        .event-card:hover { transform: translateY(-5px); box-shadow: 0 10px 30px rgba(0,0,0,0.08); border-color: transparent; }
        .event-img { height: 180px; object-fit: cover; width: 100%; border-bottom: 1px solid #f0f0f0; }
        .event-body { padding: 20px; display: flex; flex-direction: column; height: calc(100% - 180px); }
        .event-date { color: #dc2626; font-weight: 700; font-size: 0.8rem; text-transform: uppercase; margin-bottom: 8px; }
        .event-title {
            font-weight: 700; font-size: 1.1rem; margin-bottom: 8px; color: #111;
            display: -webkit-box; -webkit-line-clamp: 2; -webkit-box-orient: vertical; overflow: hidden; height: 2.8em;
        }
        .event-loc { color: #6b7280; font-size: 0.9rem; margin-bottom: 15px; display: flex; align-items: center; }
        .event-footer { margin-top: auto; display: flex; justify-content: space-between; align-items: center; padding-top: 15px; border-top: 1px solid #f3f4f6; }
        
        .btn-join {
            background-color: #fff; color: #0d6efd; border: 1px solid #0d6efd;
            font-weight: 600; padding: 5px 20px; transition: all 0.2s; text-decoration: none;
        }
        .btn-join:hover { background-color: #0d6efd; color: #fff; }
    </style>
</head>
<body>

    <c:choose>
        <c:when test="${not empty sessionScope.acc}">
            <jsp:include page="headerdadangnhap.jsp"></jsp:include>
        </c:when>
        <c:otherwise>
            <jsp:include page="header.jsp"></jsp:include>
        </c:otherwise>
    </c:choose>

    <div style="height: 20px;"></div>

    <div class="container event-hero">
        <h1>Khám phá <span style="color: #65a30d;">${count} Sự kiện</span> hấp dẫn</h1>
        
        <div class="d-flex justify-content-center flex-wrap mt-4">
            <button onclick="chonDanhMuc('Workshop')" class="cat-item"><div class="cat-circle"><i class="bi bi-book"></i></div><div class="cat-name">Workshop</div></button>
            <button onclick="chonDanhMuc('Âm nhạc')" class="cat-item"><div class="cat-circle"><i class="bi bi-music-note-beamed"></i></div><div class="cat-name">Âm nhạc</div></button>
            <button onclick="chonDanhMuc('Ẩm thực')" class="cat-item"><div class="cat-circle"><i class="bi bi-cup-straw"></i></div><div class="cat-name">Ẩm thực</div></button>
            <button onclick="chonDanhMuc('Thể thao')" class="cat-item"><div class="cat-circle"><i class="bi bi-bicycle"></i></div><div class="cat-name">Thể thao</div></button>
            <button onclick="chonDanhMuc('Giải trí')" class="cat-item"><div class="cat-circle"><i class="bi bi-flower1"></i></div><div class="cat-name">Giải trí</div></button>
            <button onclick="chonDanhMuc('Cộng đồng')" class="cat-item"><div class="cat-circle"><i class="bi bi-heart"></i></div><div class="cat-name">Cộng đồng</div></button>
            <button onclick="chonDanhMuc('Lễ hội')" class="cat-item"><div class="cat-circle"><i class="bi bi-calendar-event"></i></div><div class="cat-name">Lễ hội</div></button>
        </div>
    </div>

    <div class="container search-wrapper">
        <form action="SuKienController" method="get" id="formTimKiem">
            <div class="row g-2">
                <div class="col-md-4">
                    <div class="input-group">
                        <span class="input-group-text bg-white border-end-0 input-custom" style="border-right: none;"><i class="bi bi-search text-muted"></i></span>
                        <input type="text" name="txtSearch" id="inputSearch" 
                               value="${searchKey}" 
                               class="form-control border-start-0 input-custom" style="border-left: none;" placeholder="Tìm kiếm sự kiện...">
                    </div>
                </div>
                
                <div class="col-md-2">
                    <select name="loaiSuKien" id="selectLoai" class="form-select input-custom">
                        <option value="All">Tất cả loại</option>
                        <option value="Workshop" ${selectedLoai == 'Workshop' ? 'selected' : ''}>Workshop</option>
                        <option value="Âm nhạc" ${selectedLoai == 'Âm nhạc' ? 'selected' : ''}>Âm nhạc</option>
                        <option value="Thể thao" ${selectedLoai == 'Thể thao' ? 'selected' : ''}>Thể thao</option>
                        <option value="Ẩm thực" ${selectedLoai == 'Ẩm thực' ? 'selected' : ''}>Ẩm thực</option>
                        <option value="Giải trí" ${selectedLoai == 'Giải trí' ? 'selected' : ''}>Giải trí</option>
                        <option value="Cộng đồng" ${selectedLoai == 'Cộng đồng' ? 'selected' : ''}>Cộng đồng</option>
                        <option value="Lễ hội" ${selectedLoai == 'Lễ hội' ? 'selected' : ''}>Lễ hội</option>
                    </select>
                </div>
                
                <div class="col-md-2">
                    <select name="khuVuc" id="selectKhuVuc" class="form-select input-custom">
                        <option value="All">Hội trường</option>
                        <option value="Hội trường A" ${selectedKV == 'Hội trường A' ? 'selected' : ''}>Hội trường A</option>
                        <option value="Hội trường B" ${selectedKV == 'Hội trường B' ? 'selected' : ''}>Hội trường B</option>
                        <option value="Hội trường C" ${selectedKV == 'Hội trường C' ? 'selected' : ''}>Hội trường C</option>
                    </select>
                </div>
                
                <div class="col-md-2">
                    <select name="sapXep" id="selectSapXep" class="form-select input-custom">
                        <option value="moiNhat" ${selectedSort == 'moiNhat' ? 'selected' : ''}>Mới nhất</option>
                        <option value="sapDienRa" ${selectedSort == 'sapDienRa' ? 'selected' : ''}>Sắp diễn ra</option>
                    </select>
                </div>
                
                <div class="col-md-2 d-flex gap-1">
                    <button type="submit" class="btn btn-success input-custom w-100 fw-bold">Lọc</button>
                    <button type="button" onclick="xoaBoLoc()" class="btn btn-light border input-custom" title="Bỏ lọc">X</button>
                </div>
            </div>              
        </form>
    </div>

    <div class="container">
        <c:if test="${not empty sessionScope.mess}">
            <div class="alert alert-success alert-dismissible fade show" role="alert">
                <i class="bi bi-check-circle-fill me-2"></i> ${sessionScope.mess}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
            <c:remove var="mess" scope="session"/>
        </c:if>
    </div>

    <div class="container mb-5">
        <div class="row g-4">
            <c:forEach items="${dsSuKien}" var="sk">
                <div class="col-lg-3 col-md-4 col-sm-6">
                    <div class="card event-card">
                        <div class="position-relative">
                            <img src="${pageContext.request.contextPath}/images/${sk.hinhAnh}" 
                                 class="event-img" 
                                 alt="Event" 
                                 onerror="this.onerror=null; this.src='https://placehold.co/600x400?text=No+Image'">
                        </div>
                        
                        <div class="event-body">
                            <div class="event-date">
                                <fmt:formatDate value="${sk.ngayToChuc}" pattern="dd/MM"/>
                                <span class="text-muted ms-1 fw-normal text-lowercase">
                                    <fmt:formatDate value="${sk.ngayToChuc}" pattern="HH:mm"/>
                                </span>
                            </div>

                            <div class="event-title" title="${sk.tenSuKien}">
                                ${sk.tenSuKien}
                            </div>
                            
                            <div class="event-loc text-truncate">
                                <i class="bi bi-geo-alt me-1"></i> ${sk.diadiem}
                            </div>
                            
                            <div class="event-footer">
                                <span class="badge bg-light text-dark border fw-normal">
                                    ${sk.trangThai != null ? sk.trangThai : 'Sắp diễn ra'}
                                </span>
                                
                                <c:choose>
                                    <c:when test="${sessionScope.acc == null}">
                                        <a href="dangnhap.jsp" class="btn btn-join rounded-pill btn-sm">Đăng ký</a>
                                    </c:when>
                                    <c:otherwise>
                                        <a href="DangKyEventController?sid=${sk.maSuKien}" 
                                           class="btn btn-join rounded-pill btn-sm"
                                           onclick="return confirm('Xác nhận tham gia sự kiện này?')">
                                           Tham gia
                                        </a>
                                    </c:otherwise>
                                </c:choose>
                            </div>
                        </div>
                    </div>
                </div>
            </c:forEach>
            
            <c:if test="${empty dsSuKien}">
                <div class="col-12 text-center py-5">
                    <img src="https://cdni.iconscout.com/illustration/premium/thumb/no-data-found-8867280-7265556.png" width="200" alt="Empty">
                    <p class="text-muted mt-3">Không tìm thấy sự kiện nào phù hợp.</p>
                </div>
            </c:if>
        </div>
    </div>

    <div style="height: 80px;"></div>

    <script>
        // Hàm khi click vào Icon tròn ở trên
        function chonDanhMuc(loai) {
            // 1. Chọn giá trị cho Dropdown
            document.getElementById('selectLoai').value = loai;
            // 2. Submit form ngay lập tức
            document.getElementById('formTimKiem').submit();
        }
        
        // Hàm Reset bộ lọc
        function xoaBoLoc() {
            // Đưa các ô input về mặc định
            document.getElementById('inputSearch').value = "";
            document.getElementById('selectLoai').value = "All";
            document.getElementById('selectKhuVuc').value = "All";
            document.getElementById('selectSapXep').value = "moiNhat";
            // Submit form để load lại danh sách gốc
            document.getElementById('formTimKiem').submit();
        }
    </script>

</body>
</html>