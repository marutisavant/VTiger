package genericUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.google.common.io.Files;

public class SeleniumUtility {
	
	/**
	 * this method is used to access the web application by taking URL from user
	 * @param driver
	 * @param URL
	 */
	public void accessToApplication(WebDriver driver, String URL) {
		driver.get(URL);
	}
	
	/**
	 * this method is used to provide implicit wait as per user pass duration
	 * @param driver
	 * @param maxTime
	 */
	/**
	 * this method is used to maximize the current window
	 * @param driver
	 */
	public void maximizeWindow(WebDriver driver) {
		driver.manage().window().maximize();
	}
	
	/**
	 * this method is used to provide the implicit wait
	 * @param driver
	 * @param maxTime
	 */
	public void impliciWait(WebDriver driver, int maxTime) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(maxTime));
	}
	
	/////////////////Handling dropdown///////////////////////
	
	/**
	 * select dropdown by index which passes by user
	 * @param dropdownEle
	 * @param index
	 */
	public void selectOptionByIndex(WebElement dropdownEle, int index) {
		Select sel = new Select(dropdownEle);
		sel.selectByIndex(index);
	}
	
	
	/**
	 * this method is used to select the dropdown by value attribute
	 * @param dropdownEle
	 * @param valueAttribute
	 */
	public void selectOptionByValue(WebElement dropdownEle, String valueAttribute){
		Select sel = new Select(dropdownEle);
		sel.selectByValue(valueAttribute);
	}
	
	/**
	 * this method is used to select dropdown by visible text
	 * @param dropdownEle
	 * @param visibleText
	 */
	public void selectOptionByVisibleText(WebElement dropdownEle, String visibleText) {
		Select sel = new Select(dropdownEle);
		sel.selectByVisibleText(visibleText);
	}
	
	////////////////////******** handling alert *******************///////////////
	
	/**
	 * this method is used to aacept the alert pop up
	 * @param driver
	 */
	public void acceptAlert(WebDriver driver) {
		driver.switchTo().alert().accept();
	}
	
	/**
	 * this method is used to dismiss the alert pop up 
	 * @param driver
	 */
	public void dismissAlert(WebDriver driver) {
		driver.switchTo().alert().dismiss();
	}
	
	/**
	 * this method is used to get message of alert pop up
	 * @param driver
	 */
	public void getAlertMessage(WebDriver driver) {
		driver.switchTo().alert().getText();
	}
	
	///////////************** Handling Mouse Action ***************///////////////////

	/**
	 * this method is used to mouse hover on web element
	 * @param driver
	 * @param targetEle
	 */
	public void mouseHoveringAction(WebDriver driver, WebElement targetEle) {
		Actions act = new Actions(driver);
		act.moveToElement(targetEle).perform();
	}
	
	/**
	 * this method is used to double click on web element
	 * @param driver
	 * @param targetEle
	 */
	public void doubleClickOperation(WebDriver driver, WebElement targetEle) {
		Actions act = new Actions(driver);
		act.doubleClick(targetEle).perform();
		
	}
	
	////////////************** Taking ScreenShot *******************////////////////
	public String captureWebpageScreenshot(WebDriver driver, String screenshotName) throws IOException {
		TakesScreenshot ts =  (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File(".\\Screenshots\\"+screenshotName+".png");
		Files.copy(src, dest);
		return dest.getAbsolutePath();		
	}
	
	public void closeBrowser(WebDriver driver) {
		driver.quit();
	}
}

