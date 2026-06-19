<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<fmt:setLocale value="vi_VN"/>
<!DOCTYPE html>
<html lang="vi">

<head>
    <jsp:include page="_meta.jsp"/>
    <title>Danh sách sản phẩm</title>
</head>

<body>
<jsp:include page="_header.jsp"/>

<section class="section-pagetop bg-light">
    <div class="container">
        <h2 class="title-page">${requestScope.category.name}</h2>
        <nav>
            <ol class="breadcrumb">
                <li class="breadcrumb-item" aria-current="page">
                    <a href="${pageContext.request.contextPath}/">Trang chủ</a>
                </li>
                <li class="breadcrumb-item active" aria-current="page">Danh sách sản phẩm </li>
            </ol>
        </nav>
    </div> <!-- container.// -->
</section> <!-- section-pagetop.// -->

<section class="section-content padding-y">
    <div class="container">
        <div class="row">
            <main class="col-md-12 col-lg-12">

                <header class="border-bottom mb-4 pb-3">
                    <div class="form-inline d-flex justify-content-between align-items-center">
                        <%--            <span>${requestScope.totalProducts} sản phẩm</span>--%>
                    </div>
                </header> <!-- sect-heading -->

                <div class="row item-grid">
                    <c:forEach var="product" items="${requestScope.topProducts}">
                        <div class="col-xl-4 col-lg-6">
                            <div class="card p-3 mb-4">
                                <a href="${pageContext.request.contextPath}/product?id=${product.id}"
                                   class="img-wrap text-center">
                                    <c:choose>
                                        <c:when test="${empty product.imageName}">
                                            <img width="200"
                                                 height="200"
                                                 class="img-fluid"
                                                 src="${pageContext.request.contextPath}/img/280px.png"
                                                 alt="280px.png">
                                        </c:when>
                                        <c:otherwise>
                                            <img width="200"
                                                 height="200"
                                                 class="img-fluid"
                                                 src="${pageContext.request.contextPath}/image/${product.imageName}"
                                                 alt="${product.imageName}">
                                        </c:otherwise>
                                    </c:choose>
                                </a>
                                <figcaption class="info-wrap mt-2">
                                    <a href="${pageContext.request.contextPath}/product?id=${product.id}"
                                       class="title">${product.name}</a>
                                    <div>
                                        <c:choose>
                                            <c:when test="${product.discount == 0}">
                        <span class="price mt-1 fw-bold">
                          <fmt:formatNumber pattern="#,##0" value="${product.price}"/>₫
                        </span>
                                            </c:when>
                                            <c:otherwise>
                        <span class="price mt-1 fw-bold">
                          <fmt:formatNumber
                                  pattern="#,##0"
                                  value="${product.price * (100 - product.discount) / 100}"/>₫
                        </span>
                                                <span class="ms-2 text-muted text-decoration-line-through">
                          <fmt:formatNumber pattern="#,##0" value="${product.price}"/>₫
                        </span>
                                                <span class="ms-2 badge bg-info">
                          -<fmt:formatNumber pattern="#,##0" value="${product.discount}"/>%
                        </span>
                                            </c:otherwise>
                                        </c:choose>
                                    </div>
                                </figcaption>
                            </div>
                        </div> <!-- col.// -->
                    </c:forEach>
                </div> <!-- row end.// -->



                <!-- Điều hướng phân trang -->
                <c:if test="${currentPage > 1}">
                    <a class="" href="?page=${currentPage - 1}">Trang trước</a>
                </c:if>
                <c:forEach var="i" begin="1" end="${totalPages}">
                    <a class="" href="?page=${i}">${i}</a>
                </c:forEach>
                <c:if test="${currentPage < totalPages}">
                    <a class="" href="?page=${currentPage + 1}">Trang sau</a>
                </c:if>


            </main> <!-- col.// -->
        </div> <!-- row.// -->
    </div> <!-- container.//  -->
</section> <!-- section-content.// -->

<jsp:include page="_footer.jsp"/>
</body>

</html>
