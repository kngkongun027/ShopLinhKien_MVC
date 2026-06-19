package com.bookshopweb.servlet.admin.category;

import com.bookshopweb.beans.Category;
import com.bookshopweb.service.CategoryService;
import com.bookshopweb.utils.Protector;
import com.bookshopweb.utils.TextUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Optional;
// hiển thị thông tin chi tiết của một danh mục trong admin
@WebServlet(name = "CategoryDetailServlet", value = "/admin/categoryManager/detail")
// ở trên là phần khai báo servlet trong ứng dụng web
public class CategoryDetailServlet extends HttpServlet {
    // được khởi tạo và được dùng để lấy thông tin danh mục trong csdl
    private final CategoryService categoryService = new CategoryService();


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        long id = Protector.of(() -> Long.parseLong(request.getParameter("id"))).get(0L);
        Optional<Category> categoryFromServer = Protector.of(() -> categoryService.getById(id)).get(Optional::empty);

        // nếu danh mục tồn tại tiến hành xử lý và hiển thị ra view
        if (categoryFromServer.isPresent()) {
            Category category = categoryFromServer.get();
            category.setDescription(TextUtils.toParagraph(Optional.ofNullable(category.getDescription()).orElse("")));
            request.setAttribute("category", category);
            request.getRequestDispatcher("/WEB-INF/views/categoryDetailView.jsp").forward(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/admin/categoryManager");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {}
}
