package com.shopping.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Logout 
{
WebDriver ldriver;
	
	public Logout(WebDriver rdriver) {
		ldriver=rdriver;
	}
	By logout=By.xpath("//a[text()='Log ou']");
	
	public void clickLogout() {
		ldriver.findElement(logout).click();
	}
}
