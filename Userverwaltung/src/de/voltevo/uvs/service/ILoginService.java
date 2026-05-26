package de.voltevo.uvs.service;

import de.voltevo.uvs.model.Login;

public interface ILoginService {
	/**
	 * 
	 * @author Ayman
	 * @param username unique soll bereits als User vorhanden sein.
	 * 		  Das Passwort wird vom User festgelegt
	 * @return true | false  true wenn die Logindaten erfolgreich gespeichert 
	 * 						  wurden ansonten false
	 */
	boolean createNewUserLoginDataWithGivenPassword(Login login);
	
	
	/**
	 * 
	 * @author Ayman
	 * @param username unique soll bereits als User vorhanden sein.
	 * 		  Das Passwort ist default auf "test" gesetzt
	 * @return true | false  true wenn die Logindaten erfolgreich gespeichert 
	 * 						  wurden ansonten false
	 */
	boolean createNewUserDefaultLoginData(Login login);
	
	
	/**
	 * @author Ayman
	 * @param username select Logindata for given username 
	 * @return Login Objekt 
	 */
	Login selectUserloginByUsername(String username);
	/**
	 * set a new Password for the given username
	 * @author elamr
	 * @param newPassword
	 * @return true | false
	 */
	boolean updateUserPassword(Login login);
	
	/**
	 * 
	 * @author elamr
	 * @param username
	 * @return
	 */
	boolean deleteUserLoginByUsername(String username);
	/**
	 * @author Ayman 
	 * @param username given username
	 * @return true | false
	 * 
	 * set isBlocked = true 
	 */
	boolean accountSperren(String username);
	
	/**
	 * @author Ayman 
	 * @param username given username
	 * @return true | false
	 * 
	 * set isBlocked = false 
	 */
	boolean accountEntsperren(String username);
	
	
	

}
