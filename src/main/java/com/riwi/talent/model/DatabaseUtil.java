package com.riwi.talent.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.InputStream;
import java.util.Properties;
import java.io.IOException;

/**
 * Utility for JDBC connection management.
 * MODERN (Java 7+): try-with-resources auto-closes Connection, PreparedStatement, ResultSet - prevents memory leaks.
 * LEGACY (pre-Java 7): Manual close in finally block:
 * finally {
 *   if (rs != null) try { rs.close(); } catch (SQLException e) {}
 *   if (stmt != null) try { stmt.close(); } catch (SQLException e) {}
 *   if (conn != null) try { conn.close(); } catch (SQLException e) {}
 * }
 * Risk: forget close -> resource leaks, NPE if null, verbose code.
 */
public class DatabaseUtil {
    private static final String DB_PROPERTIES = "/database.properties"; // User will create with: db.url=jdbc:postgresql://localhost:5432/talentdb, db.user=..., db.pass=...

    public static Connection getConnection() throws SQLException, IOException {
        Properties props = new Properties();
        try (InputStream input = DatabaseUtil.class.getResourceAsStream(DB_PROPERTIES)) {
            if (input == null) {
                throw new IOException("database.properties not found in resources. Create it with db.url, db.user, db.pass");
            }
            props.load(input);
        }
        String url = props.getProperty("db.url", "jdbc:h2:mem:talentdb;DB_CLOSE_DELAY=-1");
        String user = props.getProperty("db.user", "sa");
        String pass = props.getProperty("db.pass", "");
        return DriverManager.getConnection(url, user, pass);
    }
}
