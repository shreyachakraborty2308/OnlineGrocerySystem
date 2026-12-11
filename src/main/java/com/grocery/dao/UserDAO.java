
package com.grocery.dao;

import com.grocery.database.DBConnection;
import com.grocery.database.PasswordUtil;
import com.grocery.model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    // USER REGISTRATION
    public boolean registerUser(User user) {

        String sql = "INSERT INTO users "
                + "(name, email, password, phone, address) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                return false;
            }

            String hashedPassword =
                    PasswordUtil.hashPassword(user.getPassword());

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setString(1, user.getName());
                statement.setString(2, user.getEmail());
                statement.setString(3, hashedPassword);
                statement.setString(4, user.getPhone());
                statement.setString(5, user.getAddress());

                return statement.executeUpdate() > 0;
            }

        } catch (Exception e) {
            System.out.println("Registration Failed!");
            e.printStackTrace();
            return false;
        }
    }

    // USER LOGIN
    public boolean loginUser(String email, String password) {

        String sql = "SELECT password FROM users WHERE email = ?";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                return false;
            }

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setString(1, email);

                try (ResultSet result = statement.executeQuery()) {

                    if (result.next()) {

                        String storedPassword =
                                result.getString("password");

                        return PasswordUtil.verifyPassword(
                                password, storedPassword
                        );
                    }
                }
            }

        } catch (Exception e) {
            System.out.println("Login Failed!");
            e.printStackTrace();
        }

        return false;
    }
}
