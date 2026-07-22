package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


import base.BaseTest;
import pages.FileUploadPage;

public class FileUploadTest extends BaseTest {
	
	private FileUploadPage fileUploadPage;
	
	@BeforeMethod
	public void setUpTest() {
		fileUploadPage = new FileUploadPage(driver);
		fileUploadPage.navigate();
	}
	
	@Test(priority = 1)
	public void verifyUrl() {
		String actualUrl = driver.getCurrentUrl();
		Assert.assertEquals(actualUrl, "https://the-internet.herokuapp.com/upload");
	}
	
	@Test(priority = 2)
	public void testFileUpload() {
		fileUploadPage.uploadFile("C:\\Users\\shaik\\Downloads\\Aftab_shaikh_resume_QA.pdf");
		fileUploadPage.clickUploadBtn();
		Assert.assertEquals(fileUploadPage.getSuccessMsg(), "Aftab_shaikh_resume_QA.pdf");
		
	}

}
