package uitest;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import pageobjects.LoginPage;
@Listeners(listeners.TestListener.class)

public class DashboardTest extends BaseTest {
	
	
	 LoginPage page;
		
		@BeforeClass
		public void pagesetup() {
			page = new LoginPage(driver);
		}
			
		
		@Test(priority=0,enabled=true)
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

		@Test(priority=1,enabled=true)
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
		@Test(priority=2,enabled=true)
		public void about() {
			page.about();
			Assert.assertTrue(driver.getCurrentUrl().contains("Sauce AI"));

			
		}
		

}
