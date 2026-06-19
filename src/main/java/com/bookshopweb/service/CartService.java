package com.bookshopweb.service;

import com.bookshopweb.beans.Cart;
import com.bookshopweb.dao.CartDAO;

import java.util.Optional;

public class CartService extends Service<Cart, CartDAO> implements CartDAO {
    public CartService() {
        super(CartDAO.class);
    }

    // thấy sản phẩm trong giỏ hàng theo id người dùng
    @Override
    public Optional<Cart> getByUserId(long userId) {
        return jdbi.withExtension(CartDAO.class, dao -> dao.getByUserId(userId));
    }

    // tính số lượng sản phẩm theo id người dùng
    @Override
    public int countCartItemQuantityByUserId(long userId) {
        return jdbi.withExtension(CartDAO.class, dao -> dao.countCartItemQuantityByUserId(userId));
    }


    // trả về số lượng của đơn hàng người dùng
    @Override
    public int countOrderByUserId(long userId) {
        return jdbi.withExtension(CartDAO.class, dao -> dao.countOrderByUserId(userId));
    }

    // trả về số lượng đơn hàng mà đang trong trạng thái đang giao hàng
    @Override
    public int countOrderDeliverByUserId(long userId) {
        return jdbi.withExtension(CartDAO.class, dao -> dao.countOrderDeliverByUserId(userId));
    }


    // trả về số lượng đơn hàng mà ở trạng thái đã nhận
    @Override
    public int countOrderReceivedByUserId(long userId) {
        return jdbi.withExtension(CartDAO.class, dao -> dao.countOrderReceivedByUserId(userId));
    }
}
