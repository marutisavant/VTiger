package testCaseRepo;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.CreateNewLeadPage;
import objectRepo.HomePage;
import objectRepo.LeadsPage;

@Listeners(genericUtility.ListenersImplementaion.class)
public class TC_001 extends BaseClass{
	
	@Test(groups = {"smoke", "sanity"})
	public void LE_001() throws Throwable {
		System.out.println("TC_001");
		HomePage hPage = new HomePage(driver);
		hPage.clickOnLeadsMenu();
		LeadsPage lPage = new LeadsPage(driver);
		lPage.clickOnCreateLeadIcon();
		String fName = eUtility.getStringDataFromExcelFile("Leads", 1, 1);
		String lName = eUtility.getStringDataFromExcelFile("Leads", 1, 2);
		String company = eUtility.getStringDataFromExcelFile("Leads", 1, 3);
		CreateNewLeadPage createPage = new CreateNewLeadPage(driver);
		createPage.createNewLead(fName, lName, company);	
		Assert.fail();
	}
}
