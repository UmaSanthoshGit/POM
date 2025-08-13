package com.qa.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.ecommerces.utility.ElementUtility;

public class LoginPage {

	// 1. Declare Private WebDriver

	private WebDriver driver;
	private ElementUtility eutil;

	// 2.Initialize constructor

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		eutil= new ElementUtility(driver);

	}
	// 3. Private by locator

	By email = By.xpath("//input[@type='email']");
	By pswd = By.id("userPassword");
	By loginBtn = By.id("login");

	// 4. Page Actions

	public String getLoginpageTitle() {
		return eutil.getTitle();
	}

	public String getPageUrl() {
		return driver.getCurrentUrl();
	}

	public boolean isLoginBtnisDisplayed() {
		return eutil.doIsDispalyed(loginBtn);

	}

	public SearchPage doLogin(String un, String psd) {
		eutil.doSendKeys(email, un);
		eutil.doSendKeys(pswd, psd);
		eutil.doClick(loginBtn);
		return new SearchPage(driver);
		
	}

}
