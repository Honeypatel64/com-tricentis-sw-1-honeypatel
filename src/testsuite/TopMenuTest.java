package testsuite;

import browserfactory.BaseTest;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class TopMenuTest extends BaseTest {
    String baseUrl = "https://demowebshop.tricentis.com/";

    @Before
    public void setup() {
        openBrowser(baseUrl);
    }

    @Test
    public void userShouldNavigateToComputerPageSuccessfully() {
        WebElement loginLink = driver.findElement(By.linkText("Computers"));
        loginLink.click();
        String expectedText = "Computers";
        String actualText = driver.findElement(By.xpath("//h1")).getText();
        Assert.assertEquals("Expected text not displayed as per requirement", expectedText, actualText);
    }

    @Test
    public void userShouldNavigateToElectronicsPageSuccessfully() {
        WebElement loginLink = driver.findElement(By.linkText("Electronics"));
        loginLink.click();
        String expectedText = "Electronics";
        String actualText = driver.findElement(By.xpath("//h1")).getText();
        Assert.assertEquals("Expected text not displayed as per requirement", expectedText, actualText);
    }

    @Test
    public void userShouldNavigateToApparelAndShoesPageSuccessfully() {
        WebElement loginLink = driver.findElement(By.linkText("Digital downloads"));
        loginLink.click();
        String expectedText = "Digital downloads";
        String actualText = driver.findElement(By.xpath("//h1")).getText();
        Assert.assertEquals("Expected text not displayed as per requirement", expectedText, actualText);
    }

    @Test
    public void userShouldNavigateToBooksPageSuccessfully() {
        WebElement loginLink = driver.findElement(By.linkText("Books"));
        loginLink.click();
        String expectedText = "Books";
        String actualText = driver.findElement(By.xpath("//h1")).getText();
        Assert.assertEquals("Expected text not displayed as per requirement", expectedText, actualText);
    }

    @Test
    public void userShouldNavigateToJewelryPageSuccessfully() {
        WebElement loginLink = driver.findElement(By.linkText("Jewelry"));
        loginLink.click();
        String expectedText = "Jewelry";
        String actualText = driver.findElement(By.xpath("//h1")).getText();
        Assert.assertEquals("Expected text not displayed as per requirement", expectedText, actualText);
    }
    @Test
    public void userShouldNavigateToGiftCardsPageSuccessfully() {
        WebElement loginLink = driver.findElement(By.linkText("Gift Cards"));
        loginLink.click();
        String expectedText = "Gift Cards";
        String actualText = driver.findElement(By.xpath("//h1")).getText();
        Assert.assertEquals("Expected text not displayed as per requirement", expectedText, actualText);
    }


    @After
    public void tearDown() {
        //closeBrowser
    }
}
