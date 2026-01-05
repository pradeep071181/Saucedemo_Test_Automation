package com.sr2.steps;

import com.sr2.test.driver.manager.WebDriverManager;

import org.openqa.selenium.WebDriver;

public class CommonSteps {

	public static WebDriver driver;
	public CommonSteps() {
		if (driver == null) {
			try {
				driver = WebDriverManager.getDriverDynamic();
			} catch (Exception e) {
				System.out.println(e.getMessage());
			}
		}
	}

}