package testsuite;

import browserfactory.BaseTest;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class RegisterTest extends BaseTest {
    String baseUrl = "https://demowebshop.tricentis.com/";

    @Before
    public void setup() {
        openBrowser(baseUrl);
    }

    @Test
    public void userShouldNavigateToRegisterPageSuccessfully() {
        WebElement loginLink = driver.findElement(By.linkText("Register"));
        loginLink.click();
        String expectedText = "Register";
        String actualText = driver.findElement(By.xpath("//h1")).getText();
        Assert.assertEquals("Expected text not displayed as per requirement", expectedText, actualText);
    }

    @Test
    public void userShouldRegisterAccountSuccessfully() {
        WebElement loginLink = driver.findElement(By.linkText("Register"));
        loginLink.click();
        String expectedText = "Gender:";
        driver.findElement(By.id("gender-female")).click();
        // String expectedText = "";
        WebElement firstnameField = driver.findElement(By.id("FirstName"));
        firstnameField.sendKeys("Honey");
        WebElement lastnameField = driver.findElement(By.id("LastName"));
        lastnameField.sendKeys("Patel");
        WebElement emailField = driver.findElement(By.id("Email"));
        emailField.sendKeys("xyh1p64@gmail.com");
        WebElement passwordField = driver.findElement(By.id("Password"));
        passwordField.sendKeys("9k@GSdU@7jHRQf");
        WebElement confirmpasswordField = driver.findElement(By.id("ConfirmPassword"));
        confirmpasswordField.sendKeys("9k@GSdU@7jHRQf");
        WebElement loginBtn = driver.findElement(By.xpath("//input[@name='register-button']"));
        loginBtn.click();
        String expectedMessageText = "Your registration completed";
        WebElement actualTextElement = driver.findElement(By.className("result"));
        Assert.assertEquals("Your Registration unsuccessful", expectedMessageText, actualTextElement.getText());
    }

    @After
    public void tearDown() {
        closeBrowser();

    }
}
