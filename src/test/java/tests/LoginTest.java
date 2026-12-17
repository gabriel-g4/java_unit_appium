package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class LoginTest extends BaseAndroidTest {

    private static final String USERNAME = System.getenv("APP_USER");
    private static final String PASSWORD = System.getenv("APP_PASSWORD");

    private final By loginScreenLocator = By.xpath("//android.view.ViewGroup[@content-desc=\"Login Screen\"]");
    private final By usernameLocator = By.xpath("//android.widget.EditText[@resource-id='username']");
    private final By passwordLocator = By.xpath("//android.widget.EditText[@resource-id='password']");
    private final By loginBtnLocator = By.xpath("//android.widget.Button[@resource-id='loginBtn']");
    private final By logoutBtnLocator = By.xpath("//android.widget.Button[@content-desc='Logout']");
    private final By loginAsTxtLocator = By.xpath("//android.widget.TextView[contains(@text, 'You are logged in as')]");

    private final By googlePasswordManagerLocator = By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.LinearLayout");

    @Test
    public void loginTest() {
        waitAndClick(loginScreenLocator);
        Assert.assertFalse(driver.findElements(loginBtnLocator).isEmpty(), "'Login' screen isn't opened");

        //input username and password
        driver.findElement(usernameLocator).sendKeys(USERNAME);
        driver.findElement(passwordLocator).sendKeys(PASSWORD);

        //tap login button
        driver.findElement(loginBtnLocator).click();

        //back button if google password manager appears
        if (!driver.findElements(googlePasswordManagerLocator).isEmpty()) {
            driver.navigate().back();
        }

        //get full text from the label that contains 'You are logged in as'
        wait.until(ExpectedConditions.elementToBeClickable(loginAsTxtLocator));
        String fullText = driver.findElement(loginAsTxtLocator).getText();

        //assert that the full text contains the username
        Assert.assertTrue(fullText.contains(USERNAME), "The text does not contain the username");

    }

    @AfterMethod
    public void logout() {
        //add the logic for logout postcondition
        driver.findElement(logoutBtnLocator).click();
    }
}
