package de.voltevo.uvs.model;

import java.time.LocalDateTime;
import java.util.Date;

public class Login {
	private int id;
	private String username;
	private String password;	
	private LocalDateTime createdAt;
	private boolean isExpeierd;
	private boolean isBlocked;
	private Date lastLogin;
	private User user;

	public Login(String username) {
		this.username = username;
	}

	public Login(String username, String password) {
		this.username = username;
		this.password = password;		
	}

	public Login(int id, String username, String password, LocalDateTime createdAt, boolean isExpeierd,
			boolean isBlocked, Date lastLogin) {
		this.id = id;
		this.username = username;
		this.password = password;
		this.createdAt = createdAt;
		this.isExpeierd = isExpeierd;
		this.isBlocked = isBlocked;
		this.lastLogin = lastLogin;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	
	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public boolean isExpeierd() {
		return isExpeierd;
	}

	public void setExpeierd(boolean isExpeierd) {
		this.isExpeierd = isExpeierd;
	}

	public boolean isBlocked() {
		return isBlocked;
	}

	public void setBlocked(boolean isBlocked) {
		this.isBlocked = isBlocked;
	}

	public Date getLastLogin() {
		return lastLogin;
	}

	public void setLastLogin(Date lastLogin) {
		this.lastLogin = lastLogin;
	}
	
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}

	@Override
	public String toString() {
		return "login [id=" + id + ", username=" + username + ", password=" + password + ", createdAt=" + createdAt
				+ ", isExpeierd=" + isExpeierd + ", isBlocked=" + isBlocked + ", lastLogin=" + lastLogin + "]";
	}

}
