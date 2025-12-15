package com.poly.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String DRIVER = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
    private static final String JDBC_URL = "jdbc:sqlserver://localhost:1433;databaseName=PolyOE;encrypt=false";
    private static final String DB_USER = "sa";
    private static final String DB_PASSWORD = "123456";

    /**
     * Phương thức tĩnh để lấy đối tượng Connection đến CSDL
     * @return Connection
     * @throws SQLException
     */
    public static Connection getConnection() throws SQLException {
        try {
            //  Load Driver
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            // Xử lý nếu driver không tìm thấy
            System.err.println("Lỗi: Không tìm thấy JDBC Driver.");
            throw new SQLException("JDBC Driver not found.", e);
        }

        //Thiết lập Connection
        return DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASSWORD);
    }
}