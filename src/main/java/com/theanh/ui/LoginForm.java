package com.theanh.ui;

import com.theanh.dao.GiaoVienDAO;
import com.theanh.models.GiaoVien;
import com.theanh.utils.AuthSession;

import javax.swing.*;

public class LoginForm {
    private JPanel panel1;
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnDangNhap;
    private JButton btnDangKy;
    btnDangNhap.addActionListener(e -> {
        String user = txtUsername.getText();
        String pass = new String(txtPassword.getPassword());

        GiaoVienDAO dao = new GiaoVienDAO();
        GiaoVien gv = dao.checkLogin(user, pass);

        if (gv != null) {
            // 1. Lưu session
            AuthSession.login(gv);

            // 2. Chuyển màn hình
            MainForm main = new MainForm();
            main.setVisible(true);
            this.dispose(); // Đóng form login
        } else {
            JOptionPane.showMessageDialog(this, "Sai tài khoản hoặc mật khẩu!");
        }
    }

    private void dispose() {
    };
}
