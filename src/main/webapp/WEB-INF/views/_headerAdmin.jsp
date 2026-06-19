<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>

<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Trang chủ Admin</title>

  <!-- Bootstrap CSS -->
  <link href="/BookShopWeb_war_exploded/css/bootstrap.css" rel="stylesheet">
  <link href="/BookShopWeb_war_exploded/css/bootstrap-icons.css" rel="stylesheet">
  <link href="/BookShopWeb_war_exploded/css/styles.css" rel="stylesheet">
  <script src="/BookShopWeb_war_exploded/js/bootstrap.bundle.js"></script>

  <style>
    /* Layout */
    body {
      display: flex;
      margin: 0;
    }

    /* Sidebar */
    .sidebar {
      width: 250px;
      background-color: #343a40;
      color: #fff;
      height: 100vh;
      position: fixed;
      top: 0;
      left: 0;
      padding-top: 20px;
      overflow-y: auto;
    }

    .sidebar .nav-link, .sidebar h3 {
      color: #fff;
    }

    .sidebar .nav-link.active {
      background-color: #495057;
    }

    /* Content Area */
    .content {
      margin-left: 250px;
      padding: 20px;
      width: calc(100% - 250px);
    }

    .section-header {
      text-align: center;
    }

    .footer-bottom {
      color: #6c757d;
    }

    /* Custom Styling */
    .btn-light {
      color: #343a40;
    }
  </style>
</head>

<body>
<!-- Sidebar -->
<nav class="sidebar d-flex flex-column p-3">
  <a href="${pageContext.request.contextPath}/admin" class="navbar-brand mb-3">
    <h3> Shop Bán Sách</h3>
  </a>
  <ul class="nav flex-column">
    <li class="nav-item">
      <a class="nav-link ${fn:startsWith(servletPath, '/admin/userManager') ? 'active' : ''}"
         href="${pageContext.request.contextPath}/admin/userManager">
        <i class="bi bi-people"></i> Quản lý người dùng
      </a>
    </li>
    <li class="nav-item">
      <a class="nav-link ${fn:startsWith(servletPath, '/admin/categoryManager') ? 'active' : ''}"
         href="${pageContext.request.contextPath}/admin/categoryManager">
        <i class="bi bi-tags"></i> Quản lý thể loại
      </a>
    </li>
    <li class="nav-item">
      <a class="nav-link ${fn:startsWith(servletPath, '/admin/productManager') ? 'active' : ''}"
         href="${pageContext.request.contextPath}/admin/productManager">
        <i class="bi bi-book"></i> Quản lý sản phẩm
      </a>
    </li>
    <li class="nav-item">
      <a class="nav-link ${fn:startsWith(servletPath, '/admin/reviewManager') ? 'active' : ''}"
         href="${pageContext.request.contextPath}/admin/reviewManager">
        <i class="bi bi-star"></i> Quản lý đánh giá
      </a>
    </li>
    <li class="nav-item">
      <a class="nav-link ${fn:startsWith(servletPath, '/admin/orderManager') ? 'active' : ''}"
         href="${pageContext.request.contextPath}/admin/orderManager">
        <i class="bi bi-inboxes"></i> Quản lý đơn hàng
      </a>
    </li>
  </ul>
  <div class="mt-auto pt-3">
    <c:choose>
      <c:when test="${not empty sessionScope.currentUser}">
        <span class="d-block">Xin chào <strong>${sessionScope.currentUser.fullname}</strong>!</span>
        <a class="btn btn-light mt-2" href="${pageContext.request.contextPath}/admin/signout">Đăng xuất</a>
      </c:when>
      <c:otherwise>
        <a class="btn btn-primary mt-3" href="${pageContext.request.contextPath}/admin/signin">Đăng nhập</a>
      </c:otherwise>
    </c:choose>
  </div>
</nav>


</body>
</html>
