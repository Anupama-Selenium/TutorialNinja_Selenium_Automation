//package utils;
//
//import java.io.IOException;
//import org.testng.ITestContext;
//import org.testng.ITestListener;
//import org.testng.ITestResult;
//import com.aventstack.extentreports.ExtentReports;
//import com.aventstack.extentreports.ExtentTest;
//import com.aventstack.extentreports.Status;
//import base.BaseTest;
//
//public class SuiteListener extends BaseTest implements ITestListener {
//	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
//	private static ExtentReports extent;
//
//	@Override
//	public void onStart(ITestContext context) {
//		this.extent = BaseTest.extent;
//	}
//
//	@Override
//	public void onTestStart(ITestResult result) {
//		ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
//		test.set(extentTest);
//
//	}
//
//	@Override
//	public void onTestSuccess(ITestResult result) {
//		test.get().log(Status.PASS, "Test Passed");
//	}
//
//	@Override
//	public void onTestFailure(ITestResult result) {
//		ExtentTest test =BaseTest.getLogger();
//		if(test!=null)
//		{
//		test.fail(result.getThrowable());
//		try {
//			String filePath = getScreenshot(result.getMethod().getMethodName(), BaseTest.getDriver());
//			if (filePath != null) {
//				test.addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
//			}
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		}
//	}
//
//	@Override
//	public void onTestSkipped(ITestResult result) {
//
//		test.get().log(Status.SKIP, "Test Skipped");
//
//	}
//
//	@Override
//	public void onFinish(ITestContext context) {
//		if (extent != null) {
//			extent.flush();
//		}
//
//	}
//
//}
