package com.orangehrm.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseTest;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utilities.ConfigReader;

public class LoginTest extends BaseTest{
	
	@Test
	public void verifySuccessfullLogin() {
		
		LoginPage loginPage = new LoginPage(driver);
		
		String username = ConfigReader.getProperty("username");
		String password = ConfigReader.getProperty("password");

		
		DashboardPage dashboardPage = loginPage.login(username, password);			
		
		Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard is not displayed after successfull login ");

	}
	
	

}
