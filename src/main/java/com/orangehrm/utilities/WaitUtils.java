package com.orangehrm.utilities;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {
	
	// Explicit wait timeout (in seconds) loaded from config.properties
	private static final int EXPLICIT_WAIT = Integer.parseInt(ConfigReader.getProperty("explicitWait")
			);
	
	/**
	 * Creates and returns a WebDriverWait instance using the timeout
	 * configured in config.properties.
	 *
	 * @param driver WebDriver instance
	 * @return WebDriverWait object
	 */
	private static WebDriverWait getWait(WebDriver driver) {
		
		return new WebDriverWait(driver, 
				Duration.ofSeconds(EXPLICIT_WAIT)
				);	
	}
	
	/**
     * Waits until the element is visible on the page.
     *
     * @param driver WebDriver instance
     * @param locator Element locator
     * @return Visible WebElement
     */
	public static WebElement waitForVisibility(WebDriver driver, By locator) {
		return getWait(driver).until(ExpectedConditions.visibilityOfElementLocated(locator)
				);
	}
	
	/**
     * Waits until the element is clickable.
     *
     * @param driver WebDriver instance
     * @param locator Element locator
     * @return Clickable WebElement
     */
	public static WebElement waitForClickable(WebDriver driver, By locator) {
		return getWait(driver).until(ExpectedConditions.elementToBeClickable(locator)
				);
	}
	
	/**
     * Waits until the element becomes invisible.
     *
     * @param driver WebDriver instance
     * @param locator Element locator
     * @return true if element becomes invisible, otherwise false
     */
	public static boolean waitForInvisibility(WebDriver driver, By locator) {
		return getWait(driver).until(ExpectedConditions.invisibilityOfElementLocated(locator)
				);
	}
	
	/**
     * Waits until the page title contains the expected text.
     *
     * @param driver WebDriver instance
     * @param title Expected page title
     * @return true if title is matched, otherwise false
     */
	public static boolean waitForTitle(WebDriver driver, String title) {
		return getWait(driver).until(ExpectedConditions.titleContains(title)
				);
	}
	
	/**
     * Waits until the current URL contains the expected value.
     *
     * @param driver WebDriver instance
     * @param url Expected URL
     * @return true if URL is matched, otherwise false
     */
    public static boolean waitForUrl(WebDriver driver, String url) {

        return getWait(driver).until(
                ExpectedConditions.urlContains(url)
        );
    }
	
	
	

}
