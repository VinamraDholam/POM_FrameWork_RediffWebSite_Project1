package PageCLasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import BaseClasses.PageBaseClass;

public class RedifMailPage extends PageBaseClass {
	public RedifMailPage(WebDriver driver) {
		this.driver = driver;
	}
	
	// ********************** Top Menu Elements ************************

	@FindBy(xpath = "//div[@class = 'toplinks']/a[1]")
	public WebElement redifMailLink;
	
	@FindBy(xpath = "//div[@class = 'toplinks']/a[2]")
	public WebElement moneyLink;
	
	@FindBy(xpath = "//div[@class = 'toplinks']/a[3]")
	public WebElement billPaymentLink;
	
	@FindBy(xpath = "//div[@class = 'toplinks']/a[4]")
	public WebElement businessEmailLink;
	
	@FindBy(xpath = "//div[@class = 'toplinks']/a[5]")
	public WebElement redifGuruLink;
	
	@FindBy(xpath = "//div[@class = 'toplinks']/a[6]")
	public WebElement redifTvLink;
	
	
	// *************** METHODS TO CLICK MENU LINKS ******************

		public void clickRediffmail() {
			redifMailLink.click();
		}

		public void clickMoney() {
			moneyLink.click();
		}

		public void clickBillPayments() {
			billPaymentLink.click();
		}

		public void clickBusinessEmail() {
			businessEmailLink.click();
		}

		public void clickRediffGurus() {
			redifGuruLink.click();
		}

		public void clickRediffTV() {
			redifTvLink.click();
		}
		
		// *************** Go Back to Home Page ******************

		public void goBackToHome() {
			driver.navigate().back();
		}
		
		// *************** Go to Rediffmail Login Page ******************


		public RedifLoginPage goToLoginPage() {
			clickRediffmail();
			return PageFactory.initElements(driver, RedifLoginPage.class);
		}
}
