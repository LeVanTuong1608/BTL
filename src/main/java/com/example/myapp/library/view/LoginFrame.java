package com.example.myapp.library.view;

import com.example.myapp.library.model.User;
import com.example.myapp.library.service.AuthService;

import javax.swing.*;
import java.awt.*;
import java.util.Optional;

public class LoginFrame extends JFrame {
    private final AuthService authService = new AuthService();

    public LoginFrame() {
        super("Đăng nhập - Hệ thống quản lý thư viện");
        setSize(460, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(new Color(245, 247, 250));

        JLabel titleLabel = new JLabel("Hệ thống quản lý thư viện", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        formPanel.setOpaque(false);

        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();
        JButton loginButton = new JButton("Đăng nhập");
        JButton clearButton = new JButton("Xóa");
        JButton registerButton = new JButton("Đăng ký");

        formPanel.add(new JLabel("Tên đăng nhập"));
        formPanel.add(usernameField);
        formPanel.add(new JLabel("Mật khẩu"));
        formPanel.add(passwordField);
        formPanel.add(new JLabel());
        formPanel.add(loginButton);
        formPanel.add(new JLabel());
        formPanel.add(clearButton);
        formPanel.add(new JLabel());
        formPanel.add(registerButton);

        loginButton.addActionListener(e -> {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập tên đăng nhập và mật khẩu");
                return;
            }

            Optional<User> user = authService.login(username, password);
            if (user.isPresent()) {
                JOptionPane.showMessageDialog(this, "Đăng nhập thành công");
                new MainFrame(user.get());
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Sai tài khoản hoặc mật khẩu");
            }
        });

        clearButton.addActionListener(e -> {
            usernameField.setText("");
            passwordField.setText("");
        });

        registerButton.addActionListener(e -> {
            RegisterDialog dialog = new RegisterDialog(this);
            dialog.setVisible(true);
        });

        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        setContentPane(mainPanel);
        setVisible(true);
    }
}
