package TestCases;

import org.testng.annotations.Test;

import BaseClasses.PageBaseClass;
import PageCLasses.BillPayments;
import PageCLasses.BusinessEmail;
import PageCLasses.ComposeMailPage;
import PageCLasses.MoneyPage;
import PageCLasses.RedifInboxPage;
import PageCLasses.RedifLoginPage;
import PageCLasses.RedifMailPage;
import PageCLasses.RediffGurus;
import PageCLasses.RediffTv;

public class TestData {
	RedifMailPage redifMailPage;
	MoneyPage moneyPage;
	BusinessEmail businessEmail;
	BillPayments billPayemtns;
	RediffGurus redifGurus;
	RediffTv redifTv;
	
	RedifLoginPage redifLoginPage;
	RedifInboxPage redifInboxPage;
	ComposeMailPage composeMailPage;
	
	
	@Test
	public void openPortFolio() {
		 // Base class object
        PageBaseClass base = new PageBaseClass();
        base.invokeBrowser("Chrome");

        // Open Home Page
        redifMailPage = base.OpenApplication();

        // Click all menu links
        redifMailPage.clickMoney();
        redifMailPage.goBackToHome();

        redifMailPage.clickBillPayments();
        redifMailPage.goBackToHome();

        redifMailPage.clickBusinessEmail();
        redifMailPage.goBackToHome();

        redifMailPage.clickRediffGurus();
        redifMailPage.goBackToHome();

        redifMailPage.clickRediffTV();
        redifMailPage.goBackToHome();

        // Go to login page
        redifLoginPage = redifMailPage.goToLoginPage();

        // Login
        redifInboxPage = redifLoginPage.doLogin("vinamra.dholam", "Vin##306");

        // Go to Compose Mail page
        composeMailPage = redifInboxPage.clickWriteMail();

        // Type email
        composeMailPage.typeEmail(
                "neha@rediffmail.com",
                "cc@rediffmail.com",
                "bcc@rediffmail.com",
                "Hello, this is test message."
        );
        base.driver.quit();
        
		
	}
	  

}
