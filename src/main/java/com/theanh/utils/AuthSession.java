package com.theanh.utils;
import com.theanh.models.GiaoVien;

public class AuthSession {
    // Biến tĩnh lưu trữ giáo viên đang đăng nhập
    private static GiaoVien currentGiaoVien = null;

    public static void login(GiaoVien gv) {
        currentGiaoVien = gv;
    }

    public static void logout() {
        currentGiaoVien = null;
    }

    public static GiaoVien getCurrentGiaoVien() {
        return currentGiaoVien;
    }

    public static boolean isLoggedIn() {
        return currentGiaoVien != null;
    }
}
