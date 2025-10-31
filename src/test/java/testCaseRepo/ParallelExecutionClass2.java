package testCaseRepo;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import genericUtility.BaseClass2;
import objectRepo.CreateNewLeadPage;
import objectRepo.HomePage;
import objectRepo.LeadsPage;
@Listeners(genericUtility.ListenersImplementaion.class)
public class ParallelExecutionClass2 extends BaseClass2 {

		@Test()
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
		
		@Test()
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
		}
	}

