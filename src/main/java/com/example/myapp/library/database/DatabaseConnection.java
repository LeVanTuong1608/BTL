package com.example.myapp.library.database;

import com.example.myapp.library.constant.AppConstants;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DatabaseConnection {
    private static volatile DatabaseConnection instance;
    private Connection connection;

    private DatabaseConnection() {
    }

    public static DatabaseConnection getInstance() {
        DatabaseConnection localInstance = instance;
        if (localInstance == null) {
            synchronized (DatabaseConnection.class) {
                localInstance = instance;
                if (localInstance == null) {
                    localInstance = new DatabaseConnection();
                    instance = localInstance;
                }
            }
        }
        return localInstance;
    }

    public Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(
                    AppConstants.DB_URL,
                    AppConstants.DB_USER,
                    AppConstants.DB_PASSWORD
            );
        }
        return connection;
    }
}
