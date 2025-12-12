package testNGpkg;

import org.junit.After;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Crossbrowserpgm {
	
	WebDriver driver;
	
	@Parameters("browser")
	@BeforeTest
	public void setup(String browser) {
		
		if(browser.equalsIgnoreCase("chrome")) {
			driver= new ChromeDriver();
			System.out.println("chrome browser loaded successfully");
			
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
			System.out.println("firefox browser loaded successfully");
			
		}
		
		else
	{
		driver=new InternetExplorerDriver();
		System.out.println("internet Explorerdriver browser loaded successfully");
	}
	}
		
		@Test
		public void dis () throws Exception{
			driver.get("https://www.facebook.com/");
			driver.manage().window().maximize();
		}
		
		@After
		public void teardown() {
			driver.quit();
		}
		
		
		
		
	}


