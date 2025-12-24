package com.theanh.dao;
import com.theanh.database.DatabaseHelper;
import com.theanh.models.Diem;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DiemDAO {

    // 1. Lưu điểm (Nếu chưa có thì Insert, có rồi thì Update - kỹ thuật Merge hoặc check exist)
    public boolean saveDiem(Diem diem) {
        // Kiểm tra xem sinh viên này đã có điểm môn này chưa
        if (checkDiemExists(diem.getMaSV(), diem.getMaMH(), diem.getHocKy())) {
            return updateDiem(diem);
        } else {
            return insertDiem(diem);
        }
    }

    private boolean checkDiemExists(String maSV, String maMH, int hocKy) {
        String sql = "SELECT COUNT(*) FROM DIEM WHERE MA_SV=? AND MA_MH=? AND HOC_KY=?";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, maSV);
            pstmt.setString(2, maMH);
            pstmt.setInt(3, hocKy);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) return rs.getInt(1) > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    private boolean insertDiem(Diem diem) {
        // Dùng Sequence SEQ_DIEM.NEXTVAL cho MA_DIEM
        String sql = "INSERT INTO DIEM (MA_DIEM, MA_SV, MA_MH, MA_GV, HOC_KY, NAM_HOC, DIEM_SO, GHI_CHU) " +
                "VALUES (SEQ_DIEM.NEXTVAL, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, diem.getMaSV());
            pstmt.setString(2, diem.getMaMH());
            pstmt.setString(3, diem.getMaGV());
            pstmt.setInt(4, diem.getHocKy());
            pstmt.setString(5, diem.getNamHoc());
            pstmt.setDouble(6, diem.getDiemSo());
            pstmt.setString(7, diem.getGhiChu());
            return pstmt.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    private boolean updateDiem(Diem diem) {
        String sql = "UPDATE DIEM SET DIEM_SO=?, GHI_CHU=?, MA_GV=?, NGAY_NHAP=SYSDATE " +
                "WHERE MA_SV=? AND MA_MH=? AND HOC_KY=?";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, diem.getDiemSo());
            pstmt.setString(2, diem.getGhiChu());
            pstmt.setString(3, diem.getMaGV());
            pstmt.setString(4, diem.getMaSV());
            pstmt.setString(5, diem.getMaMH());
            pstmt.setInt(6, diem.getHocKy());
            return pstmt.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    // Lấy bảng điểm View (Dùng cho report hoặc xem tổng kết)
    public ResultSet getBangDiemTrungBinh(String maLop) {
        // Trả về ResultSet để dễ đổ vào JTable hoặc Report
        // Lưu ý: View V_DIEM_TB đã được tạo trong DB
        return null; // Bạn tự implement query: SELECT * FROM V_DIEM_TB WHERE MA_LOP = ?
    }
}
