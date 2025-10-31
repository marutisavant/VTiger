package genericUtility;

import java.io.IOException;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListenersImplementaion implements ITestListener {
	ExtentReports reports;
	ExtentTest test;
	JavaUtility jUtil = new JavaUtility();
	String stamp = jUtil.getCalendarDetails("dd-MM-YYYY hh-mm-ss");

	@Override
	public void onTestStart(ITestResult result) { 
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName + " on test start executed");
		Reporter.log(methodName + " on test start executed");

		// creating a field in the extent report with the text method name
		test = reports.createTest(methodName);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName + " on test success executed");
		Reporter.log(methodName + " on test success executed");

		// logging test method status in Extent Report when passed
		test.log(Status.PASS, methodName + " Successfull executed");

	}

	@Override
	public void onTestFailure(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName + " on test failure executed");
		Reporter.log(methodName + " on test failure executed");
		SeleniumUtility sUtil = new SeleniumUtility();

		// logging test method status in Extent Report when failed
		test.log(Status.FAIL, methodName + " Failed");
		test.log(Status.INFO, result.getThrowable());

		// Capturing Screenshot
		String screenShotName = methodName + "-" + stamp;
		try {
			String screenshotPath = sUtil.captureWebpageScreenshot(BaseClass.sDriver, screenShotName);
			test.addScreenCaptureFromPath(screenshotPath);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName + " on test skipped executed");
		Reporter.log(methodName + " on test skipped executed");

		// logging test method status in Extent Report when skipped
		test.log(Status.SKIP, methodName + " Skipped");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("on start executed");

		// Configuration of Extent Reports
		ExtentSparkReporter reporter = new ExtentSparkReporter(".\\Extent Report\\report-" + stamp + ".html");
		reporter.config().setDocumentTitle("Testing Reports");
		reporter.config().setReportName("VTiger Report");
		reporter.config().setTheme(Theme.STANDARD);

		// Generate an empty report
		reports = new ExtentReports();
		reports.attachReporter(reporter);
		reports.setSystemInfo("Base URL", "https://localhost:8888/");
		reports.setSystemInfo("Base Browser", "Chrome");
		reports.setSystemInfo("Base Platform", "Windows");
		reports.setSystemInfo("Test Engineer", "Maruti R S");

	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("on finish executed");

		// Flush out the reports
		reports.flush();
	}

}
