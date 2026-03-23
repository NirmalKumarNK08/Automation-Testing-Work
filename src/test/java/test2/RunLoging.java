package test2;

import org.testng.annotations.Test;

import base.LaunchWebsite;
import test1.LoginPage;

public class RunLoging extends LaunchWebsite {
  @Test
  public void run() {
	  LoginPage lp= new LoginPage(dr);
	  lp.enterUserName("abcd");
	  lp.enterPassword("23456");
  }
}
