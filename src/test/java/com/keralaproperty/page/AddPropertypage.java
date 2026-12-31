package com.keralaproperty.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class AddPropertypage {
	
WebDriver driver;
	
	By homeaddproperty=By.xpath("/html/body/div[3]/div/div/div[1]/div/ul/li[3]/a");
	
	By propertyfor=By.xpath("//*[@id=\"proptype\"]");
	By ListingPlan=By.xpath("//*[@id=\"listtype\"]");
	By PropertyLabel =By.xpath("//*[@id=\"proplabel\"]");
	By Category=By.xpath("//*[@id=\"propcategory\"]");
	By ExpectedPrice=By.xpath("//*[@id=\"propcost\"]");
	By NoofBeds=By.xpath("//*[@id=\"propbeds\"]");
	By NoofBaths=By.xpath("//*[@id=\"propbaths\"]");
	By District=By.xpath("//*[@id=\"district\"]");
	By Location=By.xpath("//select[@id='proplocation']");
	By Address=By.xpath("//*[@id=\"propaddress\"]");
	By Advertisement=By.xpath("//*[@id=\"introlabel\"]");
	//By Summary= 
	//By Submit=By.xpath("//*[@id=\"sub_frmproperty\"]");
	public AddPropertypage(WebDriver driver)
	{
		this.driver=driver;
		
	}
	
	 public void selectPropertyFor(String type)
	    {
	        Select s = new Select(driver.findElement(propertyfor));
	        s.selectByVisibleText(type);
	    }
	 public void selectListingplan(String list)
	    {
	        Select s = new Select(driver.findElement(ListingPlan));
	        s.selectByVisibleText(list);
	    }
	 public void enterPropertyLabel(String label)
	    {
	        driver.findElement(PropertyLabel).sendKeys(label);
	    }
	 
	 
	 public void selectCategory(String cat)
	    {
	        Select s = new Select(driver.findElement(Category));
	        s.selectByVisibleText(cat);
	    }
	 public void enterExpectedprice(String amount)
	    {
	        driver.findElement(ExpectedPrice).sendKeys(amount);
	    }
	 

	    public void selectDistrict(String dist)
	    {
	        Select s = new Select(driver.findElement(District));
	        s.selectByVisibleText(dist);
	    }
	    public void selectLocation(String loc)
	    {
	        Select s = new Select(driver.findElement(Location));
	        s.selectByVisibleText(loc);
	    }

	    public void enterAddress(String adr)
	    {
	        driver.findElement(Address).sendKeys(adr);
	    }

	    public void enterNoOfBeds(String rooms)
	    {
	        driver.findElement(NoofBeds).sendKeys(rooms);
	    }

	    public void enterNoOfBaths(String rooms)
	    {
	        driver.findElement(NoofBaths).sendKeys(rooms);
	    }
	    public void enterTitleforadverticement(String title)
	    {
	        driver.findElement(Advertisement).sendKeys(title);
	    }
	   
	   // public void entersummary(String sum)
	    //{
	    //    driver.findElement(Summary).sendKeys(sum);
	   // }
	    
	    //public void clickSubmit()
	   // {
	    //    driver.findElement(Submit).click();
	   //}
	public void addpropertyClick()
	{
		driver.findElement(homeaddproperty).click();
	}
}

	



