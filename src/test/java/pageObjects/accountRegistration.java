package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class accountRegistration extends basePage {

	public accountRegistration(WebDriver driver) {
		super(driver);
		
	}
	@FindBy(xpath="//input[@id='input-firstname']") WebElement firstname;
	@FindBy(xpath="//input[@id='input-lastname']") WebElement lastname;
	@FindBy(xpath="//input[@id='input-email']") WebElement email;
	@FindBy(xpath="//input[@id='input-telephone']") WebElement telephone;
	@FindBy(xpath="//input[@id='input-password']") WebElement input_password;
	@FindBy(xpath="//input[@id='input-confirm']") WebElement confirm_passoword ;
	@FindBy(xpath="//label[normalize-space()='Yes']") WebElement yes_checkbox;
	@FindBy(xpath="//input[@name='agree']") WebElement privacypolicy ;
	@FindBy(xpath="//input[@value='Continue']") WebElement continue_btn ;
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']") WebElement text ;
	public void enterfirstname(String fname) 
	{
		firstname.sendKeys(fname);
	}
	public void enterlastname(String lname) 
	{
		lastname.sendKeys(lname);
	}
	public void enteremail(String Email) 
	{
		email.sendKeys(Email);
	}
	public void enternumber(String number) 
	{
		telephone.sendKeys(number);
	}
	public void inputpassword(String password) 
	{
		input_password.sendKeys(password);
	}
	public void confirmpassword(String cpassword) 
	{
		confirm_passoword.sendKeys(cpassword);
	}
	public void checkbox() 
	{
		yes_checkbox.click();
	}
	public void ppolicy() 
	{
		privacypolicy .click();
	}
	
	public void conbtn() 
	{
		continue_btn.click();
	}
	
	
	public String confirmationmessage() 
	{
		try {
			return text.getText();
		}
		catch (Exception e){
			return e.getMessage();
		}
	}

}
