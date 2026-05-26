package de.voltevo.uvs.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import de.voltevo.uvs.database.DbConnection;
import de.voltevo.uvs.model.User;

public class UserService implements IUserService {
	private DbConnection db;

	public UserService() {
		db = new DbConnection();

	}

	@Override
	public boolean createUSer(User user) {
		int result = 0;
		String sql = "INSERT INTO USER (name, vorname, username) values (?,?,?)";
		Connection connection = db.getConnection();

		try {
			PreparedStatement stmt = connection.prepareStatement(sql);
			stmt.setString(1, user.getName());
			stmt.setString(2, user.getVorname());
			stmt.setString(3, user.getUsername());
			result = stmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		boolean created = result == 1 ? true : false;
		if (created) {
			System.out.println("User wurde erfogreich gespeichert");
		} else {
			System.out.println("Fehler: Insert Query konnte nicht durchgeführt werden");
		}

		return created;
	}

	@Override
	public User selectUserByUsername(String username) {
		User user = null;
		String sql = "select * from user where username = ?";
		Connection connection = db.getConnection();
		try {
			PreparedStatement stmt = connection.prepareStatement(sql);
			stmt.setString(1, username);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				user = new User();
				user.setName(rs.getString("name"));
				user.setVorname(rs.getString("vorname"));
				user.setUsername(rs.getString("username"));

				System.out.println("User wurde gefunden...");

			}

		} catch (SQLException e) {
			System.out.println("Fehler: SelectUserByUsername Query konnte nicht ausgeführt werden...");
			e.printStackTrace();
		}

		return user;
	}

	@Override
	public List<User> selectAllUser() {
		List<User> list = new ArrayList<User>();
		String sql = "SELECT * from user";
		Connection connection = db.getConnection();
		try {
			PreparedStatement stmt = connection.prepareStatement(sql);
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				User user = new User();
				user.setName(rs.getString("name"));
				user.setVorname(rs.getString("vorname"));
				user.setUsername(rs.getString("username"));
				list.add(user);
			}
		} catch (SQLException e) {
			System.out.println("Fehler: SelectAllUser Query konnte nicht ausgeführt werden...");
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public boolean updateUser(User user) {
		int result = 0;
		String sql = "UPDATE user SET name = ? , vorname = ? where username = ?";
		Connection connection = db.getConnection();
		try {
			PreparedStatement stmt = connection.prepareStatement(sql);
			stmt.setString(1, user.getName());
			stmt.setString(2, user.getVorname());
			stmt.setString(3, user.getUsername());
			result = stmt.executeUpdate();

		} catch (SQLException e) {

			e.printStackTrace();
		}

		boolean updated = result == 1 ? true : false;
		if (updated) {
			System.out.println("User Update erfolgreich...");
		} else {
			System.out.println("Fehler: UpdateUser Query konnte nicht ausgeführt werden...");
		}

		return updated;

	}

	@Override
	public boolean deleteUserByUsername(String username) {
		int result = 0;
		String sql = "DELETE FROM user where username = ?";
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
			System.out.println("Der User " + username + " wurde entfernt...");
		} else {
			System.out.println("Fehler: deleteUserByUsername Query konnte nicht ausgeführt werden...");
		}

		return deleted;

	}

}
