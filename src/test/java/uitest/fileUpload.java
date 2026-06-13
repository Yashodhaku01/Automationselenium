package uitest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

//\\users\\path\\image.png
public class fileUpload {
	
	WebDriver driver;
	
	@Test
	public void fileupload() {
		driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/upload");
		WebElement filepath=driver.findElement(By.id("file-upload"));
		filepath.sendKeys("C:\\uploads\\gorest.txt");
		WebElement clickupload=driver.findElement(By.id("file-submit"));
		clickupload.click();
		WebElement succesmsg=driver.findElement(By.tagName("h3"));
		Assert.assertEquals(succesmsg.getText(), "File Uploaded!");
		driver.quit();
	}

}
