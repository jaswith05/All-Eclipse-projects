package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class LoginSteps {

    WebDriver driver;

    @Given("User opens login page")
    public void open_login_page() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/login");
    }

    @When("User enters username {string}")
    public void enter_username(String username) {
        driver.findElement(By.id("username")).sendKeys(username);
    }

    @When("User enters password {string}")
    public void enter_password(String password) {
        driver.findElement(By.id("password")).sendKeys(password);
    }

    @When("User clicks login button")
    public void click_login() {
        driver.findElement(By.cssSelector("button[type='submit']")).click();
    }

    @Then("User should see {string}")
    public void user_should_see_success_message(String expectedMessage) {

        String message = driver.findElement(By.id("flash")).getText();

        if (message.contains(expectedMessage)) {
            System.out.println("Test passed");
        } else {
            System.out.println("Test Failed");
        }

        driver.quit();
    }
}