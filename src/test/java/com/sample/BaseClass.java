package com.sample;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {

	public static WebDriver driver;

	// 1
	public static void getDriver() {
		driver = new ChromeDriver();
	}

	// 2
	public static void enterApplnUrl(String url) {
		driver.get(url);
	}

	// 3
	public static  void maximizeWindow() {
		driver.manage().window().maximize();
	}

	// 4
	public static void elementSendKeys(WebElement element, String data) {
		element.sendKeys(data);
	}

	// 5
	public static void elementSendKeysJs(WebElement element, String data) {

		JavascriptExecutor executor = (JavascriptExecutor) driver;
		executor.executeScript("arguements[0].setAttribute('value','" + data + "')", element);
	}

	// 6
	public static void elementclick(WebElement element) {
		element.click();
	}

	// 7
	public static String getWindowTitle() {
		String title = driver.getTitle();
		return title;
	}

	// 8
	public static  WebElement findElementById(String attributeValue) {
		WebElement element = driver.findElement(By.id(attributeValue));
		return element;
	}

	// 9
	public static WebElement findElementByName(String attributeValue) {
		WebElement element = driver.findElement(By.name(attributeValue));
		return element;
	}

	// 10
	public WebElement findElementByClassName(String attributeValue) {
		WebElement element = driver.findElement(By.className(attributeValue));
		return element;
	}

	// 11
	public WebElement findElementByXpath(String attributeValue) {
		WebElement element = driver.findElement(By.xpath(attributeValue));
		return element;
	}

	// 12
	public WebElement findElementByCssSelector(String attributeValue) {
		WebElement element = driver.findElement(By.cssSelector(attributeValue));
		return element;
	}

	// 13
	public WebElement findElementBylinkText(String attributeValue) {
		WebElement element = driver.findElement(By.linkText(attributeValue));
		return element;
	}

	// 14
	public WebElement findElementByPartialLinkText(String attributeValue) {
		WebElement element = driver.findElement(By.partialLinkText(attributeValue));
		return element;
	}

	// 15
	public WebElement findElementByTagName(String attributeValue) {
		WebElement element = driver.findElement(By.tagName(attributeValue));
		return element;
	}

}
