<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="modal.CauLacBo" %>
<%@ page import="java.util.HashMap" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Danh sách Câu Lạc Bộ</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
    
    <style>
        body { font-family: 'Inter', sans-serif; background-color: #fff; color: #333; }
        
        .hero-title { font-size: 2.5rem; font-weight: 800; color: #111; margin-bottom: 40px; }
        
        /* THANH CUỘN NGANG */
        .category-scroll-wrapper {
            display: flex; flex-wrap: nowrap; overflow-x: auto; gap: 20px;
            justify-content: center; padding-bottom: 15px; -webkit-overflow-scrolling: touch;
        }
        .category-scroll-wrapper::-webkit-scrollbar { display: none; }
        .category-scroll-wrapper { -ms-overflow-style: none; scrollbar-width: none; }

        .cat-item {
            display: flex; flex-direction: column; align-items: center;
            cursor: pointer; transition: all 0.3s ease; text-decoration: none; color: #333;
            flex: 0 0 auto; width: 110px; 
        }
        .cat-item:hover { transform: translateY(-5px); color: #d65d31; }
        
        .cat-circle {
            width: 80px; height: 80px; border-radius: 50%; border: 2px solid #bd4f28; 
            display: flex; align-items: center; justify-content: center;
            font-size: 2rem; color: #bd4f28; margin-bottom: 12px;
            background: white; transition: all 0.3s;
        }
        .cat-item:hover .cat-circle { background-color: #bd4f28; color: #fff; box-shadow: 0 4px 10px rgba(189, 79, 40, 0.3); }
        .cat-name { font-size: 0.85rem; font-weight: 600; text-align: center; line-height: 1.3; }

        /* BỘ LỌC */
        .search-container { margin-top: 30px; margin-bottom: 40px; }
        .input-custom { border-radius: 8px; border: 1px solid #e5e7eb; padding: 12px 15px; font-size: 0.95rem; color: #555; }
        .input-custom:focus { border-color: #bd4f28; box-shadow: 0 0 0 3px rgba(189, 79, 40, 0.1); }
        .btn-filter { background-color: #f3f4f6; border: 1px solid #e5e7eb; color: #4b5563; font-weight: 600; }
        .btn-filter:hover { background-color: #e5e7eb; }

        /* --- [CẬP NHẬT] CSS CARD CLB ĐỂ ẢNH TO HƠN --- */
        .club-card {
            border: 1px solid #eee; border-radius: 16px; overflow: hidden;
            transition: transform 0.2s, box-shadow 0.2s; background: #fff;
            display: flex; flex-direction: row; 
            height: 280px; /* Tăng chiều cao từ 240px -> 280px */
            margin-bottom: 24px;
        }
        .club-card:hover { transform: translateY(-3px); box-shadow: 0 10px 20px rgba(0,0,0,0.08); }
        
        .club-card-body { padding: 24px; flex: 1; display: flex; flex-direction: column; }
        
        .club-card-img-right { 
            width: 450px; /* Tăng chiều rộng ảnh từ 320px -> 450px */
            background-color: #f8f9fa; position: relative; 
        }
        .club-card-img-right img { 
            width: 100%; height: 100%; object-fit: cover; 
            padding: 10px; /* Giảm padding từ 20px -> 10px để ảnh to hơn */
            border-radius: 20px; 
        }

        .tag-badge { background-color: #e3f5d6; color: #5a8c26; font-size: 0.75rem; padding: 4px 10px; border-radius: 6px; font-weight: 600; display: inline-block; margin-bottom: 10px; }
        .club-logo { width: 48px; height: 48px; border-radius: 12px; object-fit: cover; margin-right: 12px; }
        
        .btn { border-radius: 8px; transition: all 0.2s; }
        .registration-banner { background-color: #fff5f2; padding: 60px 0; margin-top: 50px; text-align: center; }
        .btn-start-now { background-color: #111; color: #fff; padding: 12px 30px; border-radius: 8px; text-decoration: none; font-weight: 600; }
        .main-footer { background-color: #fff; padding: 50px 0; border-top: 1px solid #eee; }
    </style>
</head>
<body>

    <jsp:include page="headerdadangnhap.jsp"></jsp:include>

    <div class="container mt-4"> 
        <div class="row">
            
            <div class="col-12">
                
                <div class="text-center py-4">
                    <h2 class="hero-title">Khám phá <span class="text-primary">542 Câu Lạc Bộ</span><br>phù hợp với bạn!</h2>
                    
                    <div class="category-scroll-wrapper mt-5">
                        <a href="#" class="cat-item"><div class="cat-circle"><i class="bi bi-book"></i></div><div class="cat-name">Học thuật,<br>Chuyên môn</div></a>
                        <a href="#" class="cat-item"><div class="cat-circle"><i class="bi bi-palette"></i></div><div class="cat-name">Nghệ thuật,<br>Sáng tạo</div></a>
                        <a href="#" class="cat-item"><div class="cat-circle"><i class="bi bi-megaphone"></i></div><div class="cat-name">Truyền thông,<br>Dịch vụ</div></a>
                        <a href="#" class="cat-item"><div class="cat-circle"><i class="bi bi-bicycle"></i></div><div class="cat-name">Thể thao,<br>Sức khỏe</div></a>
                        <a href="#" class="cat-item"><div class="cat-circle"><i class="bi bi-suit-club-fill"></i></div><div class="cat-name">Sở thích,<br>Giải trí</div></a>
                        <a href="#" class="cat-item"><div class="cat-circle"><i class="bi bi-heart-fill"></i></div><div class="cat-name">Tình nguyện,<br>Cộng đồng</div></a>
                        <a href="#" class="cat-item"><div class="cat-circle"><i class="bi bi-globe"></i></div><div class="cat-name">Ngôn ngữ,<br>Văn hóa</div></a>
                        <a href="#" class="cat-item"><div class="cat-circle"><i class="bi bi-controller"></i></div><div class="cat-name">Thể thao,<br>Điện tử</div></a>
                    </div>
                </div>

                <div class="search-container">
                    <form action="CauLacBoController" method="get">
					    <div class="row g-2">
					        <div class="col-md-4">
					            <div class="input-group">
					                <span class="input-group-text bg-white border-end-0 input-custom" style="border-right: none;">
					                    <i class="bi bi-search text-muted"></i>
					                </span>
					                <input type="text" name="txtTuKhoa" value="${param.txtTuKhoa}" 
					                       class="form-control border-start-0 input-custom" style="border-left: none;" 
					                       placeholder="Tìm kiếm Câu Lạc Bộ">
					            </div>
					        </div>
					        
					        <div class="col-md-2">
					            <select name="khuVuc" class="form-select input-custom">
					                <option value="All">Khu vực</option>
					                <option value="Hà Nội" ${param.khuVuc == 'Hà Nội' ? 'selected' : ''}>Hà Nội</option>
					                <option value="TP.HCM" ${param.khuVuc == 'TP.HCM' ? 'selected' : ''}>TP.HCM</option>
					                <option value="Đà Nẵng" ${param.khuVuc == 'Đà Nẵng' ? 'selected' : ''}>Đà Nẵng</option>
					            </select>
					        </div>
					        
					        <div class="col-md-3">
					            <select name="thuocTruong" class="form-select input-custom">
					                <option value="All">Thuộc trường</option>
					                <option value="Bách Khoa" ${param.thuocTruong == 'Bách Khoa' ? 'selected' : ''}>ĐH Bách Khoa</option>
					                <option value="Kinh Tế" ${param.thuocTruong == 'Kinh Tế' ? 'selected' : ''}>ĐH Kinh Tế</option>
					                <option value="Ngoại Ngữ" ${param.thuocTruong == 'Ngoại Ngữ' ? 'selected' : ''}>ĐH Ngoại Ngữ</option>
					            </select>
					        </div>
					        
					        <div class="col-md-2">
					            <select name="sapXep" class="form-select input-custom">
					                <option value="tenAZ">Sắp xếp theo</option>
					                <option value="moiNhat" ${param.sapXep == 'moiNhat' ? 'selected' : ''}>Mới nhất</option>
					                <option value="dongTV" ${param.sapXep == 'dongTV' ? 'selected' : ''}>Đông thành viên</option>
					            </select>
					        </div>
					        
					        <div class="col-md-1 d-flex gap-1">
					             <button type="submit" class="btn btn-primary input-custom w-100"><i class="bi bi-funnel"></i></button>
					             
					             <a href="CauLacBoController" class="btn btn-light border input-custom" title="Xóa lọc">X</a>
					        </div>
					    </div>
					</form>
                </div>

                <%
                    ArrayList<CauLacBo> ds = (ArrayList<CauLacBo>) request.getAttribute("listCLB");
                    HashMap<Integer, String> mapStatus = (HashMap<Integer, String>) request.getAttribute("mapTrangThai");

                    if (ds != null && !ds.isEmpty()) {
                        for (CauLacBo clb : ds) {
                            String status = null;
                            if (mapStatus != null && mapStatus.containsKey(clb.getMaCLB())) status = mapStatus.get(clb.getMaCLB());
                %>
                
                <div class="club-card shadow-sm">
                    <div class="club-card-body">
                        <div class="d-flex align-items-start mb-2">
                            <img src="images/<%= clb.getLogo() %>" onerror="this.src='https://ui-avatars.com/api/?name=<%=clb.getTenCLB()%>&background=random'" class="club-logo shadow-sm">
                            <div>
                                <span class="tag-badge"><%= clb.getTenPhanLoai() %></span>
                                <h5 class="fw-bold mb-1" style="font-size: 1.1rem;"><%= clb.getTenCLB() %></h5>
                            </div>
                        </div>
                        
                        <p class="text-muted small flex-grow-1" style="overflow: hidden; display: -webkit-box; -webkit-line-clamp: 2; -webkit-box-orient: vertical;">
                            <%= clb.getMoTa() %>
                        </p>

                        <div class="d-flex align-items-center text-muted small mb-3">
                            <i class="bi bi-geo-alt me-1"></i> <%= clb.getDiaDiem() %>
                            <span class="mx-2">•</span>
                            <i class="bi bi-people me-1"></i> <%= clb.getSoLuongThanhVien() %> thành viên
                        </div>

                        <div class="d-flex gap-2 mt-auto">
                            <a href="ChiTietCauLacBoController?id=<%= clb.getMaCLB() %>" class="btn btn-light border flex-grow-1 fw-bold" style="font-size: 0.9rem;">Chi tiết</a>

                            <% 
                                // Kiểm tra đăng nhập
                                boolean daDangNhap = (session.getAttribute("acc") != null);
                            %>

                            <% if (status == null) { %>
							    <% if (!daDangNhap) { %>
							        <a href="dangnhap.jsp" class="btn btn-primary fw-bold">Tham gia</a>
							    <% } else { %>
							        <button type="button" class="btn btn-primary fw-bold" 
							                onclick="openJoinModal('<%= clb.getMaCLB() %>', '<%= clb.getTenCLB() %>')">
							            Tham gia
							        </button>
							    <% } %>


                            <% } else if (status.equals("ChoDuyet")) { %>
                                <button class="btn btn-warning text-dark fw-bold disabled" style="font-size: 0.9rem; opacity: 1;">
                                    <i class="bi bi-hourglass-split"></i> Chờ duyệt
                                </button>

                            <% } else if (status.equals("DaDuyet")) { %>
                                <button class="btn btn-success text-white fw-bold disabled" style="font-size: 0.9rem; opacity: 1;">
                                    <i class="bi bi-check-circle-fill"></i> Đã tham gia
                                </button>
                            <% } %>

                            <a href="XemThanhVienController?maCLB=<%= clb.getMaCLB() %>" class="btn btn-outline-primary" title="Xem danh sách thành viên"><i class="bi bi-people-fill"></i></a>
                        </div>
                    </div>

                    <div class="club-card-img-right d-none d-md-block">
                        <img src="images/<%= clb.getAnhBia()%>" onerror="this.src='https://placehold.co/600x400/png?text=No+Cover'" alt="Cover">
                    </div>
                </div>

                <% 
                        }
                    } else {
                %>
                    <div class="alert alert-warning text-center">Chưa có dữ liệu Câu lạc bộ.</div>
                <% } %>

            </div>
        </div>
    </div>

    <div class="registration-banner">
        <div class="container">
            <div class="d-flex justify-content-between align-items-center">
                <div><h2 class="fw-bold">Dễ dàng Tạo & Quản lý Câu Lạc Bộ</h2></div>
                <div><a href="TaoCLBMoiController" class="btn-start-now">Bắt đầu ngay</a></div>
            </div>
        </div>
    </div>
    
    <footer class="main-footer">
        <div class="container text-center">
            <p class="text-muted">© 2026 Clubs(NTTN). All rights reserved.</p>
        </div>
    </footer>

<div class="modal fade" id="joinModal" tabindex="-1" aria-hidden="true">
  <div class="modal-dialog">
    <div class="modal-content border-0 shadow">
      <div class="modal-header bg-primary text-white">
        <h5 class="modal-title fw-bold"><i class="bi bi-pencil-square me-2"></i>Đăng ký tham gia CLB</h5>
        <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal" aria-label="Close"></button>
      </div>
      <form action="DangKyThanhVienController" method="post">
          <div class="modal-body">
            <input type="hidden" name="maCLB" id="modalMaCLB">
            
            <p class="mb-3">Bạn đang gửi yêu cầu gia nhập: <strong id="modalTenCLB" class="text-primary"></strong></p>
            
            <div class="mb-3">
                <label class="form-label fw-bold">Lý do/Lời nhắn giới thiệu:</label>
                <textarea class="form-control" name="loiNhan" rows="4" required 
                          placeholder="Hãy chia sẻ tại sao bạn muốn tham gia câu lạc bộ..."></textarea>
            </div>
            
            <div class="alert alert-info py-2" style="font-size: 0.85rem;">
                <i class="bi bi-info-circle me-1"></i> Đơn đăng ký của bạn sẽ được gửi tới Chủ nhiệm để phê duyệt.
            </div>
          </div>
          <div class="modal-footer bg-light">
            <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Hủy</button>
            <button type="submit" class="btn btn-primary fw-bold px-4">Gửi đơn đăng ký</button>
          </div>
      </form>
    </div>
  </div>
</div>



<script>
function openJoinModal(maCLB, tenCLB) {
    // Gán dữ liệu vào các thẻ trong Modal
    document.getElementById('modalMaCLB').value = maCLB;
    document.getElementById('modalTenCLB').innerText = tenCLB;
    
    // Kích hoạt Modal
    var myModal = new bootstrap.Modal(document.getElementById('joinModal'));
    myModal.show();
}
</script>
</body>
</html>