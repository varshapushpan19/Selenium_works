package Junit_pkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdownpgm {

	ChromeDriver driver;
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	    driver.manage().window().maximize();
		}
	@Test
	public void goolesearch() {
		WebElement day=driver.findElement(By.xpath("//*[contains(@class,'day')]"));
		Select obj=new Select(day);
		obj.selectByValue("11");
		
		
		WebElement month=driver.findElement(By.xpath("//*[contains(@class,'middle month')]"));
		Select obj1=new Select(month);
		obj1.selectByVisibleText("NOV");
		
		WebElement year=driver.findElement(By.xpath("//*[contains(@class,'year')]"));
		Select obj2=new Select(year);
		obj2.selectByIndex(3);
		
		
	}
	
	
}

