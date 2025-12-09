package org.example;


import org.example.Category;
import org.example.DBConnection;
import org.example.DataRetriever;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class Main {
    public static void main(String[] args) throws SQLException {

        DBConnection db = new DBConnection();

        try (Connection c = db.getconn()) {
            System.out.println("connexion reussie");

            DataRetriever dt = new DataRetriever(c);
            List<Category> categories = dt.getAllCategories();
            List<Product> produits = dt.getProductList(1,3);
            LocalDateTime dmin = LocalDateTime.of(2024, 1, 15, 9, 10, 0);
            LocalDateTime dmax = LocalDateTime.of(2024, 1, 16, 10, 30, 0);
            List<Product> p2 = dt.getProductList(2,6);
            List<Product> p3 = dt.getProductsByCriteria("Laptop Dell XPS","Informatique",dmin,dmax);


            System.out.println(produits);
            System.out.println(categories);
            System.out.println(p2);
            System.out.println(p3);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }



}
