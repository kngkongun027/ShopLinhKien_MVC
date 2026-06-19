<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<fmt:setLocale value="vi_VN"/>
<!DOCTYPE html>
<html lang="vi">

<head>
  <jsp:include page="_meta.jsp"/>
  <title>Trang chủ Admin</title>
  <style>
    .content-wrapper {
      margin-left: 250px;
      padding: 20px;
      width: calc(100% - 250px);
    }

    /* Card styling */
    .card {
      background-color: #007bff;
      border: none;
      border-radius: 1rem;
      color: white;
      text-align: center;
      transition: transform 0.3s ease, box-shadow 0.3s ease;
      position: relative;
      overflow: hidden;
    }

    .card:hover {
      transform: scale(1.05);
      box-shadow: 0 8px 16px rgba(0, 0, 0, 0.2);
    }

    .card .title {
      font-size: 2.5rem;
      font-weight: bold;
    }

    .card .icon {
      font-size: 3rem;
      color: rgba(255, 255, 255, 0.7);
      margin-bottom: 10px;
    }

    .card .description {
      font-size: 1.2rem;
    }

    /* Điều chỉnh padding và margin */
    .section-content .row > div {
      padding: 15px;
    }
  </style>
</head>

<body>
<jsp:include page="_headerAdmin.jsp"/>

<section class="section-content padding-y content-wrapper">
  <div class="container">
    <div class="card bg-light">
      <div class="card-body p-5">
        <h1 class="display-5 mb-5 text-center text-black-50">Quản lý Shop Bán Sách</h1>
        <div class="row">
          <div class="col-6 col-lg-3">
            <figure class="card">
              <div class="p-4">
                <div class="icon">&#128100;</div> <!-- Biểu tượng người dùng -->
                <h4 class="title text-black-50">${requestScope.totalUsers}</h4>
                <span class="description text-black-50">người dùng</span>
              </div>
            </figure>
          </div>
          <div class="col-6 col-lg-3">
            <figure class="card">
              <div class="p-4">
                <div class="icon">&#128218;</div> <!-- Biểu tượng sách -->
                <h4 class="title text-black-50">${requestScope.totalCategories}</h4>
                <span class="description text-black-50">thể loại sách</span>
              </div>
            </figure>
          </div>
          <div class="col-6 col-lg-3">
            <figure class="card">
              <div class="p-4">
                <div class="icon">&#128214;</div> <!-- Biểu tượng sản phẩm -->
                <h4 class="title text-black-50">${requestScope.totalProducts}</h4>
                <span class="description text-black-50">sách</span>
              </div>
            </figure>
          </div>
          <div class="col-6 col-lg-3">
            <figure class="card">
              <div class="p-4">
                <div class="icon">&#128179;</div> <!-- Biểu tượng đơn hàng -->
                <h4 class="title text-black-50">${requestScope.totalOrders}</h4>
                <span class="description text-black-50">đơn hàng</span>
              </div>
            </figure>
          </div>
        </div>
      </div>
    </div> <!-- card.// -->
  </div> <!-- container.// -->
</section> <!-- section-content.// -->

<jsp:include page="_footerAdmin.jsp"/>
</body>

</html>
