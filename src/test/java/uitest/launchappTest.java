package uitest;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utilities.ExcelUtil;

import base.BaseTest;
import pageobjects.LoginPage;

@Listeners(listeners.TestListener.class)

public class launchappTest extends BaseTest {
	
	// WebDriver driver;
	 LoginPage page;
	
	@BeforeClass
	public void pagesetup() {
		page = new LoginPage(driver);
	}
		

	@Test(priority=0,enabled=true)
	public void validatetitle() {
		
	
		String pagetitle=driver.getTitle();
		String expectedTitle="Swag Labs";
		Assert.assertEquals(pagetitle,expectedTitle);
		log.info("page title validated successfully");
		//Assert.assertTrue(driver.findElement(By.name("user-name")).isDisplayed());
		Assert.assertTrue(page.isusernamedisplayed());
		//Assert.assertTrue(driver.findElement(By.id("password")).isDisplayed());
		Assert.assertTrue(page.ispassworddisplayed());

		//Assert.assertTrue(driver.findElement(By.name("login-button")).isDisplayed());
		Assert.assertTrue(page.isloginbtndisplayed());


		
	}
	

//	@Test(priority=1,enabled=true)
//	public void invalidLoginTest() {
//		
//		driver.findElement(By.id("user-name")).sendKeys("hdgd");
//		driver.findElement(By.id("password")).sendKeys("fhf");
//		driver.findElement(By.name("login-button")).click();
//		String errormsg=driver.findElement(By.cssSelector("h3")).getText();
//		Assert.assertTrue(errormsg.contains("Username and password do not match any"));
//		
//		
//		
//	}
	@Test(priority=1,enabled=true)
	public void invalidLoginTest() {
		
		// latest commented for excel page.logintoapp("hdgd", "fhf");
		//driver.findElement(By.id("user-name")).sendKeys("hdgd");
		//driver.findElement(By.id("password")).sendKeys("fhf");
		//driver.findElement(By.name("login-button")).click();
		String username=
				ExcelUtil.getTestData("invalidLoginTest", "Username");
		String password=
				ExcelUtil.getTestData("invalidLoginTest", "Password");
		String expectederror=
				ExcelUtil.getTestData("invalidLoginTest", "ExpectedResult");
	    page.logintoapp(username, password);   // IMPORTANT STEP

		String errormsg=page.geterrormsg();
	
		Assert.assertTrue(errormsg.contains("Username and password do not match any"));
		log.info("test with invalid credentials verified successfully");
		
		
		
	}
	
	


	@Test(priority=2,enabled=true)
	public void emptyCredentialsTest() {
		driver.navigate().refresh();
		//driver.findElement(By.name("login-button")).click();
		page.clicklogin();
		//String errormsg=driver.findElement(By.cssSelector("h3")).getText();
		String errormsg=page.geterrormsg();
		Assert.assertTrue(errormsg.contains("Username is required"));
		log.info("test with empty credentials verified successfully");



		
		
	}
	
	@Test(priority=3,enabled=true)
	public void lockedUserTest() {
		
		
//		driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
//		driver.findElement(By.id("password")).sendKeys("secret_sauce");
//		driver.findElement(By.name("login-button")).click();
		 //page.logintoapp("locked_out_user", "secret_sauce");

		//String errormsg=driver.findElement(By.cssSelector("h3")).getText();
		String username=
				ExcelUtil.getTestData("lockedUserTest", "Username");
		String password=
				ExcelUtil.getTestData("lockedUserTest", "Password");
		String expectederror=
				ExcelUtil.getTestData("lockedUserTest", "ExpectedResult");
	    page.logintoapp(username, password);   // IMPORTANT STEP

	    String errormsg=page.geterrormsg();

		Assert.assertTrue(errormsg.contains("Sorry, this user has been locked out."));
		log.info("test for lockedout user verified successfully");

		
		

	}
	//public static void main(String[] args) {
	   @Test(priority=4,enabled=true)
	    public void login(){
		
		//WebDriver driver=new ChromeDriver();
		//driver.get("https://WWW.saucedemo.com/");
		//driver.quit();
		driver.navigate().refresh();
//		WebElement username=driver.findElement(By.id("user-name"));
//		username.sendKeys("error_user");
//		
//		WebElement password=driver.findElement(By.id("password"));
//		password.sendKeys("secret_sauce");
//		
//		WebElement loginbtn=driver.findElement(By.name("login-button"));
//		loginbtn.click();
		
		page.logintoapp("error_user", "secret_sauce");

		String Currenturl=driver.getCurrentUrl();
		Assert.assertTrue(Currenturl.contains("inventory"));
		log.info("test for login verified successfully");

		
	   }

////		
////		driver.quit();
//		
////		@AfterClass
////		public void quit() {
////			driver.quit();
////		}
////		
//	}
//	   @Test(priority=5,enabled=true)
//		public void logouttTest() {
//			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
//			driver.findElement(By.id("react-burger-menu-btn")).click();
//			driver.findElement(By.id("logout_sidebar_link")).click();
//			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("react-burger-menu-btn")));
//			String CurrentUrl=driver.getCurrentUrl();
//			Assert.assertTrue(CurrentUrl.contains("inventory"));
//			
//
//			
//		}
	  
	   @Test(priority=5,enabled=true)
	   public void logoutTest() {
		   // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		    // Step 1: Click menu button
		   // driver.findElement(By.id("react-burger-menu-btn")).click();

		    // Step 2: Wait until logout is visible
		   // wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("logout_sidebar_link")));

		    // Step 3: Click logout
		  //  driver.findElement(By.id("logout_sidebar_link")).click();

		    // Step 4: Validate
		   // wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-button")));
		   page.logoutapp();
		   Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo"));
			log.info("test for logout verified successfully");

		}

		
		
		
}


