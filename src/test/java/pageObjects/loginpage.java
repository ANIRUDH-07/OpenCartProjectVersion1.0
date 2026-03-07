package pageObjects;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
  

public class loginpage extends basePage {
	
  public loginpage(WebDriver driver) 
  {
	  super(driver);
  }
  @FindBy(xpath="//input[@id='input-email']") WebElement email_input;
  @FindBy(xpath="//input[@id='input-password']") WebElement password_input;
  @FindBy(xpath="//input[@value='Login']") WebElement login_button;
  
  public void enter_email(String email) 
  {
	  email_input.sendKeys(email);
  }
  public void enter_password(String password) 
  {
	  password_input.sendKeys(password);
  }
  public void clicklogin_btn() 
  {
	 login_button.click();
  }
}
