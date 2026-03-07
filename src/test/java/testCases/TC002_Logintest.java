package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.homePage;
import pageObjects.loginpage;
import pageObjects.myaccountpage;
import testbase.baseclass;

public class TC002_Logintest extends baseclass
{
	@Test(groups= {"regression","master"})
  public void loginverify() 
  {
		try {
	  logger.info("login test TC002 starting");
	  homePage hp=new homePage(driver);
	  hp.clickmyaccount();
	  hp.clicklogin();
	  
	  loginpage lp=new loginpage(driver);
	  lp.enter_email(p.getProperty("username"));
	  lp.enter_password(p.getProperty("password"));
	  lp.clicklogin_btn();
	  
	  myaccountpage map=new myaccountpage(driver);
	  boolean targetpage=map.ismyaccounttextexist();
	  Assert.assertEquals(targetpage,true);
		}
		catch(Exception e) 
		{
			Assert.fail();
		}
		logger.info("login test completed");
  }
}
