<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Admin - Quản lý Người dùng</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css" rel="stylesheet">
</head>
<body>

    <jsp:include page="admin_sidebar.jsp">
        <jsp:param name="active" value="user"/>
    </jsp:include>

    <div class="main-content-wrapper">
        
        <div class="d-flex justify-content-between align-items-center mb-4">
            <div>
                <h4 class="fw-bold mb-1">Quản lý Người dùng</h4>
                <p class="text-muted small mb-0">Danh sách thành viên và tài khoản hệ thống</p>
            </div>
            <button class="btn btn-primary shadow-sm" data-bs-toggle="modal" data-bs-target="#addUserModal">
			    <i class="bi bi-person-plus-fill"></i> Thêm người dùng mới
			</button>
        </div>

        <div class="card border-0 shadow-sm rounded-4 mb-4">
            <div class="card-body p-3">
                <div class="row align-items-center g-3">
 <!--                  <div class="col-md-4">
                        <form action="AdminQuanLyUserController" method="get">
						    <input type="text" name="txtSearch" value="${param.txtSearch}" placeholder="Tìm tên hoặc email...">
						    <button type="submit">Tìm kiếm</button>
						</form>
                    </div> -->  
                    <div class="col-md-4">
					    <form action="AdminQuanLyUserController" method="get">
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
                            <option value="">Tất cả vai trò</option>
                            <option value="1">Admin</option>
                            <option value="0">Sinh viên</option>
                        </select>
                    </div>
                </div>
            </div>
        </div>

        <div class="card border-0 shadow-sm rounded-4 overflow-hidden">
            <div class="card-body p-0">
                <div class="table-responsive">
                    <table class="table table-hover align-middle mb-0">
                        <thead style="background-color: #f8f9fa;">
                            <tr class="text-uppercase text-secondary small fw-bold">
                                <th class="ps-4 py-3">User</th>
                                <th class="py-3">Thông tin liên hệ</th>
                                <th class="py-3">Vai trò</th>
                                <th class="py-3 text-center">Trạng thái</th> <th class="py-3 text-end pe-4">Hành động</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach items="${dsUser}" var="u">
                                <tr>
                                    <td class="ps-4">
                                        <div class="d-flex align-items-center">
                                            <img src="https://ui-avatars.com/api/?name=${u.hoTen}&background=random&color=fff" 
                                                 class="rounded-circle me-3" width="40" height="40">
                                            <div>
                                                <div class="fw-bold text-dark">${u.hoTen}</div>
                                                <div class="small text-muted">ID: #${u.maNguoiDung}</div>
                                            </div>
                                        </div>
                                    </td>
                                    
                                    <td>
                                        <div class="d-flex flex-column">
                                            <span class="text-dark mb-1"><i class="bi bi-envelope me-2 text-secondary"></i>${u.email}</span>
                                            <span class="small text-muted"><i class="bi bi-telephone me-2"></i>${u.soDienThoai}</span>
                                        </div>
                                    </td>

                                    <td>
                                        <c:choose>
                                            <c:when test="${u.vaiTro == '1' || u.vaiTro == 'Admin'}">
                                                <span class="badge bg-primary bg-opacity-10 text-primary border border-primary rounded-pill px-3">Admin</span>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="badge bg-secondary bg-opacity-10 text-secondary border border-secondary rounded-pill px-3">Sinh viên</span>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>

                                    <td class="text-center">
						                <c:choose>
							                    <c:when test="${u.trangThai == 1}">
							                        <span class="badge bg-success bg-opacity-75 rounded-pill">
							                            <i class="bi bi-check-circle"></i> Hoạt động
							                        </span>
							                    </c:when>
							                    <c:otherwise>
							                        <span class="badge bg-danger bg-opacity-75 rounded-pill">
							                            <i class="bi bi-lock-fill"></i> Đã khóa
							                        </span>
							                    </c:otherwise>
							                </c:choose>
							            </td>

                                    <td class="text-end pe-4">
						                <div class="dropdown">
						                    <button class="btn btn-link text-secondary p-0" type="button" data-bs-toggle="dropdown">
						                        <i class="bi bi-three-dots-vertical" style="font-size: 1.2rem;"></i>
						                    </button>
						                    <ul class="dropdown-menu dropdown-menu-end border-0 shadow">
						                        <li>
												    <a class="dropdown-item" href="#" 
												       onclick="openEditModal('${u.maNguoiDung}', '${u.tenDangNhap}', '${u.hoTen}', '${u.email}', '${u.soDienThoai}', '${u.vaiTro}')">
												        <i class="bi bi-pencil-square me-2 text-primary"></i> Sửa thông tin
												    </a>
												</li>
						                        <li>
						                            <a class="dropdown-item" href="AdminQuanLyUserController?action=resetpass&id=${u.maNguoiDung}" 
						                               onclick="return confirm('Reset mật khẩu về 123456?')">
						                                <i class="bi bi-key me-2 text-warning"></i> Reset mật khẩu
						                            </a>
						                        </li>
						                        <li><hr class="dropdown-divider"></li>
						                        
						                        <c:choose>
						                            <c:when test="${u.trangThai == 1}">
						                                <li>
						                                    <a class="dropdown-item text-danger" href="AdminQuanLyUserController?action=khoa&id=${u.maNguoiDung}" 
						                                       onclick="return confirm('Bạn chắc chắn muốn KHÓA tài khoản này?')">
						                                        <i class="bi bi-lock-fill me-2"></i> Khóa tài khoản
						                                    </a>
						                                </li>
						                            </c:when>
						                            <c:otherwise>
						                                <li>
						                                    <a class="dropdown-item text-success fw-bold" href="AdminQuanLyUserController?action=mokhoa&id=${u.maNguoiDung}" 
						                                       onclick="return confirm('MỞ KHÓA cho tài khoản này?')">
						                                        <i class="bi bi-unlock-fill me-2"></i> Mở khóa tài khoản
						                                    </a>
						                                </li>
						                            </c:otherwise>
						                        </c:choose>
						
						                    </ul>
						                </div>
						            </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                    
                    <c:if test="${empty dsUser}">
                        <div class="text-center py-5">
                            <i class="bi bi-people text-muted" style="font-size: 3rem;"></i>
                            <p class="text-muted mt-2">Chưa có người dùng nào trong hệ thống.</p>
                        </div>
                    </c:if>
                </div>
            </div>
        </div>
        <!-- ----------------------------------------from them nguoi dung--------------- -->
        <c:if test="${param.msg == 'addSuccess'}">
		    <div class="alert alert-success alert-dismissible fade show shadow-sm" role="alert">
		        <i class="bi bi-check-circle-fill me-2"></i> Thêm người dùng mới thành công!
		        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
		    </div>
		</c:if>
		
		<c:if test="${param.msg == 'addError'}">
		    <div class="alert alert-danger alert-dismissible fade show shadow-sm" role="alert">
		        <i class="bi bi-exclamation-triangle-fill me-2"></i> Thêm thất bại! Tên đăng nhập có thể đã tồn tại.
		        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
		    </div>
		</c:if>
        <div class="modal fade" id="addUserModal" tabindex="-1" aria-hidden="true">
		    <div class="modal-dialog">
		        <div class="modal-content">
		            <div class="modal-header">
		                <h5 class="modal-title fw-bold text-primary"><i class="bi bi-person-plus-fill"></i> Thêm thành viên mới</h5>
		                <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
		            </div>
		            
		            <form action="AdminThemUserController" method="post">
		                <div class="modal-body">
		                    
		                    <div class="mb-3">
		                        <label class="form-label fw-bold">Tên đăng nhập <span class="text-danger">*</span></label>
		                        <input type="text" name="txtUser" class="form-control" required placeholder="Ví dụ: sv2024">
		                    </div>
		
		                    <div class="mb-3">
		                        <label class="form-label fw-bold">Mật khẩu <span class="text-danger">*</span></label>
		                        <input type="password" name="txtPass" class="form-control" required placeholder="Nhập mật khẩu...">
		                    </div>
		
		                    <div class="mb-3">
		                        <label class="form-label fw-bold">Họ và tên <span class="text-danger">*</span></label>
		                        <input type="text" name="txtHoTen" class="form-control" required placeholder="Ví dụ: Nguyễn Văn A">
		                    </div>
		
		                    <div class="mb-3">
		                        <label class="form-label fw-bold">Email <span class="text-danger">*</span></label>
		                        <input type="email" name="txtEmail" class="form-control" required placeholder="name@example.com">
		                    </div>
		
		                    <div class="mb-3">
		                        <label class="form-label fw-bold">Số điện thoại</label>
		                        <input type="text" name="txtSDT" class="form-control" placeholder="09xxxx...">
		                    </div>
		
		                    <div class="mb-3">
		                        <label class="form-label fw-bold">Vai trò</label>
		                        <select name="slVaiTro" class="form-select">
		                            <option value="0">Sinh viên / Người dùng</option>
		                            <option value="1">Admin (Quản trị viên)</option>
		                        </select>
		                    </div>
		                    
		                </div>
		                <div class="modal-footer">
		                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Đóng</button>
		                    <button type="submit" class="btn btn-primary fw-bold">Thêm mới</button>
		                </div>
		            </form>
		        </div>
		    </div>
		</div>
        <!------------------------------------------------- From sưa thông tin -->
	    </div>
	    <div class="modal fade" id="editUserModal" tabindex="-1" aria-hidden="true">
	    <div class="modal-dialog">
	        <div class="modal-content">
	            <div class="modal-header">
	                <h5 class="modal-title fw-bold">Chỉnh sửa thông tin</h5>
	                <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
	            </div>
	            
	            <form action="AdminSuaUserController" method="post">
	                <div class="modal-body">
	                    <input type="hidden" name="maNguoiDung" id="modal_maND">
	
	                    <div class="mb-3">
	                        <label class="form-label text-muted small fw-bold">Tên đăng nhập</label>
	                        <input type="text" class="form-control bg-light" id="modal_username" readonly>
	                    </div>
	
	                    <div class="mb-3">
	                        <label class="form-label fw-bold">Họ tên</label>
	                        <input type="text" name="hoTen" class="form-control" id="modal_hoten" required>
	                    </div>
	
	                    <div class="mb-3">
	                        <label class="form-label fw-bold">Email</label>
	                        <input type="email" name="email" class="form-control" id="modal_email" required>
	                    </div>
	
	                    <div class="mb-3">
	                        <label class="form-label fw-bold">Số điện thoại</label>
	                        <input type="text" name="sdt" class="form-control" id="modal_sdt">
	                    </div>
	
	                    <div class="mb-3">
	                        <label class="form-label fw-bold">Vai trò</label>
	                        <select name="vaiTro" class="form-select" id="modal_vaitro">
	                            <option value="0">Sinh viên</option>
	                            <option value="1">Admin</option>
	                        </select>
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
    function openEditModal(id, user, name, email, phone, role) {
        // Gán giá trị vào các ô input trong Modal
        document.getElementById('modal_maND').value = id;
        document.getElementById('modal_username').value = user;
        document.getElementById('modal_hoten').value = name;
        document.getElementById('modal_email').value = email;
        document.getElementById('modal_sdt').value = phone;
        
        // Xử lý select box vai trò (Admin hay User)
        // Lưu ý: role trong DB của bạn là số hay chữ thì cần check kỹ nhé
        // Ở đây mình giả định role lưu là "1" hoặc "0"
        document.getElementById('modal_vaitro').value = role; 
        
        // Hiện Modal lên
        var myModal = new bootstrap.Modal(document.getElementById('editUserModal'));
        myModal.show();
    }
</script>
</body>
</html>
<!-- vẫn chưa sửa, reset, khóa người dùng được  -->