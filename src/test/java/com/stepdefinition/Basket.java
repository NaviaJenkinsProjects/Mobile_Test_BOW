package com.stepdefinition;

import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.baseclass.BaseClass;

import io.cucumber.java.en.When;

public class Basket extends BaseClass{
	
	
	@When("User Click The Basket Options")
	public void user_click_the_basket_options() throws InterruptedException {
	    
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		WebElement basket = driver.findElementByXPath("//android.widget.TextView[contains(@text,'Basket')]");
		basket.click();

		Thread.sleep(1000);
		
	}

	@When("User Create The {string} Basket")
	public void user_create_the_basket(String string) throws InterruptedException {
	    
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		
		WebElement create = driver.findElementByXPath("//android.widget.Button[contains(@text,'Add Basket')]");
		create.click();
		Thread.sleep(1000);
		
		String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("ddMMyyyy_HHmmss"));
		
		WebElement name = driver.findElementByXPath("//android.widget.EditText[@resource-id='t_b_name_add']");
		name.click();
		Thread.sleep(1000);
		name.sendKeys(string+" - "+timestamp);
		
		WebElement bsket = driver.findElementByXPath("//android.widget.Button[@resource-id='add_b_name']");
		bsket.click();
		Thread.sleep(1000);
		
		WebElement close = driver.findElementByXPath("//android.widget.TextView[@text='x']");
		close.click();
		Thread.sleep(1000);
		
		WebElement close1 = driver.findElementByXPath("//android.widget.Image[@text='back']");
		close1.click();
		Thread.sleep(1000);
		
		WebElement watchList = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'WATCHLIST')]");
		watchList.click();
		Thread.sleep(1000);
		
		
	}
	
	@When("User Click The {string} Basket and Order Placing")
	public void user_click_the_basket_and_order_placing(String string) throws InterruptedException {
	    
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		
		swipeUntilVisible(By.xpath("//android.widget.TextView[contains(@text,'"+string+"')]//following-sibling::android.widget.Button[@text='Place Order']"),2);
		
		Thread.sleep(1000);
		
		WebElement bsket = driver.findElementByXPath("//android.widget.TextView[contains(@text,'"+string+"')]//following-sibling::android.widget.Button[@text='Place Order']");
		bsket.click();
		Thread.sleep(1000);
		
		
		WebElement place = driver.findElementByXPath("//android.widget.Button[@resource-id='basket-placed']");
		place.click();
		Thread.sleep(1000);
		
		WebElement yes = driver.findElementByXPath("//android.widget.Button[@resource-id='proceed_basket']");
		yes.click();
		Thread.sleep(1000);
		
		WebElement close = driver.findElementByXPath("//android.widget.Button[@resource-id='pop-don']");
		close.click();
		Thread.sleep(1000);
		
		WebElement watchList = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'WATCHLIST')]");
		watchList.click();
		Thread.sleep(1000);
		
	}

}
