package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class TestListener implements ITestListener {

    ExtentSparkReporter reporter = new ExtentSparkReporter("ExtentReport.html");
    ExtentReports extent = new ExtentReports();
    ExtentTest test;

    public void onStart(org.testng.ITestContext context){
        extent.attachReporter(reporter);
    }

    public void onTestStart(ITestResult result){
        test = extent.createTest(result.getName());
    }

    public void onTestSuccess(ITestResult result){
        test.pass("Test Passed");
    }

    public void onTestFailure(ITestResult result){
        test.fail("Test Failed");
    }

    public void onFinish(org.testng.ITestContext context){
        extent.flush();
    }
}