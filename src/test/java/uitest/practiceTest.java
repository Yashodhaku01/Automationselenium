package uitest;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class practiceTest {
	
	WebDriver driver;
	
	@BeforeClass
	public void befiretest() {
		
		ChromeOptions options=new ChromeOptions();
		Map<String, Object> preferences =new HashMap<>();
		preferences.put("profile.password_manager_leak_detection", false);

		driver=new ChromeDriver(options);
		driver.get("https://www.saucedemo.com/");
		
		
	}
	@Test
	public void login() {
		
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		
		
	}
	@Test
	public void logoutTest() {
		String pageTitle=driver.getTitle();
		String expected="Swag Labs";
		Assert.assertEquals(pageTitle, expected);
		//react-burger-menu-btn
		driver.findElement(By.id("react-burger-menu-btn")).click();
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
		


		driver.findElement(By.id("logout_sidebar_link")).click();


	}

}
