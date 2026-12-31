package com.keralaproperty.test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.keralaproperty.base.Baseclass;

public class AddPropertytest extends Baseclass {
	
	@Test
	public void propertytest() throws Exception
	{
		edit.addpropertyClick();
		edit.selectPropertyFor("Rental");
		edit.selectListingplan("Featured Listing");
		edit.enterPropertyLabel("Label");
		edit.selectCategory("Rooms");
		edit.enterExpectedprice("120000");
		edit.enterNoOfBaths("3");
		edit.enterNoOfBeds("2");
		edit.selectDistrict("Malappuram");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("proplocation")));
        edit.selectLocation("Tirur");
		edit.enterAddress("Thayyil Parambil house tirur alinchuvadu");
		edit.enterTitleforadverticement("2 BHK Apartment for Rent in Tirur");
		//edit.entersummary("A beautiful and spacious 3 BHK house located in Malappuram. The house has 3 bedrooms, 2 bathrooms, a kitchen, a living room and car parking facility. Good residential area with easy access to schools, hospitals and shops.");
		//edit.clickSubmit();
	}
}
	

