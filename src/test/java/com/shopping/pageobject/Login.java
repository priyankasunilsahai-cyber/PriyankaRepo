package com.shopping.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Login 
{
WebDriver ldriver;
	
	public Login(WebDriver rdriver) {
		ldriver=rdriver;
	}
	//Locators....By.id...id,xpath-->return type By
	By username=By.id("username");
	By password=By.id("password");
	By submit=By.id("submit");
	//Action
	public void getUsername(String user) {
		ldriver.findElement(username).sendKeys(user);
	}
	public void getPassword(String pass) {
		ldriver.findElement(password).sendKeys(pass);
	}
	public void clickSubmit() {
		ldriver.findElement(submit).click();
	}
}
