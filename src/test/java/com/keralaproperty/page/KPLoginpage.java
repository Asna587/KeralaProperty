package com.keralaproperty.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class KPLoginpage {
	
WebDriver driver;
	
	By loginusername=By.xpath("//*[@id=\"ulogin\"]");
			
	By loginpassword=By.xpath("//*[@id=\"upass\"]");
	
	By loginbutton=By.xpath("//*[@id=\"sub_logbtn\"]");
	
	public KPLoginpage(WebDriver driver)
	{
		this.driver=driver;
		
	}
	
	public void setValues(String username,String pswd)
	{
		driver.findElement(loginusername).sendKeys(username);
		driver.findElement(loginpassword).sendKeys(pswd);
	}
	public void loginClick()
	{
		driver.findElement(loginbutton).click();
	}
}


