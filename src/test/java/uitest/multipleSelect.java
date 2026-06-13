package uitest;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class multipleSelect {
	
	WebDriver driver;
	
	@Test
	public void multi() {
		driver=new ChromeDriver();
		driver.get("https://syntaxprojects.com/basic-select-dropdown-demo.php");
		WebElement multiselect= driver.findElement(By.xpath("//select[@multiple='multiple']"));
		Select drpdown= new Select(multiselect);
		if(drpdown.isMultiple()) {
			drpdown.selectByVisibleText("California");
			drpdown.selectByVisibleText("Florida");

		
		
		List<WebElement> selectedoptions=drpdown.getAllSelectedOptions();
		System.out.println("selected options are");
		for(int i=0;i<selectedoptions.size();i++) {
			WebElement optn=selectedoptions.get(i);
			System.out.println(optn.getText());
			
		}
	}
		else {
			System.out.println("not a multiselect dropdown");
		}
		
		
	}
}



