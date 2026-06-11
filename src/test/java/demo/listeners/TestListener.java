package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.ITestContext;

import utils.ScreenshotUtils;
import utils.DriverManager;
public class TestListener implements ITestListener{
    @Override
    public void onTestSuccess(ITestResult result){
        ScreenshotUtils.takeScreenshot(DriverManager.getDriver(), "onTestSuccess", result.getName());
        System.out.println(result.getName() +":" + " " + "Passed");
    }
    @Override
    public void onTestFailure(ITestResult result){
        ScreenshotUtils.takeScreenshot(DriverManager.getDriver(), "onTestFailure", result.getName());
        System.out.println(result.getName() +":" + " " + "Failed");
    }
    @Override
    public void onTestStart(ITestResult result){
        System.out.println(result.getName());
    }
    @Override
    public void onTestSkipped(ITestResult result){
        System.out.println(result.getName() + ":" + " " + "Skipped");
    }
    @Override
    public void onStart(ITestContext context){

    }
    @Override
    public void onFinish(ITestContext context){

    }
    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result){

    }
}