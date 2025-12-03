package com.tutorialsninja.customlisteners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.tutorialsninja.utilities.Utility;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class CustomListeners implements ITestListener {

    public ExtentSparkReporter reporter;
    public ExtentReports reports;
    public static ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {
        test = reports.createTest(result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.log(Status.PASS, "TEST CASE PASSES IS " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.log(Status.FAIL, "TEST CASE FAILED IS " + result.getName());
        test.log(Status.FAIL, "TEST CASE FAILED IS " + result.getThrowable());
        String screenShotPath = Utility.takeScreenShot(result.getName());
        test.addScreenCaptureFromPath(screenShotPath);

    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.log(Status.SKIP, "TEST CASE SKIPPED IS " + result.getName());

    }

    @Override
    public void onStart(ITestContext context) {
        reporter = new ExtentSparkReporter(System.getProperty("user.dir") + "/test-output/extent.html"); //It will set report location
        reporter.config().setDocumentTitle("Automation Report"); // It will set Report title
        reporter.config().setReportName("TutorialNinja"); ///IT will set report name
        reporter.config().setTheme(Theme.DARK); //It is set the dark theme of report
        reports = new ExtentReports();
        reports.attachReporter(reporter);

        reports.setSystemInfo("User Name", System.getProperty("user.name"));
        reports.setSystemInfo("Time zone", System.getProperty("user.timezone"));
        reports.setSystemInfo("Machine", "Windows 11" + " 64 bit");
        reports.setSystemInfo("Java Version", "17");

    }

    @Override
    public void onFinish(ITestContext context) {
        reports.flush();
    }
}

