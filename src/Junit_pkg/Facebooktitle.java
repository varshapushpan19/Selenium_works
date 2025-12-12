package Junit_pkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebooktitle {
	ChromeDriver driver;
	@Before
	public void setup() {
		
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		driver.manage().window().maximize();             //to make browser maximize
		
		
	}
	@Test
	public void title() {
		String exp_title="Facebook – log in or sign up";
		String act_title=driver.getTitle();
		
		System.out.println(act_title);
		
		if(exp_title.equals(act_title)) {
			System.out.println("title is matched");
		}
		else {
			System.out.println("title is not matche");
		}
	}
	
	@After
	public void teardown() {
		driver.quit();           //to close the browser window after opening is before annotation
	//	driver.close();
		
	}

}
