<%--
  Created by IntelliJ IDEA.
  User: Linh
  Date: 9/5/2025
  Time: 7:44 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Thêm mặt bằng</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f8f9fa;
        }
        .container {
            max-width: 700px;
            margin-top: 40px;
        }
        .card {
            border-radius: 12px;
            box-shadow: 0 2px 6px rgba(0,0,0,0.1);
        }
    </style>
</head>
<body>
<div class="container">
    <div class="card p-4">
        <h3 class="text-center mb-4 text-primary">Thêm mới Mặt bằng</h3>
        <form action="matbang" method="post" class="needs-validation" novalidate>
            <div class="mb-3">
                <label class="form-label">Mã mặt bằng (*)</label>
                <input type="text" name="maMB" class="form-control" required pattern="^[A-Z0-9]{3}-[A-Z0-9]{2}-[A-Z0-9]{2}$">
                <div class="invalid-feedback">Mã mặt bằng theo định dạng: XXX-XX-XX</div>
            </div>

            <div class="mb-3">
                <label class="form-label">Diện tích (*)</label>
                <input type="number" name="dienTich" class="form-control" min="21" required>
                <div class="invalid-feedback">Diện tích phải > 20 m²</div>
            </div>

            <div class="mb-3">
                <label class="form-label">Trạng thái (*)</label>
                <select name="trangThai" class="form-select" required>
                    <option value="">--Chọn--</option>
                    <option>Trống</option>
                    <option>Hạ tầng</option>
                    <option>Đầy đủ</option>
                </select>
            </div>

            <div class="mb-3">
                <label class="form-label">Tầng (*)</label>
                <select name="tang" class="form-select" required>
                    <c:forEach var="i" begin="1" end="15">
                        <option value="${i}">${i}</option>
                    </c:forEach>
                </select>
            </div>

            <div class="mb-3">
                <label class="form-label">Loại văn phòng (*)</label>
                <select name="loai" class="form-select" required>
                    <option>Văn phòng chia sẻ</option>
                    <option>Văn phòng trọn gói</option>
                </select>
            </div>

            <div class="mb-3">
                <label class="form-label">Mô tả chi tiết</label>
                <textarea name="moTa" class="form-control" rows="3"></textarea>
            </div>

            <div class="mb-3">
                <label class="form-label">Giá cho thuê (*)</label>
                <div class="input-group">
                    <input type="number" name="gia" class="form-control" min="1000001" required>
                    <span class="input-group-text">VNĐ</span>
                </div>
            </div>

            <div class="row">
                <div class="col">
                    <label class="form-label">Ngày bắt đầu (*)</label>
                    <input type="date" name="ngayBD" class="form-control" required>
                </div>
                <div class="col">
                    <label class="form-label">Ngày kết thúc (*)</label>
                    <input type="date" name="ngayKT" class="form-control" required>
                </div>
            </div>

            <div class="mt-4 text-center">
                <button type="submit" class="btn btn-primary px-4">Lưu</button>
                <a href="matbang" class="btn btn-secondary px-4">Hủy</a>
            </div>
        </form>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
<script>
    // Client-side validation bootstrap
    (() => {
        'use strict'
        const forms = document.querySelectorAll('.needs-validation')
        Array.from(forms).forEach(form => {
            form.addEventListener('submit', event => {
                if (!form.checkValidity()) {
                    event.preventDefault()
                    event.stopPropagation()
                }
                form.classList.add('was-validated')
            }, false)
        })
    })()
</script>
</body>
</html>