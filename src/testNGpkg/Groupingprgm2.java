package testNGpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Groupingprgm2 {
	ChromeDriver driver;
	
	@BeforeTest(alwaysRun=true)
	public void setup() {
		System.out.println("@Befortest mthd");
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
				
	}
	
@Test(priority=1,groups="verify")
public void urlverification() {
	System.out.println("urlvalidation mthd");
	String url= driver.getCurrentUrl();
	System.out.println(url);
}

@Test(priority=2,groups="validation")
public void titlevalidation() {
	System.out.println("titlevalidation mthd");
	String title=driver.getTitle();
	System.out.println(title);
}

@Test(priority=3,groups= {"logingroup","verify"})
public void login() {
	System.out.println("loginmthd");
	WebElement username=driver.findElement(By.id("email"));
    username.sendKeys("abc");
    
    WebElement password=driver.findElement(By.id("pass"));
    password.sendKeys("abc123");
    
    WebElement loginbtn=driver.findElement(By.name("login"));
    loginbtn.click();
    
    
}

@AfterTest(alwaysRun=true)
public void teardown() {
	driver.quit();
}
}
