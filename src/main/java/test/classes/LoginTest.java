package test.classes;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pages.LoginPage;
import utilities.CommonFunctions;

public class LoginTest extends CommonFunctions {
	
@Parameters	({"uname","pass"})
  @Test
  public void verifyValidLogin(String usr, String pwd) {
	LoginPage lp = new LoginPage(driver);
	lp.login(usr, pwd);
	System.out.println("Login Test ------- Passed");
  }
}
