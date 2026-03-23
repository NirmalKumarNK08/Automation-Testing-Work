package test;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ScrollBarHandling {
  @Test
  public void f()  {
	  WebDriver d= new ChromeDriver();
	  d.get("https://practice.expandtesting.com/scrollbars");
	  JavascriptExecutor j=(JavascriptExecutor) d;
	  WebElement link= d.findElement(By.xpath("//a[@class='my-link']"));
	  j.executeScript("arguments[0].scrollIntoView();",link);
	  try {
		Thread.sleep(3000);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	  link.click();
 
  }
}
