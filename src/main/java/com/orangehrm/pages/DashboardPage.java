package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.utilities.WaitUtils;

public class DashboardPage {
	
	private WebDriver driver;
	
	private By dashboardHeading = By.xpath("//div[@class='oxd-topbar-header']");
	
	public DashboardPage(WebDriver driver) {
		this.driver = driver;
		}
	
	public boolean isDashboardDisplayed() {
	    System.out.println("Dashboard verification");

		return WaitUtils
				.waitForVisibility(driver, dashboardHeading)
				.isDisplayed();
	}

}
