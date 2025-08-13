package com.qa.ecommerce.test;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;



public class Searchpage_Test  extends Base_Test{
	
	@BeforeTest
	public void getSearchPagetest() {
		sp = lp.doLogin(prop.getProperty("username"), prop.getProperty("password"));
	}
	
	@Test(priority=1)
	public void searchPageTitle() {
		String title = sp.pageTitle();
		Assert.assertEquals(title, "Let's Shop");
		
	}
	
	@DataProvider
	public Object[][] productData() {
		return  new Object[][]  {{"ADIDAS"},{"ZARA"}};
	}
	@Test(priority=2)
	public void searchProduct() {
		sp.serachProduct("ADIDAS");
		
		
	}
	
	
	
}
