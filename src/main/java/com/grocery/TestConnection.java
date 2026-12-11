
package com.grocery;

import com.grocery.database.DBConnection;
import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {

        Connection connection = DBConnection.getConnection();

        if (connection != null) {
            System.out.println("JDBC Test Successful!");
        } else {
            System.out.println("JDBC Test Failed!");
        }
    }
}
