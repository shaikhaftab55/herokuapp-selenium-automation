package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	private WebDriver driver;
	
	// locators
	private By userName = By.id("username");
	private By passWord = By.id("password");
	private By loginBtn = By.xpath("//button[@type=\"submit\"]");
	private By successMsg = By.id("flash");
	private By logoutBtn = By.xpath("//a[@class='button secondary radius']");
	
	//constructor
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	
	
	// actions
	public void navigate () {
		driver.get("https://the-internet.herokuapp.com/login");
	}
	
	public void login(String user, String pass) {
		driver.findElement(userName).sendKeys(user);
		driver.findElement(passWord).sendKeys(pass);
		driver.findElement(loginBtn).click();
    }
	
	public String getSuccessMsg() {
		return driver.findElement(successMsg).getText();
	}
	
	public boolean verifyLogoutBtn() {
		return driver.findElement(logoutBtn).isDisplayed();
	}

	
}