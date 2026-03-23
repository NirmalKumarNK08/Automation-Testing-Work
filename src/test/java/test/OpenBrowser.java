package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenBrowser {

	public static void main(String[] args) {
		
		WebDriver wb=new ChromeDriver();
		
		wb.get("https://www.google.com");
		
		
		

	}

}
