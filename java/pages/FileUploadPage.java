package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FileUploadPage {
	private WebDriver driver;
	
	//locators
	private By fileUpload = By.id("file-upload");
	private By uploadBtn = By.id("file-submit");
	private By successMsg = By.tagName("h3");
	private By fileName = By.id("uploaded-files");
	
	public FileUploadPage(WebDriver driver) {
		this.driver = driver;
	}
	
	// actions
	public void navigate() {
		driver.get("https://the-internet.herokuapp.com/upload");
	}
	
	public void uploadFile(String path) {
		driver.findElement(fileUpload).sendKeys(path);
	}
	
	public void clickUploadBtn() {
		driver.findElement(uploadBtn).click();
	}
	
	public boolean  verifyMsg () {
		return driver.findElement(successMsg).isDisplayed();
	}
	
	public String getSuccessMsg() {
		return driver.findElement(fileName).getText();
	}
	

}
