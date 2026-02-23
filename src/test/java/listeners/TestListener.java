package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ScreenshotUtil;
import base.BaseTest;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        ScreenshotUtil.captureScreenshot(BaseTest.driver, result.getName() + "_FAIL");
        System.out.println("Screenshot captured for FAILED test");
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        ScreenshotUtil.captureScreenshot(BaseTest.driver, result.getName() + "_PASS");
        System.out.println("Screenshot captured for PASSED test");
    }
}