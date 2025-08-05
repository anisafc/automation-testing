package base;

import io.qameta.allure.Allure;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utilities.Screenshot;

public class TestListener implements ITestListener {
    Screenshot ss = new Screenshot();

    @Override
    public void  onTestStart(ITestResult result){
        Allure.step("Starting test" + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        Allure.step("Test Passed" + result.getName());

        /*Screenshot Methods*/
        try {
            String ssName = result.getMethod().getMethodName();
            ss.takeScreenshot(ssName);
            ss.attachScreenshotPNG(ssName);
        } catch (Exception e) {
            System.err.println("Error taking screenshot on test success: " + e.getMessage());
            e.printStackTrace();
        }

    }

    @Override
    public void onTestFailure(ITestResult result){
        Allure.step("Test Failed" + result.getName() );
    }

    @Override
    public void onFinish(ITestContext context){
        Allure.step("Finishing Test Suites" + context.getName());
    }
}
