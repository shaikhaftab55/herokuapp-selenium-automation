package tests;


import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.AlertsPage;
public class AlertsTest extends BaseTest {
	
	private AlertsPage alertsPage;
	
	@BeforeMethod
	public void setUpTest() {
		alertsPage = new AlertsPage(driver);
		alertsPage.navigate();
	}
	
	@Test(priority = 1)
	public void verifyAlertsPageURL() {
	    String acutualUrl = driver.getCurrentUrl();
		Assert.assertEquals(acutualUrl, "https://the-internet.herokuapp.com/javascript_alerts"
	    );
	}
	
	
	@Test(priority = 2)
	public void testJsAlert () {
		alertsPage.clickJsAlert();
		alertsPage.acceptAlert();
		
		Assert.assertEquals(alertsPage.getResultText(), "You successfully clicked an alert");
		
	}
	
	@Test(priority = 3)
	public void testJsConfirm() {
		alertsPage.clickJsConfirm();
		alertsPage.dismissAlert();
		
		Assert.assertEquals(alertsPage.getResultText(), "You clicked: Cancel");
	}
	
	@Test(priority = 4)
	public void testJsPrompt() {
		alertsPage.clickJsPrompt();
		alertsPage.enterPromptText("aftab");
		alertsPage.acceptAlert();
		
		Assert.assertEquals(alertsPage.getResultText(), "You entered: aftab");
	}

}
