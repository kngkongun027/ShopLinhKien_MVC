package com.bookshopweb.servlet.client;

import com.bookshopweb.beans.Category;
import com.bookshopweb.beans.Product;
import com.bookshopweb.beans.ProductReview;
import com.bookshopweb.beans.User;
import com.bookshopweb.service.CategoryService;
import com.bookshopweb.service.ProductReviewService;
import com.bookshopweb.service.ProductService;
import com.bookshopweb.service.WishlistItemService;
import com.bookshopweb.utils.Protector;
import com.bookshopweb.utils.TextUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@WebServlet(name = "NewProductServlet", value = "/new-products")
public class NewProductServlet extends HttpServlet {
    private final CategoryService categoryService = new CategoryService();
    private final ProductService productService = new ProductService();

    private static final int PRODUCTS_PER_PAGE = 6;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Lấy 10 sản phẩm mới nhất
        List<Product> latestProducts = productService.getLatestProducts(10);

        // Tính tổng số sản phẩm
        int totalProducts = latestProducts.size();  // Tổng sản phẩm hiện là 10
        int totalPages = totalProducts / PRODUCTS_PER_PAGE;
        if (totalProducts % PRODUCTS_PER_PAGE != 0) {
            totalPages++;
        }

        // Xác định trang hiện tại từ tham số "page"
        String pageParam = Optional.ofNullable(request.getParameter("page")).orElse("1");
        int currentPage = Protector.of(() -> Integer.parseInt(pageParam)).get(1);
        if (currentPage < 1 || currentPage > totalPages) {
            currentPage = 1;
        }

        // Tính toán vị trí offset để lấy sản phẩm cho trang hiện tại
        int offset = (currentPage - 1) * PRODUCTS_PER_PAGE;
        int end = Math.min(offset + PRODUCTS_PER_PAGE, totalProducts);

        // Lấy danh sách sản phẩm cho trang hiện tại từ danh sách 10 sản phẩm mới nhất
        List<Product> productsForPage = latestProducts.subList(offset, end);

        // Đặt các thuộc tính vào request để truyền sang JSP
        request.setAttribute("newProducts", productsForPage);
        request.setAttribute("currentPage", currentPage);
        request.setAttribute("totalPages", totalPages);

        // Chuyển tiếp đến trang JSP để hiển thị sản phẩm
        request.getRequestDispatcher("/WEB-INF/views/productNew.jsp").forward(request, response);
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {}
}
