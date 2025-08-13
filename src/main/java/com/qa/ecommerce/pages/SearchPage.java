package com.qa.ecommerce.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.qa.ecommerces.utility.ElementUtility;

public class SearchPage {

	private WebDriver driver;
	private ElementUtility elutil;

	SearchPage(WebDriver driver) {
		this.driver = driver;
		elutil = new ElementUtility(driver);
	}

	private By searchBox = By.xpath("(//div[@class='py-2 border-bottom ml-3']//input[@type='text'])[1]");
	private By productList = By.xpath("//div[@class=\"card\"]//h5");

	public String pageTitle() {
		return driver.getTitle();
	}

	public void serachProduct(String productName) {
		
		elutil.doSendKeysWithWait(searchBox, 3000, productName);
		
		

	}

}