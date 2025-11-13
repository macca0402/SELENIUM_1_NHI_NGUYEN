package utilities;

import com.aventstack.extentreports.Status;
import org.example.utilities.LogUtils;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utilities.extendReport.ExtentReport;
import utilities.extendReport.ExtentTestManager;

public class AppListener implements ITestListener {
    @Override
    public void onStart(ITestContext context) {
        ExtentReport.createExtentReport();
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTestManager.startTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTestManager.getTest().log(Status.PASS, "Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        LogUtils.error(result.getThrowable());
        String imagePath = Helpers.TakeScreenshot(result);

        ExtentTestManager.getTest().addScreenCaptureFromBase64String("data:image/png;base64," + imagePath);
        ExtentTestManager.getTest().log(Status.FAIL, result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        LogUtils.error(result.getThrowable());
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentReport.flushExtent();
    }
}
