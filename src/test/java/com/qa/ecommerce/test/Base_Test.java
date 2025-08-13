package com.qa.ecommerce.test;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.qa.ecommerce.pages.LoginPage;
import com.qa.ecommerce.pages.SearchPage;
import com.qa.ecommerces.Driverfactory.DriverFactory;
import com.qa.ecommerces.utility.ExcelUtility;

public class Base_Test {
	
	Properties prop;
	DriverFactory df;
	ExcelUtility excel;
	WebDriver driver;
	LoginPage lp;
	SearchPage sp;
	
	
	@BeforeTest
	
	public void setup() {
		
		df = new DriverFactory();
		prop = df.initProperties();
		driver = df.getBrowser(prop);
		lp = new LoginPage(driver);
		
	}
	
	@AfterTest
	public void tearDown() {
		//driver.quit();
	}

}
