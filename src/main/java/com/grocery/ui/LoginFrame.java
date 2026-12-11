
package com.grocery.ui;

import com.grocery.dao.UserDAO;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField emailField;
    private JPasswordField passwordField;

    public LoginFrame() {

        setTitle("Grocery Store - Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(
                BorderFactory.createEmptyBorder(30, 25, 30, 25)
        );

        emailField = new JTextField();
        passwordField = new JPasswordField();

        panel.add(new JLabel("Email:"));
        panel.add(emailField);

        panel.add(new JLabel("Password:"));
        panel.add(passwordField);

        JButton loginButton = new JButton("Login");
        JButton registerButton = new JButton("Register");

        panel.add(loginButton);
        panel.add(registerButton);

        add(panel);

        loginButton.addActionListener(e -> loginUser());

        registerButton.addActionListener(e -> {
            new RegisterFrame().setVisible(true);
        });
    }

    private void loginUser() {

        String email = emailField.getText().trim();
        String password =
                new String(passwordField.getPassword());

        if (email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "Please enter Email and Password!"
            );
            return;
        }

        UserDAO userDAO = new UserDAO();

        if (userDAO.loginUser(email, password)) {
            JOptionPane.showMessageDialog(
                    this, "Login Successful! Welcome."
            );
        } else {
            JOptionPane.showMessageDialog(
                    this, "Invalid Email or Password!"
            );
        }
    }
}
