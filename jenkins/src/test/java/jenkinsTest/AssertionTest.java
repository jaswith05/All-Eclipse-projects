package jenkinsTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.annotations.Test;

public class AssertionTest {
    
    WebDriver driver;

    @BeforeClass
    public void setup() {
      
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.google.com");
    }

    @Test
    public void verifyTitle() {
        String expectedTitle = "Google";
        
        String actualTitle = driver.getTitle();
        
        // Optimization: Added a custom error message for the report
        Assert.assertEquals(actualTitle, expectedTitle, "The page title does not match!");
    }

    @AfterClass
    public void tearDown() {
        // Closes the browser after the test class is finished
        if (driver != null) {
            driver.quit();
        }
    }
}