package BaseClasses;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import PageCLasses.RedifMailPage;



public class PageBaseClass {

	public WebDriver driver;
	WebDriverWait wait;
	
	/****************** Invoke Browser ******************/
	
	public void invokeBrowser(String browserName) {
		
		try {
			if (browserName.equalsIgnoreCase("Chrome")) {
				System.setProperty("webdriver.chrome.driver", "C:\\Users\\Prachi\\eclipse-workspace\\SeleniumPOMFrameWork\\Drivers\\chromedriver.exe");
				
				driver = new ChromeDriver();
			} 	else {
				System.setProperty("webdriver.chrome.driver",
						"C:\\Users\\Prachi\\eclipse-workspace\\SeleniumPOMFrameWork\\Drivers\\msedgedriver.exe");
				driver = new EdgeDriver();
			}
		}
			
		
		
		catch(Exception e)
		{
			System.out.println(e.getMessage());
	
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
		driver.manage().window().maximize();

		} 
	
	public RedifMailPage OpenApplication()
	{
		driver.get("https://www.rediff.com");
		return PageFactory.initElements(driver, RedifMailPage.class);
	}
	
//	public void waitForCaptcha() {
//	    System.out.println("Solve CAPTCHA manually on the browser…");
//	    System.out.println("After solving, press ENTER in the console to continue the test.");
//	    try {
//	        System.in.read();
//	    } catch (Exception e) {
//	        e.printStackTrace();
//	    }
//	}

	
//	public void getTitle(String expectedTitle)
//	{
//		Assert.assertEquals(driver.getTitle(), expectedTitle);
//	}

}
