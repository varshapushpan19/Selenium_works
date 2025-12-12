package testNGpkg;

import org.testng.annotations.Test;

public class Dependsonmthds {
//	@Test(enabled=false)
//	public void reg() {
//		System.out.println("regmthd");
	//}
	
	@Test()
	public void reg() {
		System.out.println("regmthd");
	}
	
	@Test(dependsOnMethods="reg")
	public void log() {
		System.out.println("log mthd");
	}
	
	@Test(dependsOnMethods = {"reg","log"})
	public void home() {
		System.out.println("home mthd");
	}
}

