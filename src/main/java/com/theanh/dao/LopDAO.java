package com.theanh.dao;
import com.theanh.database.DatabaseHelper;
import com.theanh.models.Lop;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LopDAO {
    public List<Lop> getLopByGiaoVien(String maGV) {
        List<Lop> list = new ArrayList<>();
        String sql = "SELECT * FROM LOP WHERE MA_GV = ?"; // Chỉ lấy lớp của GV đó

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, maGV);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Lop lop = new Lop();
                lop.setMaLop(rs.getString("MA_LOP"));
                lop.setTenLop(rs.getString("TEN_LOP"));
                list.add(lop);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
}
