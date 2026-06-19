package com.bookshopweb.dto;

import java.util.StringJoiner;


    // khá giống cấu trúc file beans nhưng dùng thêm cái này mục đích là để tách biệt logic ứng dụng và truyền tải dữ liệu
    // tối ưu dữ liệu truyền tải, dễ bảo trì và tăng tính bảo mật
public class CartItemRequest {
    private final long userId;
    private final long productId;
    private final int quantity;

    public CartItemRequest(long userId,
                           long productId,
                           int quantity) {
        this.userId = userId;
        this.productId = productId;
        this.quantity = quantity;
    }

    public long getUserId() {
        return userId;
    }

    public long getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    // phương thức này tạo ra để hiển thị chuỗi cartItem 
    @Override
    public String toString() {
        return new StringJoiner(", ", CartItemRequest.class.getSimpleName() + "[", "]")
                .add("userId=" + userId)
                .add("productId=" + productId)
                .add("quantity=" + quantity)
                .toString();
    }
}
