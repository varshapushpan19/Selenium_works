package Junit_pkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

import org.junit.Test;

public class Linkvalidation {
	
	
	String url="http://www.google.com/";
	@Test
	public void linktest() throws Exception {
		URI ob=new URI(url);
		URL link=ob.toURL();
		HttpURLConnection con=(HttpURLConnection)link.openConnection();
		
		int respcode=con.getResponseCode();
		System.out.println("Response code"+respcode);
				
	}
	

}
