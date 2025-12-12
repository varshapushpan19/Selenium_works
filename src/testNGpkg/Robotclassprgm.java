package testNGpkg;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Robotclassprgm {
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.ilovepdf.com/word_to_pdf");
		driver.manage().window().maximize();
	}
	@Test
	public void robotpgm() throws Exception {
		
		WebElement uplbtn=driver.findElement(By.xpath("//*[@id=\"pickfiles\"]"));
		uplbtn.click();
		fileupload("C:\\Users\\USER\\Downloads\\Document.docx");
		
		
	}
	public  void fileupload(String p) throws Exception {
		
		StringSelection strSelection =new StringSelection(p);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(strSelection,null);
		
		Robot rob =new Robot();
		
		rob.delay(3000);
		
		rob.keyPress(KeyEvent.VK_CONTROL);
		rob.keyPress(KeyEvent.VK_V);
		rob.keyRelease(KeyEvent.VK_V);

	
		rob.keyRelease(KeyEvent.VK_CONTROL);
		
		rob.keyRelease(KeyEvent.VK_ENTER);
		rob.keyPress(KeyEvent.VK_ENTER);
		
		
	}

}
