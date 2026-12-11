
package com.grocery.ui;

import com.grocery.dao.UserDAO;
import com.grocery.model.User;

import javax.swing.*;
import java.awt.*;

public class RegisterFrame extends JFrame {

    private JTextField nameField, emailField, phoneField;
    private JPasswordField passwordField;
    private JTextArea addressArea;

    public RegisterFrame() {

        setTitle("Grocery Store - Registration");
        setSize(450, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        nameField = new JTextField();
        emailField = new JTextField();
        passwordField = new JPasswordField();
        phoneField = new JTextField();
        addressArea = new JTextArea(3, 20);

        panel.add(new JLabel("Full Name:"));
        panel.add(nameField);

        panel.add(new JLabel("Email:"));
        panel.add(emailField);

        panel.add(new JLabel("Password:"));
        panel.add(passwordField);

        panel.add(new JLabel("Phone:"));
        panel.add(phoneField);

        panel.add(new JLabel("Address:"));
        panel.add(new JScrollPane(addressArea));

        JButton registerButton = new JButton("Register");
        JButton clearButton = new JButton("Clear");

        panel.add(registerButton);
        panel.add(clearButton);

        add(panel);

        registerButton.addActionListener(e -> registerUser());
        clearButton.addActionListener(e -> clearFields());
    }

    private void registerUser() {

        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());
        String phone = phoneField.getText().trim();
        String address = addressArea.getText().trim();

        if (name.isEmpty() || email.isEmpty()
                || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Name, Email and Password are required!");
            return;
        }

        User user = new User(name, email, password, phone, address);

        UserDAO userDAO = new UserDAO();

        if (userDAO.registerUser(user)) {
            JOptionPane.showMessageDialog(this,
                    "Registration Successful!");

            clearFields();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Registration Failed! Email may already exist.");
        }
    }

    private void clearFields() {
        nameField.setText("");
        emailField.setText("");
        passwordField.setText("");
        phoneField.setText("");
        addressArea.setText("");
    }
}
