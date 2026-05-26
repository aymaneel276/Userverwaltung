package de.voltevo.uvs.controller;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import de.voltevo.uvs.model.Login;
import de.voltevo.uvs.model.User;
import de.voltevo.uvs.service.LoginService;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class UserLoginControllerTest {
	private static UserLoginController userLoginController = new UserLoginController();
	private static UserController userController = new UserController();
	private static boolean created;
	private static String todeleteUsername = "todelete@gmail.com";

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		User user = new User(todeleteUsername, "delete", "to");
		userController.createNewUser(user);
		Login login = new Login(todeleteUsername);
		created = userLoginController.createNewUserLoginData(login);
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
		userLoginController.deleteUserLoginByUsername(todeleteUsername);
		userController.deleteUserByUsername(todeleteUsername);
	}

	@Test
	@Order(1)
	void testCreateNewUserLoginData() {
		assertTrue(created, "User Login konnte nicht erzeugt werden.");
	}

	@Test
	@Order(2)
	void testCreateNewUserLoginDataWithGivenNoEmptyPassword() {
		userLoginController.deleteUserLoginByUsername(todeleteUsername);
		Login login = new Login(todeleteUsername, "screte");
		boolean result = userLoginController.createNewUserLoginData(login);
		assertTrue(result, "User Login konnte nicht erzeugt werden.");
	}

	@Test
	@Order(3)
	void testCreateNewUserLoginDataWithGivenEmptyPassword() {
		userLoginController.deleteUserLoginByUsername(todeleteUsername);
		Login login = new Login(todeleteUsername, "");
		boolean result = userLoginController.createNewUserLoginData(login);
		assertTrue(result, "User Login konnte nicht erzeugt werden.");
		Login actualLoginData = userLoginController.selectUserloginByUsername(todeleteUsername);
		assertEquals("test", actualLoginData.getPassword(), "Passwort stimmt nicht");
	}

	@Test
	@Order(4)
	void testselectUserloginByUsername() {
		String username = "a.amrani@gmail.com";
		Login actualUserLogin = userLoginController.selectUserloginByUsername(username);
		assertNotNull("Login is null", actualUserLogin);
		assertEquals(username, actualUserLogin.getUsername(),
				username + " stimmt nicht überein mit " + actualUserLogin.getUsername());
	}

	@Test
	@Order(5)
	void testselectUserloginByWrongUsername() {
		String username = "a.amrani@gmail.co";
		Login actualUserLogin = userLoginController.selectUserloginByUsername(username);
		assertNull("Login is not null", actualUserLogin);
	}

	@Test
	@Order(6)
	void testDeleteUserLoginByUsername() {
		Login login = userLoginController.selectUserloginByUsername(todeleteUsername);
		assertNotNull("User Login ist Null", login);
		userLoginController.deleteUserLoginByUsername(todeleteUsername);
	}

	@Test
	void testAccountSperren() {
		boolean result = userLoginController.accountSperren("a.amrani@gmail.com");
		assertTrue(result);
	}

	@Test
	void testAccountEntsperren() {
		boolean result = userLoginController.accountEntsperren("a.amrani@gmail.com");
		assertTrue(result);
	}

}
