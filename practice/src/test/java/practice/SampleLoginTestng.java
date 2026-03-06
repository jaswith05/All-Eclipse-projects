package practice;

import org.testng.annotations.*;
import org.testng.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.*;


public class SampleLoginTestng {
	
	WebDriver driver=null;
	
	@BeforeMethod
	public void  setup() {
		driver=new EdgeDriver();
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void login() {
		driver.get("https://www.saucedemo.com");
		String title= driver.getTitle();
		Assert.assertEquals(title, "Swag Labs");

		
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		
		
		boolean islogged= driver.findElement(By.className("inventory_list")).isDisplayed();
		Assert.assertTrue(islogged,"login failed");
		
		System.out.println("Sucessfully logged in");
		
		
	}
	
	@AfterMethod
	public void tearDown() {
		if(driver!=null) {
			driver.quit();
		}
	}
}
