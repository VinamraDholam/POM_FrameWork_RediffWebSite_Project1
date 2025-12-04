package PageCLasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import BaseClasses.PageBaseClass;

public class RedifLoginPage extends PageBaseClass {
	
	public RedifLoginPage(WebDriver driver) {
		this.driver = driver;
		
	}
	
	// ********** Login Page Elements **********

		@FindBy(xpath = "//input[@id = 'login1']")
		public WebElement username;

		@FindBy(xpath = "//input[@id = 'password']")
		public WebElement password;

		@FindBy(xpath = "//button[@name = 'proceed']")
		public WebElement loginBtn;
		
		
		// ********** Login Method **********

		public RedifInboxPage doLogin(String user, String pass) {
			username.sendKeys(user);
			password.sendKeys(pass);
			loginBtn.click();
			return PageFactory.initElements(driver, RedifInboxPage.class);
			 // Pause and wait for CAPTCHA
		   
		}

}
