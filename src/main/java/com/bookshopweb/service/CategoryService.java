package com.bookshopweb.service;

import com.bookshopweb.beans.Category;
import com.bookshopweb.dao.CategoryDAO;

import java.util.Optional;

public class CategoryService extends Service<Category, CategoryDAO> implements CategoryDAO {
    public CategoryService() {
        super(CategoryDAO.class);
    }

    // sử dụng để lấy tên danh mục dựa theo ID của sản phẩm
    @Override
    public Optional<Category> getByProductId(long productId) {
        return jdbi.withExtension(CategoryDAO.class, dao -> dao.getByProductId(productId));
    }


    // dùng để đếm số lượng xem có bao nhiêu danh mục
    @Override
    public int count() {
        return jdbi.withExtension(CategoryDAO.class, CategoryDAO::count);
    }
}
