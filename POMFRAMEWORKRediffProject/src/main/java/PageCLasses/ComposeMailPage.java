package PageCLasses;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import BaseClasses.PageBaseClass;

public class ComposeMailPage extends PageBaseClass {
	public ComposeMailPage(WebDriver driver) {
		this.driver = driver;
	}

	// ********** Compose Mail Page Elements **********//

		@FindBy(xpath = "//input[@id = 'newMail-to']")
		public WebElement toField;

		@FindBy(xpath = "//input[@id = 'newmail-cc']")
		public WebElement ccField;
		
		@FindBy(xpath = "//input[@id = 'newmail-bcc']")
		public WebElement bccField;

		 @FindBy(xpath = "//iframe[contains(@title, 'Editor')]")
		    public WebElement editorFrame;
		 
		 @FindBy(xpath = "//body[contains(@aria-label, 'Editor')]")
		 public WebElement emailBody;
		 
		 
		// ******************* METHODS ********************//

		    public void typeEmail(String to, String cc, String bcc, String bodyText) {

		        toField.sendKeys(to);
		        ccField.sendKeys(cc);
		        bccField.sendKeys(bcc);

		        // Switch to iframe
		        driver.switchTo().frame(editorFrame);

		        // Type in body
		        emailBody.sendKeys(bodyText);

		        // Switch back to parent
		        driver.switchTo().defaultContent();
		    }

}
