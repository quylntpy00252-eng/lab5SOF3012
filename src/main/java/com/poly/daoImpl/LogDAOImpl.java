package com.poly.daoImpl;

import com.poly.utils.DBConnection;
import com.poly.entity.Log;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

public class LogDAOImpl {

    // Phương thức tạo Log mới
    public void create(Log log) {
        // [cite: 159]
        String sql = "INSERT INTO Logs (Url, Time, Username) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, log.getUrl());
            ps.setTimestamp(2, new java.sql.Timestamp(log.getTime().getTime()));
            ps.setString(3, log.getUsername());

            ps.executeUpdate();

            // Lấy ID tự tăng vừa tạo
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    log.setId(rs.getLong(1));
                }
            }

        } catch (SQLException e) {
            System.err.println("Lỗi khi ghi Log vào CSDL: " + e.getMessage());
        }
    }
}