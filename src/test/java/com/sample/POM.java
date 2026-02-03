package com.sample;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

public class POM extends BaseClass{
	
	
	public POM() {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id="email")
	private WebElement email;
	
	@FindBys({@FindBy(id="pass"),@FindBy(xpath="//input[@id='pass']")})
	private WebElement password;//AND
	
	@FindAll({@FindBy(name="login"),@FindBy(xpath="//button[text()='Log in']")})
	private WebElement login;//OR
	
	
	public WebElement getEmail() {
		return email;
	}
	public WebElement getPassword() {
		return password;
	}
	public WebElement getLogin() {
		return login;
	}
	
	
}
