package com.sr2.steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriverException;

public class SharedSteps extends CommonSteps{

	

	@After  
    public void clearDriver() {
        driver.close();
        driver=null;
    }
	
	
	@Before
	public void deleteCookies() { 
		try
		{
			driver.manage().deleteAllCookies();
		}
		catch(WebDriverException e)
		{
			System.out.println(e.getMessage());
		}
		
	}


}
