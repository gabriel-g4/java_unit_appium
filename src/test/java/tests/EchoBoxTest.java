package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class EchoBoxTest extends BaseAndroidTest {

    private static final String APPIUM = "Appium";

    private final By echoBoxLocator = By.xpath("//android.view.ViewGroup[@resource-id='Echo Box']");
    private final By messageInputLocator = By.xpath("//android.widget.EditText[@resource-id='messageInput']");
    private final By saveBtnLocator = By.xpath("//android.widget.Button[@resource-id='messageSaveBtn']");
    private final By savedMessageLocator = By.xpath("//android.widget.TextView[@resource-id='savedMessage']");

    @Test
    public void echoBoxTest() {
        waitAndClick(echoBoxLocator);
        Assert.assertFalse(driver.findElements(messageInputLocator).isEmpty(), "'Echo Screen' screen isn't opened");

        //Tap on "Say something new"
        WebElement messageInputElement = driver.findElement(messageInputLocator);
        messageInputElement.click();

        //Input "Appium"
        messageInputElement.sendKeys(APPIUM);

        //Tap "Save"
        driver.findElement(saveBtnLocator).click();

        //assert that savedMessage element text equals "Appium"
        String savedMessage = driver.findElement(savedMessageLocator).getText();
        Assert.assertEquals(savedMessage, APPIUM, "The saved message does not contain the target");
    }
}
