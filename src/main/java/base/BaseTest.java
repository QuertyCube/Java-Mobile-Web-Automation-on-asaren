package base;

import driver.AppDriver;
import driver.AppFactory;
import io.appium.java_client.AppiumDriver;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.IOException;
import java.net.MalformedURLException;

public class BaseTest {
    static {
        AppData.platform = "android"; // Set platform early
    }

    @BeforeClass
    public void launchApp() throws MalformedURLException {
        System.out.println("before method");
        AppFactory.launchApp();
        // base.AppiumServer.start();
    }

    @AfterMethod
    public void closeApp(ITestResult result) throws IOException {
        if (result.getStatus() == ITestResult.FAILURE) {
            Util.getScreenshot(result.getTestName());
        }
        // AppDriver.getCurrentDriver().quit();
        // base.AppiumServer.stop();
    }

    @BeforeSuite
    public void serverStart() {
        System.out.println("before suite");
        if (AppData.isCloud.contains("false")) {
            base.AppiumServer.start();
        }
    }

    @AfterSuite
    public void clearCookiesAndData() {
        Object driver = AppDriver.getCurrentDriver();
        if (driver instanceof AppiumDriver) {
            AppiumDriver appiumDriver = (AppiumDriver) driver;
            try {
                // Hapus semua cookies
                appiumDriver.manage().deleteAllCookies();

                // Clear localStorage & sessionStorage
                JavascriptExecutor js = (JavascriptExecutor) appiumDriver;
                js.executeScript("window.localStorage.clear();");
                js.executeScript("window.sessionStorage.clear();");

                // Optionally, reload the page or go to base URL
                appiumDriver.navigate().refresh(); // or navigate().to("https://yourdomain.com");

            } catch (Exception e) {
                System.out.println("Failed to clear browser data: " + e.getMessage());
            }
        }
    }

    public void serverStop() {
        base.AppiumServer.stop();
    }
}
