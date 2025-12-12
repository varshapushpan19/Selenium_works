package testNGpkg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Annotationspgm {
	@BeforeTest
	public void beforetestmthd() {
		System.out.println("@Beforetest method");
	}

	@BeforeMethod
	public void beforemethodmthd() {
		System.out.println("@Beforemethod method");
	}
	
	@Test
	public void mthd1() {
		System.out.println("@test mthd1");
		
	}
	
	@Test
	public void mthd2() {
		System.out.println("@test mthd2");}
		
	

	@Test
	public void mthd3() {
		System.out.println("@test mthd3");}
	
	@AfterMethod
	public void aftermthd() {
		System.out.println("@Aftermethod mthd");
	}
		
	@AfterTest
	public void aftertest() {
		System.out.println("@aftertest mthd");
	}
	
}
