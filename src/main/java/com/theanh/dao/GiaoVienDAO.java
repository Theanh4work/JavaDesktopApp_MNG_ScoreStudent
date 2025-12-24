package com.theanh.dao;
import com.theanh.database.DatabaseHelper; // Class kết nối bạn đã có
import com.theanh.models.GiaoVien;
import java.sql.*;

public class GiaoVienDAO {
    public GiaoVien checkLogin(String maGV, String password) {
        String sql = "SELECT * FROM GIAO_VIEN WHERE MA_GV = ? AND MAT_KHAU = ?";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, maGV);
            pstmt.setString(2, password);

            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                GiaoVien gv = new GiaoVien();
                gv.setMaGV(rs.getString("MA_GV"));
                gv.setHoTen(rs.getString("HO_TEN"));
                gv.setEmail(rs.getString("EMAIL"));
                return gv;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
