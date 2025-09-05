<%--
  Created by IntelliJ IDEA.
  User: Linh
  Date: 9/5/2025
  Time: 7:45 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Danh sách mặt bằng</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background: #f1f3f6;
        }
        .container {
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
        <h3 class="text-primary text-center mb-4">Danh sách Mặt bằng</h3>

        <!-- Form tìm kiếm -->
        <form action="matbang" method="get" class="row g-3 mb-4">
            <div class="col-md-4">
                <select name="loai" class="form-select">
                    <option value="">--Loại mặt bằng--</option>
                    <option>Văn phòng chia sẻ</option>
                    <option>Văn phòng trọn gói</option>
                </select>
            </div>
            <div class="col-md-3">
                <input type="number" name="gia" class="form-control" placeholder="Giá tối đa">
            </div>
            <div class="col-md-2">
                <select name="tang" class="form-select">
                    <option value="">--Tầng--</option>
                    <c:forEach var="i" begin="1" end="15">
                        <option value="${i}">${i}</option>
                    </c:forEach>
                </select>
            </div>
            <div class="col-md-3">
                <button type="submit" class="btn btn-primary w-100">Tìm kiếm</button>
            </div>
        </form>

        <!-- Bảng danh sách -->
        <table class="table table-bordered table-hover text-center align-middle">
            <thead class="table-dark">
            <tr>
                <th>Mã MB</th>
                <th>Diện tích</th>
                <th>Trạng thái</th>
                <th>Tầng</th>
                <th>Loại VP</th>
                <th>Giá thuê (VNĐ)</th>
                <th>Ngày BĐ</th>
                <th>Ngày KT</th>
                <th>Hành động</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="mb" items="${list}">
                <tr>
                    <td>${mb.maMb}</td>
                    <td>${mb.dienTich}</td>
                    <td>${mb.trangThai}</td>
                    <td>${mb.tang}</td>
                    <td>${mb.loaiMb}</td>
                    <td>${mb.gia}</td>
                    <td>${mb.ngayBatDau}</td>
                    <td>${mb.ngayKetThuc}</td>
                    <td>
                        <form action="${pageContext.request.contextPath}/matbang" method="post" style="display:inline;">
                            <input type="hidden" name="action" value="delete">
                            <input type="hidden" name="maMb" value="${mb.maMb}">
                            <button type="submit" class="btn btn-danger btn-sm"
                                    onclick="return confirm('Bạn có chắc chắn muốn xóa mặt bằng với mã số ${mb.maMb} không?')">
                                Xóa
                            </button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
        <div class="text-end">
            <a href="add-matbang.jsp" class="btn btn-success">+ Thêm mới</a>
        </div>
    </div>
</div>
</body>
</html>