package com.sample;


import org.openqa.selenium.WebElement;


public class Sample extends BaseClass{//runner class
	public static void main(String[] args) {
		getDriver();
		enterApplnUrl("https://www.facebook.com/");
		maximizeWindow();
		POM p=new POM();
		WebElement email = p.getEmail();
		elementSendKeys(email, "ajicha@gmail.com");
		driver.navigate().refresh();
		elementSendKeys(email, "kala@gmail.com");
		
	}

}
