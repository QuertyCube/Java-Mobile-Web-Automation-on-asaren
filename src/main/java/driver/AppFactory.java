package driver;

import base.AppData;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.SkipException;

import java.net.MalformedURLException;
import java.net.URL;

public class AppFactory {
    static AppiumDriver driver;

    private static void android_launchApp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("emulator-5554")
                .setPlatformVersion("14.0")
                .withBrowserName("Chrome"); // gunakan Chrome
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);
        driver.get("https://asaren-qa.web.app"); // buka alamat web

        AppDriver.setDriver(driver);
        System.out.println("Android ChromeDriver is set and navigated to asaren-qa.web.app");
    }

    public static void launchApp() throws MalformedURLException {
        System.out.println("entering into launchapp");
        if (AppData.platform.contains("android")) {
            android_launchApp();
            System.out.println("Android Chrome launched...");
        } else {
            throw new SkipException("Enter valid platform value, android");
        }
    }
}