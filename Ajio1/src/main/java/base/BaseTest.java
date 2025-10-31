package base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.remote.RemoteWebDriver;
import java.net.MalformedURLException;
import java.net.URL;

public class BaseTest {

    public AndroidDriver driver;

    public void setup() throws MalformedURLException {
        // Set capabilities
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setPlatformVersion("13");                  // Your device version
        options.setDeviceName("vivo Y51A");               // Your device name
        options.setAppPackage("com.ril.ajio");            // Ajio package
        options.setAppActivity("com.ril.ajio.AJIO");      // Ajio main activity
        options.setUdid("9648860045002UR");               // Device UDID
        options.setAutomationName("UiAutomator2");
        options.setNoReset(true);                         // Keep app data

        // Appium server URL (2.x, no /wd/hub)
        URL serverURL = new URL("http://127.0.0.1:4723");

        // Initialize driver
        driver = new AndroidDriver(serverURL, options);
    }

    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}


