package com.comcast.generic.LisImp;

import java.io.IOException;

//import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcast.hrm.ThreadLocalUtility.UtilityClassObject;
import com.comcast.hrm.webDriverUtility.JavaUtility;
import com.comcast.hrm.webDriverUtility.WebDriverUtility;

public class ExtentListener implements ITestListener {
    ExtentReports extent;
    ExtentTest test;

    public void onStart(ITestContext context) {
    	JavaUtility ju=new JavaUtility();
        ExtentSparkReporter spark = new ExtentSparkReporter("./reports/report"+ju.getSystemDate()+".html");
        spark.config().setDocumentTitle("Automation Report");
        spark.config().setReportName("Regression Suite");
        spark.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("OS", "Windows 11");
        extent.setSystemInfo("Browser", "Chrome");
    }

    public void onTestStart(ITestResult result) {
    	
        test = extent.createTest(result.getMethod().getMethodName());
        UtilityClassObject.setTest(test);
    }

    public void onTestSuccess(ITestResult result) {
        test.log(Status.PASS, "Test passed");
    }

    public void onTestFailure(ITestResult result) {
        WebDriverUtility wu = new WebDriverUtility();
        String ss = null;
        try {
            ss = wu.takeScreenshot(UtilityClassObject.getDriver(), "base64");
        } catch (IOException e) {
            e.printStackTrace();
        }

        test.log(Status.FAIL, result.getThrowable());
        if (ss != null) {
            test.addScreenCaptureFromBase64String(ss, "Failure Screenshot");
        }
    }

    public void onTestSkipped(ITestResult result) {
        test.log(Status.SKIP, "Test skipped");
    }

    public void onFinish(ITestContext context) {
        extent.flush();   
    }
}
