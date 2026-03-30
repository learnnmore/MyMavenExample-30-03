package org.example;
import java.sql.*;
public class DbConnection {
        public static void main(String[] args) {
            Connection connection = null;
            try {
                // Load MySQL JDBC driver
                Class.forName("com.mysql.cj.jdbc.Driver");
                // Establish connection
                connection = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/sales_db", "root", "admin"
                );
                System.out.println("conected"+connection);
                // Create statement
                Statement statement = connection.createStatement();
                // Execute query
                ResultSet resultSet = statement.executeQuery("SELECT * FROM sales_data");
                // Process results
                while (resultSet.next()) {
                    System.out.println(resultSet);
                }
                // Close resources
                resultSet.close();
                statement.close();
                connection.close();
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }

