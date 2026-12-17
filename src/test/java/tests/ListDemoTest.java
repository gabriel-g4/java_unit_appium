package tests;

import io.appium.java_client.flutter.commands.ScrollParameter;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ListDemoTest extends BaseAndroidTest {

    private final By listDemoLocator = By.xpath("//android.view.ViewGroup[@resource-id='List Demo']");
    private final By scrollViewLocator = By.className("android.widget.ScrollView");
    private final By scienceSoftLocator = By.xpath("//android.view.ViewGroup[@resource-id='ScienceSoft']");

    @Test
    public void scrollListTest() {
        waitAndClick(listDemoLocator);
        Assert.assertFalse(driver.findElements(scrollViewLocator).isEmpty(), "'List Demo' screen isn't opened");
        //assert 'Science Soft' item isn't displayed
        Assert.assertTrue(driver.findElements(scienceSoftLocator).isEmpty(), "Science Soft is displayed");

        //scroll to 'Science Soft' item using method from base class
        scrollToElement(scienceSoftLocator);

        //assert 'Science Soft' item is displayed
        Assert.assertFalse(driver.findElements(scienceSoftLocator).isEmpty(), "Science Soft is not displayed");

    }
}
