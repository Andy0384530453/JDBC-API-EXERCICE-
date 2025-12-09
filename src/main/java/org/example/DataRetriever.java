package org.example;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
public class DataRetriever {
    Connection c;

    public DataRetriever(Connection c) {
        this.c = c;
    }
    public List<Category> getAllCategories() throws SQLException {
        List<Category> categories = new ArrayList<>();
        Statement stmt = c.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT id_product_category, name FROM public.product_category");
        while (rs.next()) {
            int idcat = rs.getInt("id_product_category");
            String namecat = rs.getString("name");
            Category cat = new Category(idcat, namecat);
            categories.add(cat);
        }

        return categories;
    }
    public List<Product> getProductList (int page, int size) throws SQLException {
        List<Product> produits = new ArrayList<>();
        Statement stmt = c.createStatement();
        int offset = (page - 1 ) * size;
        ResultSet sr = stmt.executeQuery("SELECT product.id AS product_id ,product.name AS product_name ,product.price,product.creation_datetime, " +
                "product_category.id_product_category AS Category_id,product_category.name AS Category_name " +
                "FROM public.product INNER JOIN public.product_category " +
                "ON  product.id = product_category.id " +
                "LIMIT " + size + " OFFSET " + offset );

        while (sr.next()){
            int id = sr.getInt("product_id");
            String name = sr.getString("product_name");
            double price = sr.getDouble("price");
            LocalDateTime creationDateTime = sr.getObject("creation_datetime",LocalDateTime.class);

            int id_cat = sr.getInt("Category_id");
            String namecat = sr.getString("Category_name");

            Category c = new Category(id_cat,namecat);

            Product p = new Product(id,creationDateTime,name,price,c);
            produits.add(p);

        }

        return produits;

    }
    public List<Product> getProductsByCriteria(String productName, String categoryName,
                                               LocalDateTime creationMin, LocalDateTime creationMax) throws SQLException {


        List<Product> liste = new ArrayList<>();
        String psqlSelect = "SELECT product.id AS id_product, product.name AS product_name , product_category.name AS category_name, " +
                "product_category.id_product_category AS category_product , " +
                "product.price,product.creation_datetime " +
                "FROM product " +
                "INNER JOIN product_category " +
                "ON product.id = product_category.id " +
                "WHERE 323=323 ";


        if(productName != null){
             psqlSelect += "AND  product.name ILIKE ? ";
         }
        if (categoryName != null){
            psqlSelect += "AND product_category.name ILIKE ? ";
        }
        if (creationMin != null){
            psqlSelect += "AND creation_datetime > ? ";

        }
        if (creationMax != null){
            psqlSelect += "AND creation_datetime < ? ";
        }

        PreparedStatement pstmt = c.prepareStatement(psqlSelect);
        int index = 1;

        if (productName != null){
             pstmt.setString(index++,"%" + productName + "%");
         }


         if (categoryName != null){
             pstmt.setString(index++,"%"+categoryName+"%");
         }

         if (creationMin != null){
             pstmt.setObject(index++, creationMin);
         }

         if (creationMax != null){
             pstmt.setObject(index++, creationMax);
         }
         ResultSet rs = pstmt.executeQuery();
         
         while(rs.next()){
            int  catName = rs.getInt("category_product");
            String name = rs.getString("category_name");

            Category cat = new Category(catName,name);

            int idPro = rs.getInt("id_product");
            String namePro = rs.getString("product_name");
            LocalDateTime creationDateTime = rs.getObject("creation_datetime",LocalDateTime.class);
            double price = rs.getDouble("price");

            Product pro = new Product(idPro,creationDateTime,namePro,price,cat);
            liste.add(pro);
         }

         return liste;
    }
    public List<Product> getProductsByCriteria(String productName, String categoryName,
                                               LocalDateTime creationMin, LocalDateTime creationMax,
                                               int page, int size) throws SQLException {
        List<Product> liste = new ArrayList<>();
        String psqlSelect =
                "SELECT product.id AS id_product, product.name AS product_name, " +
                        "product_category.name AS category_name, product_category.id_product_category AS category_product, " +
                        "product.price, product.creation_datetime " +
                        "FROM product " +
                        "INNER JOIN product_category ON product.id = product_category.id " +
                        "WHERE 1=1 ";


        if (productName != null) {
            psqlSelect += "AND product.name ILIKE ? ";
        }
        if (categoryName != null) {
            psqlSelect += "AND product_category.name ILIKE ? ";
        }
        if (creationMin != null) {
            psqlSelect += "AND creation_datetime >= ? ";
        }
        if (creationMax != null) {
            psqlSelect += "AND creation_datetime <= ? ";
        }

        int offset = (page - 1) * size;
        psqlSelect += "ORDER BY product.id LIMIT ? OFFSET ?";

        PreparedStatement pstmt = c.prepareStatement(psqlSelect);
        int index = 1;

        if (productName != null) {
            pstmt.setString(index++, "%" + productName + "%");
        }
        if (categoryName != null) {
            pstmt.setString(index++, "%" + categoryName + "%");
        }
        if (creationMin != null) {
            pstmt.setObject(index++, creationMin);
        }
        if (creationMax != null) {
            pstmt.setObject(index++, creationMax);
        }


        pstmt.setInt(index++, size);
        pstmt.setInt(index, offset);

        ResultSet rs = pstmt.executeQuery();

        while (rs.next()) {
            int catId = rs.getInt("category_product");
            String catName = rs.getString("category_name");
            Category cat = new Category(catId, catName);

            int idPro = rs.getInt("id_product");
            String namePro = rs.getString("product_name");
            LocalDateTime creationDateTime = rs.getObject("creation_datetime", LocalDateTime.class);
            double price = rs.getDouble("price");

            Product pro = new Product(idPro, creationDateTime, namePro, price, cat);
            liste.add(pro);
        }

        return liste;
    }





}
