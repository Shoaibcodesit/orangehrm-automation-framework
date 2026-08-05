package com.orangehrm.base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.orangehrm.driver.DriverFactory;
import com.orangehrm.enums.BrowserType;
import com.orangehrm.utilities.ConfigReader;


public class BaseTest{
	
		protected WebDriver driver;
		
		 private static final Logger logger = LogManager.getLogger(BaseTest.class);
	
		
		@BeforeMethod
		
		public void setUp() {
			

			//Read Browser from config.properties
			String browser = ConfigReader.getProperty("browser");
			logger.info("Browser fetched from config: {}", browser);
			
			//Convert String to BrowserType enum
			BrowserType browserType = BrowserType.valueOf(browser);
			
			//Initialize WebDriver
			logger.info("Initializing {} driver...", browserType);
			DriverFactory.initializeDriver(browserType);
			logger.info("{} driver initialized successfully.", browserType);
			
			//Get WebDriver Instance
			driver = DriverFactory.getDriver();
			
			//Read Application Url
			String url = ConfigReader.getProperty("url");
			logger.info("Application URL fetched: {}", url);
			
			//Launch Application
			driver.get(url);
			logger.info("Navigated to application URL: {}", url);
			
			//Maximize Browser
			driver.manage().window().maximize();
			logger.info("Browser window maximized.");

		}
		
		@AfterMethod
		
		public void tearDown() {
			
			if(DriverFactory.getDriver()!=null) {
				
				logger.info("Closing browser...");

				DriverFactory.getDriver().quit();
				
				logger.info("Browser closed successfully.");
			}
		}

}
