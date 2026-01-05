package com.sr2.test.driver.manager;
import com.sr2.test.configutils.ConfigUtils;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.net.MalformedURLException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;


public class WebDriverManager {

	public static WebDriver getDriverDynamic() throws MalformedURLException {
		String defaultBrowser = ConfigUtils.getASpecificProperty("browser");
		WebDriver driver;
		switch (defaultBrowser.toLowerCase()) {
			case "chrome":
				driver = getChromeDriver();
				break;
			default:
				throw new IllegalArgumentException("Unsupported browser: " + defaultBrowser);
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		return driver;
	}

	public static WebDriver getChromeDriver() {
				ChromeOptions options = new ChromeOptions();
				Map<String, Object> prefs = new HashMap<>();
				prefs.put("credentials_enable_service", false);
				prefs.put("profile.password_manager_enabled", false);
				prefs.put("profile.password_manager_leak_detection", false);
				options.setExperimentalOption("prefs", prefs);
			options.addArguments(
				"--disable-notifications",
				"--disable-infobars",
				"--disable-save-password-bubble"
			);
		io.github.bonigarcia.wdm.WebDriverManager.chromedriver().setup();
//		WebDriverManager.chromedriver().setup();
        return new ChromeDriver(options);
	}
}
