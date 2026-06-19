package com.bookshopweb.utils;

import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
// phương thức này nhận đầu vào là một chuỗi và thực hiện mã hóa thành một chuỗi khác viết hoa 'X'
public class HashingUtils {
    public static String hash(String s) {
        String hashed = "";
        try {
            // đây là thuật toán mã hóa tương tự như md5, hash,...
            MessageDigest md = MessageDigest.getInstance("MD5");
            md.update(s.getBytes(StandardCharsets.UTF_8));
            byte[] digest = md.digest();
            BigInteger bi = new BigInteger(1, digest);
            hashed = String.format("%0" + (digest.length << 1) + "X", bi);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        return hashed;
    }
}
