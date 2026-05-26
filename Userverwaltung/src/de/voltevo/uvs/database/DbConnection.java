package de.voltevo.uvs.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {

	private static final String USER = "voltevo";
	private static final String PASSWORD = "voltevo";
	private static final String URL = "jdbc:mysql://localhost:3306/voltevo";

	private static Connection connection;

	public DbConnection() {
		if (connection == null) {
			try {
				connection = DriverManager.getConnection(URL, USER, PASSWORD);
				System.out.println("verbunden...");
			} catch (SQLException e) {
				System.out.println("Verbindung fehlgeschlagen...");
				e.printStackTrace();
			}
		}
	}

	public Connection getConnection() {
		return connection;
	}
}
