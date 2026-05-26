package de.voltevo.uvs.service;

import java.time.LocalDateTime;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import de.voltevo.uvs.database.DbConnection;
import de.voltevo.uvs.model.Login;
import de.voltevo.uvs.model.User;

public class LoginService implements ILoginService {
	private DbConnection db;

	public LoginService() {
		db = new DbConnection();

	}

	@Override
	public boolean createNewUserDefaultLoginData(Login login) {
		int result = 0;
		String sql = "INSERT INTO LOGIN (username) values (?)";
		Connection connection = db.getConnection();
		try {
			PreparedStatement stmt = connection.prepareStatement(sql);			
			stmt.setString(1, login.getUsername());						
			result = stmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		boolean created = result == 1 ? true : false;
		if (created) {
			System.out.println("Login wurde erfolgreich gespeichert...");
		} else {
			System.out.println("Fehler: Login wurde keinem username hinzugefügt... ");
		}
		return created;
	}
	@Override
	public boolean createNewUserLoginDataWithGivenPassword(Login login) {
		int result = 0;
		String sql = "INSERT INTO LOGIN (username, password) values (?,?)";
		Connection connection = db.getConnection();
		try {
			PreparedStatement stmt = connection.prepareStatement(sql);			
			stmt.setString(1, login.getUsername());
			stmt.setString(2, login.getPassword());
			result = stmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		boolean created = result == 1 ? true : false;
		if (created) {
			System.out.println("Login wurde erfolgreich gespeichert...");
		} else {
			System.out.println("Fehler: Login wurde keinem username hinzugefügt... ");
		}
		return created;
	}
	
	 
	
	

	@Override
	public Login selectUserloginByUsername(String username) {
		Login login = null;
		// String sql = "select * from login where username = ?";
		
		String sql = "select l.*, u.name, u.vorname from login l "
				     + " join user u on u.username = l.username"
				     + " where l.username = ? ";
		Connection connection = db.getConnection();
		try {
			PreparedStatement stmt = connection.prepareStatement(sql);
			stmt.setString(1, username);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				int id = rs.getInt("Id");
				String password = rs.getString("Password");
				LocalDateTime createdAt = rs.getTimestamp("createdAt").toLocalDateTime();
				boolean isExpeired = rs.getBoolean("isExpeierd");
				boolean isBlocked = rs.getBoolean("isBlocked");
				java.sql.Date lastLogin = rs.getDate("lastlogin");
				login = new Login(id, username, password, createdAt, isExpeired, isBlocked, lastLogin);
				String name = rs.getString("name");
				String vorname = rs.getString("vorname");				
				User user = new User(username, name, vorname);
				login.setUser(user);
				System.out.println("Login wurde gefunden...");
			}
		} catch (SQLException e) {
			System.out.println("Fehler: selectUserloginByUsername Query konnte nicht ausgeführt werden...");
			e.printStackTrace();
		}
		return login;
	}

	@Override
	public boolean updateUserPassword(Login login) {
		int result = 0;
		String sql = "UPDATE login SET password = ? where username = ?";
		Connection connection = db.getConnection();
		try {
			PreparedStatement stmt = connection.prepareStatement(sql);
			stmt.setString(1, login.getPassword());
			stmt.setString(2, login.getUsername());
			result = stmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		boolean updated = result == 1 ? true : false;
		if (updated) {
			System.out.println("Password Update erfolgreich...");
		} else {
			System.out.println("Fehler: UpdateUserPassword Query konnte nicht ausgeführt werden...");
		}

		return updated;

	}

	@Override
	public boolean deleteUserLoginByUsername(String username) {		
		int result = 0;
		String sql = "DELETE FROM login where username = ?";
		Connection connection = db.getConnection();
		try {
			PreparedStatement stmt = connection.prepareStatement(sql);
			stmt.setString(1, username);
			result = stmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		boolean deleted = result == 1 ? true : false;
		if (deleted) {
			System.out.println("Der Login von " + username + " wurde entfernt...");
		} else {
			System.out.println("Fehler: deleteUserLoginByUsername Query konnte nicht ausgeführt werden...");
		}

		return deleted;

	}

	@Override
	public boolean accountSperren(String username) {
		int result = 0;
		String sql = "UPDATE login SET isBlocked = ? WHERE username = ?";
		Connection connection = db.getConnection();

		try {
			PreparedStatement stmt = connection.prepareStatement(sql);
			stmt.setBoolean(1, true);
			stmt.setString(2, username);
			result = stmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		boolean closed = result == 1;
		if (closed) {
			System.out.println("Account wurde gesperrt...");
		} else {
			System.out.println("Fehler: Account konnte nicht gesperrt werden...");
		}

		return closed;
	}

	@Override
	public boolean accountEntsperren(String username) {
		int result = 0;
		String sql = "UPDATE login SET isBlocked = ? WHERE username = ?";
		Connection connection = db.getConnection();

		try {
			PreparedStatement stmt = connection.prepareStatement(sql);
			stmt.setBoolean(1, false);
			stmt.setString(2, username);

			result = stmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		boolean unlocked = result == 1;

		if (unlocked) {
			System.out.println("Account wurde entsperrt...");
		} else {
			System.out.println("Fehler: Account konnte nicht entsperrt werden...");
		}

		return unlocked;
	}
}
