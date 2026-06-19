package com.bookshopweb.service;

import com.bookshopweb.beans.Order;
import com.bookshopweb.dao.OrderDAO;

import java.util.List;

public class OrderService extends Service<Order, OrderDAO> implements OrderDAO {
    public OrderService() {
        super(OrderDAO.class);
    }


    @Override
    public List<Order> getOrderedPartByUserId(long userId, int limit, int offset) {
        return jdbi.withExtension(OrderDAO.class, dao -> dao.getOrderedPartByUserId(userId, limit, offset));
    }

    // đếm số lượng đơn hàng theo id người dùng
    @Override
    public int countByUserId(long userId) {
        return jdbi.withExtension(OrderDAO.class, dao -> dao.countByUserId(userId));
    }

    // hủy đơn hàng
    @Override
    public void cancelOrder(long id) {
        jdbi.useExtension(OrderDAO.class, dao -> dao.cancelOrder(id));
    }

    // đếm toàn bộ đơn hàng
    @Override
    public int count() {
        return jdbi.withExtension(OrderDAO.class, OrderDAO::count);
    }

    // xác nhận đơn hàng
    @Override
    public void confirm(long id) {
        jdbi.useExtension(OrderDAO.class, dao -> dao.confirm(id));
    }

    //
    @Override
    public void cancel(long id) {
        jdbi.useExtension(OrderDAO.class, dao -> dao.cancel(id));
    }

    @Override
    public void reset(long id) {
        jdbi.useExtension(OrderDAO.class, dao -> dao.reset(id));
    }
}
