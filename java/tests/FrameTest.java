package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.FramePage;

public class FrameTest extends BaseTest {

    private FramePage framePage;

    @BeforeMethod
    public void setUpTest() {
        framePage = new FramePage(driver);
        framePage.navigate();
    }
    
    @Test (priority = 1)
    public void verifyUrl() {
    	Assert.assertEquals(driver.getCurrentUrl(),"https://the-internet.herokuapp.com/iframe");
    }
    

    @Test(priority = 2)
    public void testIframeText() {

        framePage.switchToEditorFrame();
        
        Assert.assertEquals(framePage.editorText(),"Your content goes here.");

        framePage.switchToMainContent();
    }
}