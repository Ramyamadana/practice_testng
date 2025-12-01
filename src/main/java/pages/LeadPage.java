package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LeadPage {
	private WebDriver driver;
	
	@FindBy(partialLinkText="CRM/SFA")
	WebElement crmLink;
	
	@FindBy(linkText="Leads")
	WebElement leadsTab;
	
	@FindBy(linkText="Create Lead")
	WebElement createLeadLink;
	
	@FindBy(id="createLeadForm_firstName")
	WebElement firstName;
	
	@FindBy(id="createLeadForm_lastName")
	WebElement lastName;
	
	@FindBy(id="createLeadForm_companyName")
	WebElement companyName;
	
	@FindBy(name="submitButton")
	WebElement submitBtn;
	
	
	public LeadPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void accessLink()
	{
		crmLink.click();
		leadsTab.click();
		createLeadLink.click();
		System.out.println("Access Links ------- Passed");

	}
	
	public void createLead(String fname, String lname, String compName)
	{
		firstName.sendKeys(fname);
		lastName.sendKeys(lname);
		companyName.sendKeys(compName);
		submitBtn.click();
		System.out.println("Lead Creation ------- Passed");

	}	

}
