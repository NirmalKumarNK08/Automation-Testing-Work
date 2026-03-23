package taskfinal.task;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
protected WebDriver dr;
	
	private By firstname=By.name("customer[first_name]");
	private By lastname=By.name("customer[last_name]");
	private By email=By.name("customer[email]");
	private By password=By.name("customer[password]");
	private By create=By.xpath("//input[@value=\"Create\"]");
	
	
	public LoginPage(WebDriver dr)
	{
		 this.dr=dr;
	}
	
	public void FirstName(String fn) {
		dr.findElement(firstname).sendKeys(fn);
	
  }
	public void LastName(String ln) {
		dr.findElement(lastname).sendKeys(ln);
	
  }
	public void Email(String mail) {
		dr.findElement(email).sendKeys(mail);
	
  }
	public void Password(String pwd) {
		dr.findElement(password).sendKeys(pwd);
	
  }
  
	public void Create() {
		dr.findElement(create).click();
	}
	
}
