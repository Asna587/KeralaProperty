package com.keralaproperty.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.keralaproperty.base.Baseclass;

public class KPHometest extends Baseclass {
	
	@Test
	public void textValidation()
	{
		String buttontext=home.mypropertyValidation();
		Assert.assertEquals(buttontext, "My Properties","Text mismatched");
		
	}
	@Test
	public void titleVerification()
	{
		String actualTitle=home.titleVerification();
		Assert.assertEquals(actualTitle, "Kerala Real Estate Website | Kerala Property");
	}
	

}


