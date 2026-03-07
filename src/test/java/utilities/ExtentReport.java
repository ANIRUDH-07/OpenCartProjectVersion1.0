package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testbase.baseclass;

public class ExtentReport implements ITestListener
{
	
   public ExtentSparkReporter Sparkreporter;
   public ExtentReports extent;
   public ExtentTest test ; 
   String repname;
   public void onStart(ITestContext testcontext) 
   {
	   SimpleDateFormat df=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
	   Date dt=new Date();
	   String currenttimestamp=df.format(dt);
	   repname="TestReport-"+currenttimestamp+".html";
	   Sparkreporter = new ExtentSparkReporter(".\\reports\\"+repname);
	   
	   Sparkreporter.config().setDocumentTitle("Opencart Automation Report");
	   Sparkreporter.config().setReportName("testing report");
	   Sparkreporter.config().setTheme(Theme.DARK);
	   extent = new ExtentReports();
		extent.attachReporter(Sparkreporter);
	   String browser=testcontext.getCurrentXmlTest().getParameter("browser");
	   extent.setSystemInfo("browser", browser);
	   
	   List<String>groups=testcontext.getCurrentXmlTest().getIncludedGroups();
	   if(!groups.isEmpty()) 
	   {
		   extent.setSystemInfo("Groups", groups.toString());
	   }
   }
   public void onTestSuccess(ITestResult result) 
   {
	   test=extent.createTest(result.getName());
	   test.assignCategory(result.getMethod().getGroups());
	   test.log(Status.PASS, "Test case is passed"+result.getName());
   }
   public void onTestFailure(ITestResult result) 
   {
	   test=extent.createTest(result.getName());
	   test.assignCategory(result.getMethod().getGroups());
	   test.log(Status.FAIL, "Test case is failed"+result.getName());
	   test.log(Status.INFO,result.getThrowable().getMessage());
	   
	   try 
	   {
		String imgpath=new baseclass().capturescreenshot(result.getName());
		test.addScreenCaptureFromPath(imgpath);
		test.addScreenCaptureFromPath(imgpath);
	   }
	   catch(Exception e) {
		   e.printStackTrace();
	   }
   }
   public void onFinish(ITestContext testcontext) 
   {
	   extent.flush();

		

   }
   
}
