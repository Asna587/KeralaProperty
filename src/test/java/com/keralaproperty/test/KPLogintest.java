package com.keralaproperty.test;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.keralaproperty.base.Baseclass;

public class KPLogintest extends Baseclass {
	
	@Test
	public void logintest() throws Exception
	{
		lo.setValues("asnatp93@gmail.com", "SG9@vCBGE5caRrh");
		lo.loginClick();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.urlToBe("https://keralaproperty.in/member/myhome/"));
		
	}
	@Test
	public void titleVerification()
	{
		String actualtitle=driver.getTitle();
		String exptitle="Kerala Real Estate Website | Kerala Property";
		Assert.assertEquals(actualtitle, exptitle,"Title mismatched");
		System.out.println("end");
	}

	


}
