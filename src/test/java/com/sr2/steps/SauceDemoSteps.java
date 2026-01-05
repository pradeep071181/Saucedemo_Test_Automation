package com.sr2.steps;

import com.sr2.pages.SauceDemoPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class SauceDemoSteps extends CommonSteps {

	public SauceDemoPage sauceDemoPage;
	
	public SauceDemoSteps(){
		sauceDemoPage = new SauceDemoPage(driver);
	}

	@Given("^I login to Sauce labs home page with \"([^\"]*)\" and \"([^\"]*)\"$")
	public void iLoginToSauceLabsHomePageWithAnd(String userNameVal, String passwordVal) throws Throwable {
		sauceDemoPage.gotoSauceLabsHomePage();
		sauceDemoPage.enterUserName(userNameVal);
		sauceDemoPage.enterPassword(passwordVal);
		sauceDemoPage.clickLoginBtn();
	}

	@Then("^I select highest price product and add to the basket$")
	public void iSelectHighestPriceProductAndAddToTheBasket() throws Throwable {
		sauceDemoPage.getListofProductItemsAndAddToBasket();
	}

	@And("^I click on remove button in \"([^\"]*)\" page$")
	public void iClickOnRemoveButtonInPage(String yourCart) throws Throwable {
		if(sauceDemoPage.headerInformaiton().equalsIgnoreCase(yourCart)){
			sauceDemoPage.clickRemoveButton();
		}
	}



}
