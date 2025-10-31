package testCaseRepo;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import genericUtility.BaseClass;
import objectRepo.CreateNewOrganizationPage;
import objectRepo.HomePage;
import objectRepo.OrganizationPage;

@Listeners(genericUtility.ListenersImplementaion.class)
public class TC_005 extends BaseClass {
	@Test(groups = {"sanity"})
	public void ORG_002() throws Throwable {
		System.out.println("TC_005");
		HomePage hPage = new HomePage(driver);
		hPage.clickOnOrganizationMenu();
		OrganizationPage organizationPage = new OrganizationPage(driver);
		organizationPage.clickOnOrganizationIcon(driver);
		String orgName = eUtility.getStringDataFromExcelFile("Organizations", 4, 1);
		String email = eUtility.getStringDataFromExcelFile("Organizations", 4, 2);
		String industry = eUtility.getStringDataFromExcelFile("Organizations", 4, 3);
		String ownership = eUtility.getStringDataFromExcelFile("Organizations", 4, 4);
		CreateNewOrganizationPage createORG = new CreateNewOrganizationPage(driver);
		createORG.createNewOrganization(orgName, email, industry, ownership);
	}
}
