package de.voltevo.uvs.controller;

import de.voltevo.uvs.model.Login;
import de.voltevo.uvs.service.ILoginService;
import de.voltevo.uvs.service.LoginService;

public class UserLoginController {
	private ILoginService loginService;

	public UserLoginController() {
		loginService = new LoginService();
	}

	public boolean createNewUserLoginData(Login login) {
		if (login.getPassword() != null && !"".equals(login.getPassword()))
			return loginService.createNewUserLoginDataWithGivenPassword(login);
		return loginService.createNewUserDefaultLoginData(login);

	}

	public Login selectUserloginByUsername(String username) {
		Login login = loginService.selectUserloginByUsername(username);
		return login;

	}

	public boolean updateUserPassword(Login login) {
		return loginService.updateUserPassword(login);
	}

	public boolean deleteUserLoginByUsername(String username) {
		return loginService.deleteUserLoginByUsername(username);
	}

	public boolean accountSperren(String username) {
		return loginService.accountSperren(username);
	}

	public boolean accountEntsperren(String username) {
		return loginService.accountEntsperren(username);
	}

}
