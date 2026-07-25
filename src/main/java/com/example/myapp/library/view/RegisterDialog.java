package com.example.myapp.library.view;

import com.example.myapp.library.service.AuthService;

import javax.swing.*;
import java.awt.*;

public class RegisterDialog extends JDialog {
    private final AuthService authService = new AuthService();
    private final JTextField usernameField = new JTextField();
    private final JPasswordField passwordField = new JPasswordField();
    private final JTextField fullNameField = new JTextField();
    private final JTextField emailField = new JTextField();
    private final JTextField phoneField = new JTextField();

    public RegisterDialog(Window owner) {
        super(owner, "Đăng ký tài khoản", ModalityType.APPLICATION_MODAL);
        setSize(460, 400);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout(10, 10));

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(new Color(245, 247, 250));

        JLabel titleLabel = new JLabel("Tạo tài khoản mới", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        formPanel.setOpaque(false);
        formPanel.add(new JLabel("Tên đăng nhập"));
        formPanel.add(usernameField);
        formPanel.add(new JLabel("Mật khẩu"));
        formPanel.add(passwordField);
        formPanel.add(new JLabel("Họ và tên"));
        formPanel.add(fullNameField);
        formPanel.add(new JLabel("Email"));
        formPanel.add(emailField);
        formPanel.add(new JLabel("Số điện thoại"));
        formPanel.add(phoneField);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setOpaque(false);
        JButton registerButton = new JButton("Đăng ký");
        JButton cancelButton = new JButton("Hủy");
        buttonPanel.add(cancelButton);
        buttonPanel.add(registerButton);

        registerButton.addActionListener(e -> doRegister());
        cancelButton.addActionListener(e -> dispose());

        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        setContentPane(mainPanel);
    }

    private void doRegister() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String fullName = fullNameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();

        if (username.isEmpty() || password.isEmpty() || fullName.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ tên đăng nhập, mật khẩu, họ tên và email");
            return;
        }

        // Kiểm tra định dạng email cơ bản
        if (!email.contains("@") || !email.contains(".")) {
            JOptionPane.showMessageDialog(this,
                    "Email không hợp lệ. Vui lòng nhập đúng định dạng email (vd: example@gmail.com)");
            return;
        }

        try {
            boolean success = authService.register(username, password, fullName, email, phone);
            if (success) {
                JOptionPane.showMessageDialog(this, "Đăng ký thành công. Bạn có thể đăng nhập ngay.");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Tên đăng nhập đã tồn tại");
            }
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }
}
