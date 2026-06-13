package uitest;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class alerts {
	
WebDriver driver;
	
	@Test
	public void dropdownvalidation() throws InterruptedException {
		driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		WebElement alerts=driver.findElement(By.xpath("//button[text()='Click for JS Alert']"));
		alerts.click();
		Alert alert=driver.switchTo().alert();
		alert.accept();
		alert.dismiss();
		driver.quit();
		//https://github.com/AjayAutomates/HybridFramework.git
		//https://github.com/ajayautomates/HybridFramework

}
}
