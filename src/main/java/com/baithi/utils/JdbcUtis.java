// java
package com.baithi.utils;

import com.baithi.exception.BusinessException;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.util.Properties;

public class JdbcUtis {
    public static Connection getConnection() throws SQLException, IOException {
        String path= "src/main/resources/database.properties";
        try (FileInputStream fie = new FileInputStream(path)){
            Properties prop = new Properties();
            prop.load(fie);

            String url = prop.getProperty("url");
            String username = prop.getProperty("username");
            String password = prop.getProperty("password");
            return DriverManager.getConnection(url,username,password);

        }
        catch (FileNotFoundException e) {
            throw new FileNotFoundException("File not found");
        }

    }

    public static void checkConnection() {
        try (Connection connection = getConnection()) {
            System.out.println("Connected to the database"+connection.getCatalog());
        }
        catch (SQLException e) {
            throw new BusinessException("Ket noi that bai"+e.getMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    // close connection
    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                System.err.println("Lỗi khi đóng kết nối: " + e.getMessage());
            }
        }
    }
}
