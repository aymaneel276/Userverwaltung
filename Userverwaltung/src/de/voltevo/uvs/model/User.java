package de.voltevo.uvs.model;

public class User {	
	private String username;
	private String name;
	private String vorname;

	public User() {
	}

	public User(String username, String name, String vorname) {
		this.username = username;
		this.name = name;
		this.vorname = vorname;		
	}

	

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getVorname() {
		return vorname;
	}

	public void setVorname(String vorname) {
		this.vorname = vorname;
	}

	@Override
	public String toString() {
		return "User [username=" + username + ", name=" + name + ", vorname=" + vorname + "]";
	}
	
}
