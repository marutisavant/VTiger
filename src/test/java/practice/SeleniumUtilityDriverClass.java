package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import genericUtility.SeleniumUtility;

public class SeleniumUtilityDriverClass {

	public static void main(String[] args) {
		SeleniumUtility sUtility = new SeleniumUtility();
		WebDriver driver = new ChromeDriver();
		sUtility.accessToApplication(driver, "https://www.amazon.in/");
		sUtility.maximizeWindow(driver);
		sUtility.impliciWait(driver, 10);
		WebElement dropdownEle = driver.findElement(By.xpath("//select[@name='url']"));
		sUtility.selectOptionByValue(dropdownEle, "search-alias=alexa-skills");	
	}

}
