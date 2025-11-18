package testsuite;

import browserfactory.BaseTest;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class LoginTest extends BaseTest {
    String baseUrl = "https://demowebshop.tricentis.com/";

    @Before
    public void setup() {
        openBrowser(baseUrl);
    }

    @Test
    public void userShouldNavigateToLoginPageSuccessfully() {
      //Find the login link element and click on login link
        WebElement loginLink = driver.findElement(By.linkText("Log in"));
        loginLink.click();
        String expectedText = "Welcome, Please Sign In!";
        WebElement actualTextElement = driver.findElement(By.xpath("//h1"));
        String actualText = actualTextElement.getText();
        Assert.assertEquals("Not redirected to login page", expectedText, actualText);
    }

    @Test
    public void userShouldLoginSuccessfullyWithValidCredentials() {
        //Find the login link element and click on login link
        WebElement loginLink = driver.findElement(By.linkText("Log in"));
        loginLink.click();
        //Find the username field and type username to username field
        WebElement emailField = driver.findElement(By.id("Email"));
        emailField.sendKeys("hp64@gmail.com");
        //Find the password filed and type password into password field
        driver.findElement(By.name("Password")).sendKeys("9k@GSdU@7jHRQf");
        // Find log in button element and click on it
        WebElement loginBtn = driver.findElement(By.xpath("//input[@value='Log in']"));
        loginBtn.click();
        String expectedText = "Welcome to our store";
        WebElement actualTextElement = driver.findElement(By.xpath("//h2"));
        Assert.assertEquals("Login successful", expectedText, actualTextElement.getText());
    }

    @Test
    public void verifyTheErrorMessage() {
        //Find the login link element and click on login link
        WebElement loginLink = driver.findElement(By.linkText("Log in"));
        loginLink.click();
        //Find the Email field and type email address to email field
        WebElement emailField = driver.findElement(By.id("Email"));
        emailField.sendKeys("hp640@gmail.com");
        //Find the password filed and type password into password field
        driver.findElement(By.name("Password")).sendKeys("9k@GSdU@7jHRQf1");
        // Find log in button element and click on it
        WebElement loginBtn = driver.findElement(By.xpath("//input[@value='Log in']"));
        loginBtn.click();
        String expectedErrorMessage = "Login was unsuccessful. Please correct the errors and try again.\n"
                + "No customer account found";
        //driver.findElement(By.xpath("//div[@class='validation-summary-errors']"));
        WebElement actualMessage = driver.findElement(By.xpath("//div[@class='validation-summary-errors']"));

        //System.out.println("honey" + actualErrorMessage);
        //Assert.assertEquals("Error message not displayed", expectedErrorMessage, actualMessage);

    }

    @After
    public void tearDown() {
        //closeBrowser
    }
}
