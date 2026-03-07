package testbase;


import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.openqa.selenium.remote.RemoteWebDriver;
public class baseclass {
		public static WebDriver driver;
		public  Logger logger;
		public Properties p ;
		 @BeforeClass(groups={"master","sanity","regression","functional"})
		 @Parameters({"browser"})
		 public void setup(String br) throws IOException 
		 {
			
			  FileReader file=new FileReader("./src//main//resources//config.properties");
			 p=new Properties();
			 p.load(file);
			 
			 if(p.getProperty("execution_env").equalsIgnoreCase("remote"))
					 {
				 DesiredCapabilities capabilities=new DesiredCapabilities();
				 switch(br.toLowerCase()) {
				 case "chrome": capabilities.setBrowserName("chrome");break;
				 case "edge": capabilities.setBrowserName("MicrosoftEdge");break;
				 default: System.out.println("no matching browser");return;
				 }
				 driver= new RemoteWebDriver(new URL("http://192.168.29.109:4444/wd/hub"),capabilities);
					 }
			 
			 if(p.getProperty("execution_env").equalsIgnoreCase("local")) 
			 {
				 switch(br)
				 {
				 case "chrome" :driver=new ChromeDriver(); break;
				 default : System.out.println("invalid browser");
				 }
			 }
			 //driver=new ChromeDriver();
			 driver.get(p.getProperty("AppURL"));
			 driver.manage().deleteAllCookies();
			 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
			 driver.manage().window().maximize();
			 logger=LogManager.getLogger(this.getClass());
		 }
		 @AfterClass(groups={"master","sanity","regression","functional"})
		public void teardown() 
		 {
			 driver.close();
		 }
		 public String random_number() {
			  String generatednumber=RandomStringUtils.randomNumeric(4);
			  return generatednumber;
			 }
			 public String random_email() {
				  String generatedemail=RandomStringUtils.randomAlphabetic(4);
				  return generatedemail;
				 }
			 public String random_fname() {
				  String generatedname=RandomStringUtils.randomAlphabetic(4);
				  return generatedname;
				 }
			 public String random_lname() {
				  String generatedlname=RandomStringUtils.randomAlphabetic(4);
				  return generatedlname;
			 }	 
			 public String enter_password() {
				 String generatedpassword_alphabet=RandomStringUtils.randomAlphabetic(5);
				 String generatedpassword_number=RandomStringUtils.randomNumeric(4);
				 String final_password=generatedpassword_alphabet+"@"+generatedpassword_number;
				 return final_password;

			 }
			 public String capturescreenshot(String tname) {
				 String timestamp=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
				 TakesScreenshot ts= (TakesScreenshot)driver;
				 File sourcefile=ts.getScreenshotAs(OutputType.FILE);
				 String targetfilepath=(System.getProperty("user.dir")+"\\screenshots"+tname+timestamp);
				 File targetfile=new File(targetfilepath);
				 sourcefile.renameTo(targetfile);
				 return targetfilepath;
			 }
	}



