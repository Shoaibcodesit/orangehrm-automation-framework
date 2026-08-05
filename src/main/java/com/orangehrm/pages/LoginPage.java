package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.utilities.WaitUtils;

public class LoginPage {
	
	//WebDriver instance
	private WebDriver driver;
	
	//Locators
	private By username = By.name("username");
	private By password = By.name("password");
	private By loginButton = By.xpath("//button[normalize-space()='Login']");
	
	//Constructor
	public LoginPage(WebDriver driver) {
		this.driver= driver;
	}
	
	//Enter userName
	public void enterUsername(String username) {
		WaitUtils.waitForVisibility(driver, this.username).sendKeys(username);
	}
	
	//Enter password
	public void enterPassword(String password) {
		WaitUtils.waitForVisibility(driver, this.password).sendKeys(password);
	}
	
	//Enter Login button
	public void clickLogin() {
		WaitUtils.waitForVisibility(driver, this.loginButton).click();
	}
	
	//Complete Login Action
	public DashboardPage login(String username , String password) {
		enterUsername(username);
		enterPassword(password);
		clickLogin();
		
		return new DashboardPage(driver);
	}

}
