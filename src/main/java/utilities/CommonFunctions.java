package utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class CommonFunctions {
	public WebDriver driver;

	@Parameters("url")
	@BeforeMethod
	public void browserLaunch(String url) {

		ChromeOptions option = new ChromeOptions();
		option.addArguments("guest");
		driver = new ChromeDriver(option);
		driver.manage().window().maximize();
		driver.get(url);		
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
		System.out.println("Test Completed....");
	}
}
