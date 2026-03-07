package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.accountRegistration;
import pageObjects.homePage;
import testbase.baseclass;

public class TC001_AccountRegistration extends baseclass{
 

 @Test(groups={"functional"})
 public void login() 
 
 {
	logger.info("validating test TC001");
	try {
	 homePage hp=new homePage(driver);
	 hp.clickmyaccount();
	 hp.clickregister();
	 
	 accountRegistration ar=new accountRegistration(driver);
	 ar.enterfirstname(random_fname());
		logger.info("Entered first name");


	 ar.enterlastname(random_lname());
		logger.info("Entered last name");


	 ar.enteremail(random_email()+"@gmail.com");
		logger.info("Entered gmail");


	 ar.enternumber(random_number());
		logger.info("Entered number");

	 
	 String Password=enter_password();
	 ar.inputpassword(Password);
	 ar.confirmpassword(Password);
	 ar.checkbox();
	 ar.ppolicy();
	 ar.conbtn();
	 String confmsg=ar.confirmationmessage();
	 
	 if (confmsg.equals("Your Account Has Been Created!")) {
		 Assert.assertTrue(true);
	 }
	 else {
		 logger.error("test failed");
			logger.debug("debug logs ");
			Assert.assertTrue(false);
	 }
	 
	}
	catch(Exception e) {
		
		Assert.fail();
	}
	logger.info("finished implementing TC001");
 }
 
}
