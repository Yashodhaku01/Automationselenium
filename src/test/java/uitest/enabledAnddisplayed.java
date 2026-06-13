package uitest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class enabledAnddisplayed {
	
	WebDriver driver;
	
	@BeforeClass
	public void browsersetup() {
		driver =new ChromeDriver();
	
		driver.get("https://the-internet.herokuapp.com/dynamic_controls");

}
//	@Test(priority=0,enabled=true)
//	public void verifyEnabled() {
//		WebElement input=driver.findElement(By.xpath("//form[@id='input-example']/input"));
//		WebElement enabled=driver.findElement(By.xpath("//form[@id='input-example']/button"));
//		boolean enablebtnbeforeclick = 	input.isEnabled();
//		System.out.println("Before clicking the btn the state is" +enablebtnbeforeclick);
//		enabled.click();
//		
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.elementToBeClickable(input));
//		boolean enablebtnafterclick = 	input.isEnabled();
//	    System.out.println("After clicking the btn the state is" +enablebtnafterclick);
//	    input.sendKeys("ajayautomates");
//	    
//	    
//	    
//}
	@Test
	public void verifyselected() {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		WebElement checkbox=driver.findElement(By.xpath("//div[@id='checkbox']/input"));
		checkbox.click();
		boolean selected=checkbox.isSelected();
		System.out.println("after clicking on checbox"+ selected);
		WebElement button=driver.findElement(By.xpath("//button[@type='button']"));
		button.click();
	}
	@AfterClass
	public void teardown()
	{
		driver.quit();
	}	

	}
		
	
