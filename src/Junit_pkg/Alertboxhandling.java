package Junit_pkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alertboxhandling {
	
	ChromeDriver driver;
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/USER/OneDrive/Desktop/Alert.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login() throws Exception {
		WebElement displayalertbox=driver.findElement(By.xpath("//input[@type='button']"));
		displayalertbox.click();
		
		Alert alr=driver.switchTo().alert();
		String text=alr.getText();
		System.out.println("alert text"+text);
		
		Thread.sleep(2000);
		alr.accept();
		
		
		WebElement name=driver.findElement(By.xpath("//*[@name='firstname']"));
		name.sendKeys("abc");
		
		WebElement lastname=driver.findElement(By.xpath("//*[@name='lastname']"));
		lastname.sendKeys("dbc");
		
		WebElement submitbtn=driver.findElement(By.xpath("//input[@value='Submit']"));
		submitbtn.click();
		
		
		
	}

}
