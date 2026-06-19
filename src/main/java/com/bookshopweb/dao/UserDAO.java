package com.bookshopweb.dao;

import com.bookshopweb.beans.User;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.customizer.Define;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

import java.util.List;
import java.util.Optional;

@RegisterBeanMapper(User.class)
public interface UserDAO extends DAO<User> {

    // thêm mới người dùng
    @Override
    @SqlUpdate("INSERT INTO user VALUES (default, :username, :password, :fullname, " +
               ":email, :phoneNumber, :gender, :address, :role)")
    @GetGeneratedKeys("id")

    // annotation bind đến lớp User đã khởi tạo
    long insert(@BindBean User user);

    // cập nhật bản ghi
    @Override
    @SqlUpdate("UPDATE user SET username = :username, password = :password, fullname = :fullname, " +
               "email = :email, phoneNumber = :phoneNumber, gender = :gender, address = :address, role = :role " +
               "WHERE id = :id")
    void update(@BindBean User user);

    // xóa bản ghi
    @Override
    @SqlUpdate("DELETE FROM user WHERE id = :id")
    void delete(@Bind("id") long id);


    // lấy bản ghi với id cụ thể
    @Override
    @SqlQuery("SELECT * FROM user WHERE id = :id")
    Optional<User> getById(@Bind("id") long id);

    // lấy tất cả bản ghi từ bảng user
    @Override
    @SqlQuery("SELECT * FROM user")
    List<User> getAll();


    // lấy giới hạn bản ghi với vị trí nhất định
    @Override
    @SqlQuery("SELECT * FROM user LIMIT :limit OFFSET :offset")
    List<User> getPart(@Bind("limit") int limit, @Bind("offset") int offset);



    @Override
    @SqlQuery("SELECT * FROM user ORDER BY <orderBy> <orderDir> LIMIT :limit OFFSET :offset")
    List<User> getOrderedPart(@Bind("limit") int limit, @Bind("offset") int offset,
                              @Define("orderBy") String orderBy, @Define("orderDir") String orderDir);

    // lấy bản ghi theo username
    @SqlQuery("SELECT * FROM user WHERE username = :username")
    Optional<User> getByUsername(@Bind("username") String username);


    // thay đổi mật khẩu
    @SqlUpdate("UPDATE user SET password = :newPassword  WHERE id = :userId")
    void changePassword(@Bind("userId") long userId, @Bind("newPassword") String newPassword);

    // lấy bản ghi theo trường email
    @SqlQuery("SELECT * FROM user WHERE email = :email")
    Optional<User> getByEmail(@Bind("email") String email);


    // lấy bản ghi theo trường điện thoại
    @SqlQuery("SELECT * FROM user WHERE phoneNumber = :phoneNumber")
    Optional<User> getByPhoneNumber(@Bind("phoneNumber") String phoneNumber);

    // đếm số lượng từ bảng user
    @SqlQuery("SELECT COUNT(id) FROM user")
    int count();
}
