package testCaseRepo;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.CreateNewOrganizationPage;
import objectRepo.HomePage;
import objectRepo.OrganizationPage;

@Listeners(genericUtility.ListenersImplementaion.class)
public class TC_004 extends BaseClass {
	@Test(groups = {"smoke", "regression"})
	public void ORG_001() throws Throwable {
		System.out.println("TC_004");
		HomePage hPage = new HomePage(driver);
		hPage.clickOnOrganizationMenu();
		OrganizationPage orgPage = new OrganizationPage(driver);
		orgPage.clickOnOrganizationIcon(driver);
		String orgName = eUtility.getStringDataFromExcelFile("Organizations", 1, 1);
		String website = eUtility.getStringDataFromExcelFile("Organizations", 1, 2);
		String phone = eUtility.getStringDataFromExcelFile("Organizations", 1, 3);
		CreateNewOrganizationPage createORG = new CreateNewOrganizationPage(driver);
		createORG.createNewOrganization(orgName, website, phone);		
	}
}
