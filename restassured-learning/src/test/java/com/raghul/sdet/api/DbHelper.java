package com.raghul.sdet.api;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DbHelper {

	private static final String URL =
			"jdbc:mysql://localhost:3306/sdet_practice?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
	private static final String USER = "root";

    private static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, System.getenv("SDET_DB_PASSWORD"));
    }

    public static String findEmailById(int id) throws SQLException {
        String sql = "SELECT email FROM api_customers WHERE id = ?";
        try (Connection c = connect(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getString("email") : null;
            }
        }
    }

    public static void deleteById(int id) throws SQLException {
        String sql = "DELETE FROM api_customers WHERE id = ?";
        try (Connection c = connect(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}