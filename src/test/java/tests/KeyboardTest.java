package tests;

import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class KeyboardTest extends BaseAndroidTest {

    private final By echoBoxLocator = By.xpath("//android.view.ViewGroup[@resource-id='Echo Box']");
    private final By messageInputLocator = By.xpath("//android.widget.EditText[@resource-id='messageInput']");

    @Test
    public void hideKeyboardTest() {
        waitAndClick(echoBoxLocator);
        Assert.assertFalse(driver.findElements(messageInputLocator).isEmpty(), "'Echo Screen' screen isn't opened");

        //Tap on "Say something new"
        driver.findElement(messageInputLocator).click();

        //assert keyboard is shown
        Assert.assertTrue(driver.isKeyboardShown(), "Keyboard is hidden");

        //hide keyboard
        driver.hideKeyboard();

        //assert keyboard is hidden
        Assert.assertFalse(driver.isKeyboardShown(), "Keyboard is shown");
    }

    @Test
    public void pressKeyboardEnterTest() {
        waitAndClick(echoBoxLocator);
        Assert.assertFalse(driver.findElements(messageInputLocator).isEmpty(), "'Echo Screen' screen isn't opened");

        //Tap on "Say something new"
        driver.findElement(messageInputLocator).click();

        //assert keyboard is shown
        Assert.assertTrue(driver.isKeyboardShown(), "Keyboard is hidden");

        //press enter
        driver.pressKey(new KeyEvent(AndroidKey.ENTER));

        //assert keyboard is hidden
        Assert.assertFalse(driver.isKeyboardShown(), "Keyboard is shown");
    }
}
