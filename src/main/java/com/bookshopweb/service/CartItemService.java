package com.bookshopweb.service;

import com.bookshopweb.beans.CartItem;
import com.bookshopweb.dao.CartItemDAO;

import java.util.List;
import java.util.Optional;

// thực hiện một số hành động liên quan đến giỏ hàng
public class CartItemService extends Service<CartItem, CartItemDAO> implements CartItemDAO {
    public CartItemService() {
        super(CartItemDAO.class);
    }


    // lấy toàn bộ sản phẩm trong giỏ hàng
    @Override
    public List<CartItem> getByCartId(long cartId) {
        return jdbi.withExtension(CartItemDAO.class, dao -> dao.getByCartId(cartId));
    }

    // lấy id giỏ hàng và sản phẩm theo một id cụ thể
    @Override
    public Optional<CartItem> getByCartIdAndProductId(long cartId, long productId) {
        return jdbi.withExtension(CartItemDAO.class, dao -> dao.getByCartIdAndProductId(cartId, productId));
    }



    // tính tổng tiền cho một người dùng cụ thể
    @Override
    public int sumQuantityByUserId(long userId) {
        return jdbi.withExtension(CartItemDAO.class, dao -> dao.sumQuantityByUserId(userId));
    }
}
