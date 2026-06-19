package com.bookshopweb.beans;

import org.jetbrains.annotations.Nullable;

import java.time.LocalDateTime;
import java.util.StringJoiner;

// định nghĩa lớp Cart và khởi tạo các trường ..các thuộc tính trong bảng Cart

public class Cart {
    private long id;
    private long userId;
    private LocalDateTime createdAt;
    @Nullable
    private LocalDateTime updatedAt;

    // trong thư mục beans phải khởi tạo một constructor không có tham số (quy ước của beans)
    public Cart() {}


    // dùng thís để thực hiện phân biệt các thuộc tính của đối tượng
    public Cart(long id,
                long userId,
                LocalDateTime createdAt,
                @Nullable LocalDateTime updatedAt) {
        this.id = id;
        this.userId = userId;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // khởi tạo các phương thức get và set là để đọc và thay đổi giá trị của từng thuộc tính
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Nullable
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(@Nullable LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }


    // phương thức này dùng để in ra trạng thái của Cart dưới dạng chuỗi để đọc , hiển thị
    @Override
    public String toString() {
        return new StringJoiner(", ", Cart.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("userId=" + userId)
                .add("createdAt=" + createdAt)
                .add("updatedAt=" + updatedAt)
                .toString();
    }
}
