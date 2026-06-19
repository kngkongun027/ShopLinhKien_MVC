package com.bookshopweb.service;

import com.bookshopweb.beans.OrderItem;
import com.bookshopweb.dao.OrderItemDAO;

import java.util.List;

public class OrderItemService extends Service<OrderItem, OrderItemDAO> implements OrderItemDAO {
    public OrderItemService() {
        super(OrderItemDAO.class);
    }

    // chèn số lượng lớn OrderItem vào csdl
    @Override
    public void bulkInsert(List<OrderItem> orderItems) {
        jdbi.useExtension(OrderItemDAO.class, dao -> dao.bulkInsert(orderItems));
    }

    // lấy tên sản phẩm theo order id
    @Override
    public List<String> getProductNamesByOrderId(long orderId) {
        return jdbi.withExtension(OrderItemDAO.class, dao -> dao.getProductNamesByOrderId(orderId));
    }

    // lấy order theo id cụ thể
    @Override
    public List<OrderItem> getByOrderId(long orderId) {
        return jdbi.withExtension(OrderItemDAO.class, dao -> dao.getByOrderId(orderId));
    }
}
