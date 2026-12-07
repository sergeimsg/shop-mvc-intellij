package com.shop.util;
import java.io.InputStream; import java.sql.*; import java.util.Properties;
public class DatabaseConnection {
    private static final Properties P = new Properties();
    static { try (InputStream in=DatabaseConnection.class.getClassLoader().getResourceAsStream("db.properties")) {
        if(in==null) throw new RuntimeException("db.properties not found"); P.load(in);
        Class.forName("org.postgresql.Driver");
    } catch(Exception e){throw new RuntimeException("Database configuration error",e);} }
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(P.getProperty("db.url"),P.getProperty("db.user"),P.getProperty("db.password"));
    }
}
