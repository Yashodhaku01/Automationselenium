package base;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;

import pageobjects.LoginPage;

public class BaseTest {
	
	 public WebDriver driver;
	
	 public static Logger log =
	            LogManager.getLogger(BaseTest.class);
	@BeforeClass
	public void browsersetup() {
		//driver.get("https://WWW.saucedemo.com/");

		ChromeOptions options=new ChromeOptions();
		//not worked for popups
		options.addArguments("--disable-notification");
		options.addArguments("--start-maximized");
		Map<String, Object> preferences =new HashMap<>();
		preferences.put("credentials_enable_service", false);
		preferences.put("profile.password_manager_enabled", false);
		preferences.put("profile.password_manager_leak_detection", false);
        //json format
        options.setExperimentalOption("prefs", preferences);
		driver= new ChromeDriver(options);

		
		//driver=new ChromeDriver();
		driver.get("https://WWW.saucedemo.com/");
		//page=new LoginPage(driver);
		log.info("launched app successfully");
		
	}
	//it helps listeners to interact with browsers
	public WebDriver getDriver() {
		return driver;
	}
		
	
    public String captureScreenshot(String testName) {
		String path=System.getProperty("user.dir")+"/screenshots/" + testName +".png";
		try {
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File dest=new File(path);
		FileUtils.copyFile(src,dest);
		}catch(IOException e) {
			e.printStackTrace();
		}
		return path;
	}
    
    @AfterClass
    public void quit() {
    	driver.quit();
    }

		}
	
	
//	@AfterClass
//	public void quit() {
//	driver.quit();
//    log.info("session closed");	
//    }
//
//}
