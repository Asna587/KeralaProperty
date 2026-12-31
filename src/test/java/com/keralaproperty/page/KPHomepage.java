package com.keralaproperty.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class KPHomepage {
	
	WebDriver driver;
	By myproperty=By.xpath("/html/body/div[3]/div/div/div[2]/div/div[1]/h2");

	
	public KPHomepage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public String mypropertyValidation()
	{
		return driver.findElement(myproperty).getText();
	}
	
	public String titleVerification()
	{
		return driver.getTitle();
	}
	

}
