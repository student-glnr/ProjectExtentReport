package extentreport;

import org.testng.ITestContext;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReport1 {
	 public ExtentSparkReporter sparkreporter;
	  public ExtentReports reports;
	  public ExtentTest test;
	  
		 public void onStart(ITestContext context) {
			 sparkreporter =new ExtentSparkReporter(System.getProperty("user.dir")+"\\ER1\\"+"report1.html");
			 sparkreporter.config().setDocumentTitle("Testing Practise");
			 sparkreporter.config().setReportName("Test -1");
			 sparkreporter.config().setTheme(Theme.STANDARD);
			 
			 reports=new ExtentReports();
			 reports.attachReporter(sparkreporter);
			 reports.setSystemInfo("environment","QC");
			 reports.setSystemInfo("name","rahul");
			 reports.setSystemInfo("operating system","windows 11");
			 
		 
			  }
		 
		 public void onTestSuccess(ITestResult result) {
			test=reports.createTest(result.getName());
			test.log(Status.PASS,"execution is success ");
			
			
			  }
		 
		 
		 public void onTestFailure(ITestResult result) {
			 test=reports.createTest(result.getName());
			 test.log(Status.FAIL,"execution fails"+result.getName());
			 test.log(Status.FAIL, result.getThrowable());
			 
			  }
		 
		 public void onTestSkipped(ITestResult result) {
			test=reports.createTest(result.getName());
			test.log(Status.SKIP,"execution is skipped");
			  }

		 public void onFinish(ITestContext context) {
			 reports.flush();
			  }
}
