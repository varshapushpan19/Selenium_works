package testNGpkg;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameterizationprgm {
	@Parameters("s")
	@Test
	public void test1(String s) {
		System.out.println("test1 mthd");
		System.out.println(s);
	}

}
