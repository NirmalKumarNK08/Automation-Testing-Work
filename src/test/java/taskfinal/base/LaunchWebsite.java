package taskfinal.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class LaunchWebsite {

	protected WebDriver dr;

	  @BeforeMethod
	  public void setUp() {
		  dr=new ChromeDriver();
		  dr.get("https://sauce-demo.myshopify.com/account/register");
		  dr.manage().window().maximize();
	  }

	  @AfterMethod
	  public void teanDown() {
//		  dr.quit();
	  }
}
