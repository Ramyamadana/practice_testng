package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	private WebDriver driver;

	@FindBy(id = "username")
	WebElement userName;

	@FindBy(id = "password")
	WebElement pass;

	@FindBy(className = "decorativeSubmit")
	WebElement loginBtn;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void login(String usr, String pwd) {
		userName.sendKeys(usr);
		pass.sendKeys(pwd);
		loginBtn.click();	

	}
}
