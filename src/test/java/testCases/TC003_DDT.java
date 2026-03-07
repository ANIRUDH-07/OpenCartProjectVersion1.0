package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.homePage;
import pageObjects.loginpage;
import pageObjects.myaccountpage;
import testbase.baseclass;
import utilities.dataprovider;


public class TC003_DDT extends baseclass
{
	@Test(dataProvider="logintest",dataProviderClass=dataprovider.class,groups= {"master","sanity"})
	  public void login_ddt(String email ,String password , String result) 
	  {
			
		  try {
	      logger.info("data driven test TC003 started");
	      logger.info("homepage launched");
	      
		  homePage hp=new homePage(driver);
		  hp.clickmyaccount();
		  hp.clicklogin();
		  
		  logger.info("log-in page launched");
		  loginpage lp=new loginpage(driver);
		  lp.enter_email(email);
		  lp.enter_password(password);
		  lp.clicklogin_btn();
		  
		  logger.info("account page launched");
		  myaccountpage map=new myaccountpage(driver);
		  boolean targetpage=map.ismyaccounttextexist();
		 
		  if(result.equalsIgnoreCase("valid")) 
		  {
			if(targetpage==true) 
			{
				map.clicklogout();
				Assert.assertTrue(true);
			}
			else
			{
				Assert.assertTrue(false);
			}
		  }
		  if(result.equalsIgnoreCase("invalid"))
		  {
				if(targetpage==true) 
				{
					map.clicklogout();
					Assert.fail();
				}
				else
				{
					Assert.assertTrue(false);
				}
			  }
		  }
		  catch(Exception e) {
			  Assert.fail();
		  }
	}
			
}

