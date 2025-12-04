package PageCLasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import BaseClasses.PageBaseClass;

public class RedifInboxPage extends PageBaseClass {
	public RedifInboxPage(WebDriver driver) {
		this.driver = driver;
	}
	
	// ********** Inbox Elements **********

		@FindBy(xpath = "//button[@id = 'Mail-Write-New-Email']")
		public WebElement writeMailBtn;

		// ********** Method to go to Compose Mail Page **********

		public ComposeMailPage clickWriteMail() {
			writeMailBtn.click();
			return PageFactory.initElements(driver, ComposeMailPage.class);
		}


}
