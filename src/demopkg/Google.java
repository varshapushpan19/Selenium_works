package demopkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class Google {

	public static void main(String[] args) {

		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://www.google.com/");
		
		
		String exp_title="Google";
		
		String actual_title= driver.getTitle();
		
		if(exp_title.equals(actual_title)) {
			
			
			System.out.println("successfull");
		}
		else {
			System.out.println("unsuccessfull");
		}
		
		
	}

}
