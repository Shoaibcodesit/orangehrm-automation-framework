package com.orangehrm.driver;

import com.orangehrm.enums.BrowserType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;


public class DriverFactory {
	
	private static WebDriver driver;
	public static WebDriver initializeDriver(BrowserType browser) {
		
		switch (browser){
			
			case CHROME :
				WebDriverManager.chromedriver().setup();
				driver = new ChromeDriver();
				break;
				
			default:
				throw new IllegalArgumentException("Unsupported browser:" + browser);
		}
		
		return driver;
				
	}
	
	public static WebDriver getDriver() {
		return driver;
	}

}
