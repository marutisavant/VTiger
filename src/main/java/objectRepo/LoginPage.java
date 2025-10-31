package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	//declaration or locating the weelements
	
	@FindBy(xpath = "//input[@name='user_name']")
	private WebElement usernameTF;
	
	@FindBy(xpath = "//input[@name='user_password']")
	private WebElement passwordTF;
	
	@FindBy(xpath = "//input[@id='submitButton']")
	private WebElement submitButton;
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getusernameTF() {
		return usernameTF;
	}
	
	public WebElement getpasswordTF() {
		return passwordTF;
	}
	
	public WebElement getsubmitButton() {
		return submitButton;
	}
	
	public void loginToApplocation(String UN, String PWD) {
		getusernameTF().sendKeys(UN);
		getpasswordTF().sendKeys(PWD);
		getsubmitButton().click();
	}
	
	

}
