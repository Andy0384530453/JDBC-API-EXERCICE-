package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    String url = "jdbc:postgresql://localhost:5432/product_management_db";
    String user =  "product_manager_user";
    String mdp = "123456";

    public Connection getconn() throws SQLException {
        return DriverManager.getConnection(url,user,mdp);
    }

}
