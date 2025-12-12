package Junit_pkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locatoraprgm2 {
	ChromeDriver driver;

   @Before
   public void setup() {
	   driver=new ChromeDriver();
	   driver.get("https://keralaproperty.in/member/login/");
	   driver.manage().window().maximize();
	   
   }
	
	@Test
	public void login() {
		WebElement ulogin=driver.findElement(By.id("ulogin"));
		ulogin.sendKeys("sohshhs");
		
		WebElement upass=driver.findElement(By.id("upass"));
		upass.sendKeys("upass");
		
		WebElement sub_logbtn=driver.findElement(By.id("sub_logbtn"));
		sub_logbtn.click();
	
		
		
		
	}
	

}
