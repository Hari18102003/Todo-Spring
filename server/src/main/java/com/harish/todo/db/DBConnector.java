package com.harish.todo.db;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnector{

    private static String url;
    private static String user;
    private static String password;

    static {
        Properties properties = new Properties();
        try (InputStream input = DBConnector.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                System.out.println("Sorry, unable to find config.properties");
            }
            properties.load(input);
            url = properties.getProperty("db.url");
            user = properties.getProperty("db.user");
            password = properties.getProperty("db.password");

            if (url == null || user == null || password == null) {
                System.out.println("Database connection details are missing in config.properties");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Connection connectDB() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

}
