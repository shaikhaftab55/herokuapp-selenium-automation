package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FramePage {

    private WebDriver driver;

    // Locators
    private String iframeId = "mce_0_ifr";
    private By editorBody = By.id("tinymce");

    // Constructor
    public FramePage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void navigate() {
        driver.get("https://the-internet.herokuapp.com/iframe");
    }

    public void switchToEditorFrame() {
        driver.switchTo().frame(iframeId);
    }

    public void switchToMainContent() {
        driver.switchTo().defaultContent();
    }

    public String editorText() {
        return driver.findElement(editorBody).getText();
    }

}