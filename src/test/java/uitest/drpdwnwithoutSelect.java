package uitest;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class drpdwnwithoutSelect {
 WebDriver driver;
 
 @Test
 public void drpdwn() {
	 driver=new ChromeDriver();
	 driver.get("https://www.spicejet.com/");
	 
	 WebElement selectinr=driver.findElement(By.xpath("//div[text()='INR']"));
	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(selectinr)); 
		selectinr.click();
		
		List<WebElement> drpdwnlist= driver.findElements(By.xpath("//div[contains(@class, 'css-1dbjc4n r-1habvwh')][contains(@class, 'r-1otgn73')]"));
		////div[contains(@class,'css-76zvg2')]"));
		for(int i=0;i<drpdwnlist.size();i++) {
			String value=drpdwnlist.get(i).getText();
			System.out.println(value);
			
			if(value.equals("USD")) {
				drpdwnlist.get(i).click();
	    		System.out.println("USD Selected successfully");
	    		break;
	    	}
	    }
	    
	    driver.quit();
	}
			
			
		
 }

