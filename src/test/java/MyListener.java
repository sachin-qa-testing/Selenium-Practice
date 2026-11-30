import org.testng.ITestListener;
import org.testng.ITestResult;

import base.BaseTest;

public class MyListener implements ITestListener {

    public void onTestStart(ITestResult result) {
        System.out.println("Test Started: " + result.getName());
    }

    public void onTestSuccess(ITestResult result) {
        System.out.println("Test Passed: " + result.getName());
    }

    public void onTestFailure(ITestResult result) {

    System.out.println("Test Failed: " + result.getName());

    Object testClass = result.getInstance();

    BaseTest baseTest = (BaseTest) testClass;

    try {
        baseTest.takeScreenshot(result.getName());
    }
    catch (Exception e) {
        e.printStackTrace();
    }
}
    }
