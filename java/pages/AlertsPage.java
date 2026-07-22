package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AlertsPage {
	
	private WebDriver driver;
	
	//locators
	private By jsAlertButton = By.xpath("//button[text()='Click for JS Alert']");
    private By jsConfirmButton = By.xpath("//button[text()='Click for JS Confirm']");
    private By jsPromptButton = By.xpath("//button[text()='Click for JS Prompt']");
    private By resultText = By.id("result");
    
    //constructor
    public AlertsPage(WebDriver driver) {
    	this.driver=driver;
    }
    
    //actions
    public void navigate() {
    	driver.get("https://the-internet.herokuapp.com/javascript_alerts");
    }
    
    public void clickJsAlert() {
        driver.findElement(jsAlertButton).click();
    }

    public void clickJsConfirm() {
        driver.findElement(jsConfirmButton).click();
    }

    public void clickJsPrompt() {
        driver.findElement(jsPromptButton).click();
    }

    public void acceptAlert() {
        driver.switchTo().alert().accept();
    }

    public void dismissAlert() {
        driver.switchTo().alert().dismiss();
    }

    public void enterPromptText(String text) {
        driver.switchTo().alert().sendKeys(text);
    }

    public String getResultText() {
        return driver.findElement(resultText).getText();
    }
}