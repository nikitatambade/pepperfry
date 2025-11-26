package utils;
 
	 
	import java.awt.Desktop;
	import java.io.File;
	import java.io.IOException;
	import java.text.SimpleDateFormat;
	import java.util.Date; 
	import org.testng.ITestContext;
	import org.testng.ITestListener;
	import org.testng.ITestResult;
	import com.aventstack.extentreports.*;
	import com.aventstack.extentreports.reporter.ExtentSparkReporter;
 
import base.BaseClass;

	public class ExtendReports implements ITestListener {
	    private static ExtentReports extent;
	    private static ExtentTest test;
	    String reportName;
	    @Override
	    public void onStart(ITestContext context) {
	        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
	        reportName = "TestReport_" + timestamp + ".html";
	        ExtentSparkReporter spark = new ExtentSparkReporter(
	                System.getProperty("user.dir") + "/reports/" + reportName);
	        extent = new ExtentReports();
	        extent.attachReporter(spark);
	        extent.setSystemInfo("OS", "Windows");
	        extent.setSystemInfo("Environment", "QA");
	    }
	    @Override
	    public void onFinish(ITestContext context) {
	        extent.flush();
	        try {
	            Desktop.getDesktop().browse(
	                    new File(System.getProperty("user.dir") + "/reports/" + reportName).toURI()
	            );
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	    @Override
	    public void onTestSuccess(ITestResult result) {
	        test = extent.createTest(result.getName());
	        test.log(Status.PASS, "Test Passed");
	    }
	    @Override
	    public void onTestFailure(ITestResult result) {
	        test = extent.createTest(result.getName());
	        test.log(Status.FAIL, "Test Failed");
	        test.log(Status.INFO, result.getThrowable());
	        try {
	            String path = BaseClass.driver != null
	                    ? new BaseClass().captureScreen(result.getName())
	                    : "Driver is NULL";
	            test.addScreenCaptureFromPath(path);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	    @Override
	    public void onTestSkipped(ITestResult result) {
	        test = extent.createTest(result.getName());
	        test.log(Status.SKIP, "Test Skipped");
	    }
	}
 