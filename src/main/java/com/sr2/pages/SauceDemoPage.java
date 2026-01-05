package com.sr2.pages;

import com.sr2.test.configutils.ConfigUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.pagefactory.ElementLocatorFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class SauceDemoPage {

	private WebDriver driver;

	@FindBy(css = "#user-name")
	private WebElement userName;

	@FindBy(css = "#password")
	private WebElement password;

	@FindBy(css = "#login-button")
	private WebElement loginButton;

	@FindBy(xpath = "//div/span[text()='Products']")
	private WebElement productLabel;

	@FindBy(css = "#inventory_container>div.inventory_list>div.inventory_item")
	private List<WebElement> inventoryItemList;

	@FindBy(css = "#shopping_cart_container>a>span.shopping_cart_badge")
	private WebElement itemAddedToShoppingCart;

	@FindBy(css = "div.item_pricebar>button.btn.btn_secondary.btn_small.cart_button")
	private WebElement removeBtn;

	@FindBy(css = "#contents_wrapper>div#header_container div.header_secondary_container>span")
	private WebElement subHeader;


	public SauceDemoPage(WebDriver driver) {
		ElementLocatorFactory finder = new AjaxElementLocatorFactory(driver, 30);
		PageFactory.initElements(finder, this);
		this.driver = driver;
	}


	public void waitForElementVisible(String elementLocator, int timeSecs) {
		WebElement element = new WebDriverWait(driver, Duration.ofSeconds(timeSecs))
				.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(elementLocator)));
	}


	public void gotoSauceLabsHomePage() {
		driver.get(ConfigUtils.getWebEndPoint());
	}


    public void enterUserName(String userNameText){
        userName.sendKeys(userNameText);

	}

    public void enterPassword(String passwordText){
        password.sendKeys(passwordText);
    }

    public void clickLoginBtn(){
        loginButton.click();
    }

    public boolean isProductLabelDisplayed(){
		return productLabel.isDisplayed();
	}

	public void getListofProductItemsAndAddToBasket() throws InterruptedException {
		String priceVal;
		String actPriceVal;
		boolean highestPrice = false;

		ArrayList<Float> priceList = new ArrayList<Float>();
		for(int i=1; i<=inventoryItemList.size(); i++){
			priceVal = driver.findElement(By.cssSelector("#inventory_container>div.inventory_list>div.inventory_item:nth-child("+i+")>div>div.pricebar>div.inventory_item_price")).getText();
			priceVal = priceVal.replace("$","");
			float price = Float.parseFloat(priceVal);
			priceList.add(price);
		}

		Collections.sort(priceList);
		int k = priceList.size()-1;

		for(int j=1;j<=priceList.size(); j++){
			WebElement addToCartElement = driver.findElement(By.cssSelector("#inventory_container>div.inventory_list>div.inventory_item:nth-child("+j+")>div>div.pricebar>button.btn_primary.btn_inventory"));
			actPriceVal = driver.findElement(By.cssSelector("#inventory_container>div.inventory_list>div.inventory_item:nth-child("+j+")>div>div.pricebar>div.inventory_item_price")).getText();
			actPriceVal = actPriceVal.replace("$","");
			float actPrice = Float.parseFloat(actPriceVal);
			// highest item
			if(actPrice==priceList.get(k)){
				System.out.println("highest" + priceList.get(k));
				addToCartElement.click();

				if (itemAddedToCart()>0){
					highestPrice=true;
				}
			}

			//click on the cart for added products added
			if(highestPrice){
				itemAddedToShoppingCart.click();
				break;
			}
		}
	};


	public int itemAddedToCart(){
		String itemAdded = itemAddedToShoppingCart.getText();
		int noOfitemsAdded = Integer.parseInt(itemAdded);
		return noOfitemsAdded;
	};

	public void clickRemoveButton(){
		removeBtn.click();
	};


	public String headerInformaiton(){
		return subHeader.getText();
	};

}