package testCaseRepo;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.CreateNewLeadPage;
import objectRepo.HomePage;
import objectRepo.LeadsPage;

@Listeners(genericUtility.ListenersImplementaion.class)
public class TC_002 extends BaseClass{
	@Test(groups = {"regression"})
	public void LE_002() throws Throwable {
		System.out.println("TC_002");
		HomePage hPage = new HomePage(driver);
		hPage.clickOnLeadsMenu();
		LeadsPage lPage = new LeadsPage(driver);
		lPage.clickOnCreateLeadIcon();
		CreateNewLeadPage createLPage = new CreateNewLeadPage(driver);
		String lastName = eUtility.getStringDataFromExcelFile("Leads", 4, 1);
		String company = eUtility.getStringDataFromExcelFile("Leads", 4, 2);
		String leadSource = eUtility.getStringDataFromExcelFile("Leads", 4, 3);
		String noOfEmp = eUtility.getStringDataFromExcelFile("Leads", 4, 4);
		String mobile = eUtility.getStringDataFromExcelFile("Leads", 4, 5);
		createLPage.createNewLead(lastName, company, leadSource, noOfEmp, mobile);
	}

}
