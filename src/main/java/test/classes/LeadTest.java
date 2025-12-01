package test.classes;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pages.LeadPage;
import utilities.CommonFunctions;

public class LeadTest extends CommonFunctions{
	@Parameters({"firstName","LastName","companyName"})
	@Test
	public void verifyLeadCreation(String fnm, String lnm, String compNm)
	{
		LeadPage obj = new LeadPage(driver);
		obj.accessLink();
		obj.createLead(fnm, lnm, compNm);
	}

}
