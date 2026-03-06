package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SampleTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://automationexercise.com/");
    }

    // Method to remove advertisement iframes
    public void removeAds() {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
            "var ads = document.querySelectorAll('iframe');" +
            "for(var i=0;i<ads.length;i++){ads[i].remove();}"
        );
    }

    @Test
    public void loginAndAddProducts() {

        // Click login
        driver.findElement(By.xpath("//a[@href='/login']")).click();

        // Enter email
        driver.findElement(By.xpath("//input[@data-qa='login-email']"))
                .sendKeys("yegax23698@pckage.com");

        // Enter password
        driver.findElement(By.xpath("//input[@data-qa='login-password']"))
                .sendKeys("Test@1234");

        // Click login button
        driver.findElement(By.xpath("//button[@data-qa='login-button']")).click();

        // Wait for login confirmation
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[contains(text(),'Logged in as')]")));

        // Go to products page
        driver.findElement(By.xpath("//a[@href='/products']")).click();

        // Remove ads
        removeAds();

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Add first product
        WebElement product1 = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[data-product-id='1']")));

        js.executeScript("arguments[0].scrollIntoView(true);", product1);
        js.executeScript("arguments[0].click();", product1);

        // Click Continue Shopping
        WebElement continueBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//button[contains(text(),'Continue Shopping')]")));

        js.executeScript("arguments[0].click();", continueBtn);

        // Add second product
        WebElement product2 = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[data-product-id='2']")));

        js.executeScript("arguments[0].scrollIntoView(true);", product2);
        js.executeScript("arguments[0].click();", product2);

        // View Cart
        WebElement viewCart = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//u[contains(text(),'View Cart')]")));

        js.executeScript("arguments[0].click();", viewCart);

        System.out.println("Two products added successfully!");
    }

    @AfterMethod
    public void closeBrowser() {

        //driver.quit();
    }
}