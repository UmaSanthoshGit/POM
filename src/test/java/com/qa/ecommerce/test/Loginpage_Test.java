package com.qa.ecommerce.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.ecommerces.utility.Constants;



public class Loginpage_Test  extends Base_Test{
	
	@Test
	public void pageTitleTest() {
	String title=	lp.getLoginpageTitle();
	Assert.assertEquals(title , "title");	
	}
	
	
	@Test
	public void pageurlTest() {
		
		
	String url=	lp.getPageUrl();
	Assert.assertEquals(url , Constants.LOGIN_PAGE_URL);	
	}
	
	
	
}
