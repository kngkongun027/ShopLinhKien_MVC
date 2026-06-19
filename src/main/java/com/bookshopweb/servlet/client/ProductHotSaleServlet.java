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

@WebServlet(name = "ProductHotSaleServlet", value = "/top-products")
public class ProductHotSaleServlet extends HttpServlet {
    private final CategoryService categoryService = new CategoryService();
    private final ProductService productService = new ProductService();

    private static final int PRODUCTS_PER_PAGE = 6;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            // Lấy orderId từ request (ví dụ: từ URL hoặc từ session nếu cần)


            // Gọi phương thức để lấy 5 sản phẩm xuất hiện nhiều nhất
            List<Product> topProducts = productService.getTop5MostFrequentProducts();

            // Set các sản phẩm vào request attribute
            request.setAttribute("topProducts", topProducts);

            // Forward đến trang JSP để hiển thị kết quả
            request.getRequestDispatcher("/WEB-INF/views/productHotSale.jsp").forward(request, response);
        } catch (NumberFormatException e) {
            // Trường hợp không có orderId hợp lệ
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid order ID");
        } catch (Exception e) {
            // Xử lý lỗi chung
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "An error occurred while fetching the top products.");
        }
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {}
}
