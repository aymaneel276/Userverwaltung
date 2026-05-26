package de.voltevo.uvs.controller;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import de.voltevo.uvs.model.User;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class UserControllerTest {
	private static UserController userController = new UserController();
	private static boolean created;
	private static String todeleteUsername = "todelete@gmail.com";

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		User user = new User(todeleteUsername, "delete", "to");
		created = userController.createNewUser(user);
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
		userController.deleteUserByUsername(todeleteUsername);
	}
	
	
	@Test
	@Order(1)
	void testCreateNewUser() {		
		assertTrue(created, "User konnte nicht erzeugt werden.");
	}

	@Test
	@Order(2)
	void testSelectUserByUsername() {
		User expectedUser = new User("a.amrani@gmail.com", "El Amrani", "Ayman");
		String username = expectedUser.getUsername();
		User actualUser = userController.selectUserByUsername(username);
		assertNotNull(actualUser, "Der User mit username: " + expectedUser.getUsername() + " wurde nicht gefunden. ");

		assertEquals(expectedUser.getUsername(), actualUser.getUsername(),
				"Fehler: erwartete User stimmt nicht mit dem current User. ");
	}

	@Test
	@Order(3)
	void testSelectAllUser() {
		List<User> actualUserList = userController.allUser();
		assertNotNull(actualUserList, "Die Userliste ist null");
		assertTrue(!actualUserList.isEmpty(), "Die Liste ist leer. ");

	}

	@Test
	@Order(4)
	void testDeleteUserByUsername() {
		String username = "todelete@gmail.com";
		userController.deleteUserByUsername(username);
		User user = userController.selectUserByUsername(username);
		assertNull(user, "User ist nicht Null");
	}

}
