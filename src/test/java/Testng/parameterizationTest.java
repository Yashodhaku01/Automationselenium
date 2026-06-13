package Testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;
//import org.testng.annotations.Parameters;
public class parameterizationTest {
	
	
	WebDriver driver;
	//@Parameters({"browser", "env"})
	@Test
	public void launchapp(String browser, String env) {
		if(browser.equalsIgnoreCase("chrome"))
		{
			driver=new ChromeDriver();
			
		}
		else if(browser.equalsIgnoreCase("edge")) {
			driver= new EdgeDriver();
		}
		
		String url="";
		
		if(env.equalsIgnoreCase("qa"))
		{
			url="http://www.ajayautomates.com/";
		} else if (env.equalsIgnoreCase("prod"))
		{
			url="https://prod.ajayautomates.com/";
		}
		
		driver.get(url);
		driver.quit();
		
		}
	}


