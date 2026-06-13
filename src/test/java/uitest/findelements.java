package uitest;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class findelements {

	@Test(priority=0,enabled=true)
	public void findElements() {
		
	
	WebDriver driver = new ChromeDriver();
//	driver.get("https://www.google.com");
//	driver.find_element(By.Xpath, "//textarea[@name='q']").send_keys("automation testing")

	driver.get("http://www.ajayautomates.com");
	List<WebElement> links=driver.findElements(By.tagName("a"));
	
	System.out.println("total count is"+links.size());
	
	for(int i=0;i<links.size();i++) {
		String linktext=links.get(i).getText();
		System.out.println(linktext);
	}
	//driver.quit();
	
	
	
	

	}

}
