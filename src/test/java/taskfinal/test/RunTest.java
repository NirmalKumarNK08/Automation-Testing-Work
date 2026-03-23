package taskfinal.test;

import org.testng.annotations.Test;

import taskfinal.base.LaunchWebsite;
import taskfinal.task.LoginPage;

public class RunTest  extends LaunchWebsite{
  @Test
  public void f() {
	  LoginPage lp= new LoginPage(dr);
	  lp.FirstName("tiru");
	  lp.LastName("rao");
	  lp.Email("tiru@gmail.com");
	  lp.Password("123456");
	  lp.Create();
  }
}
