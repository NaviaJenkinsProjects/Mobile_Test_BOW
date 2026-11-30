package com.stepdefinition;

import java.awt.AWTException;
import java.awt.event.KeyEvent;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.baseclass.BaseClass;

import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.PressesKey;
import io.cucumber.java.en.When;

public class IPO_Page extends BaseClass {
	
	

	@When("User Click The First IPO")
	public void user_click_the_first_ipo() throws InterruptedException {
		Thread.sleep(1000);
		
		WebElement elementByXPath = driver.findElement(By.xpath("(//android.widget.Button[@text='Apply'])[1]"));
		elementByXPath.click();
		
		Thread.sleep(1000);
	}

	@When("User Enter The {string} UPI ID")
	public void user_enter_the_upi_id(String string) throws InterruptedException, AWTException {
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(7, TimeUnit.SECONDS);
		
		WebElement text = driver.findElementByXPath("//android.widget.TextView[contains(@text,'Min Qty(Lot Size)')]");
		

        String p = "\u001B[35m";     
		String text2 = text.getText();
		//System.out.println(p+text2);
		
//		 String text2 = text.getAttribute("contentDescription");
//		 System.out.println(text2);
		
		String numberOnly = text2.replaceAll("[^0-9]", "");
		Thread.sleep(1000);
		System.out.println(p+"Min Qty(Lot Size) : "+numberOnly);
		
		WebElement elementByXPath = driver.findElementByXPath("//android.widget.EditText[@resource-id='upiid']");
		elementByXPath.click();
		elementByXPath.sendKeys(string);
		
		Thread.sleep(1000);
		
		scrollDownOnce();
		WebElement element = driver.findElementByXPath("(//android.widget.TextView[@text='Quantity (LOTS) :'])[1]/parent::android.view.View");
		element.click();
		
		Thread.sleep(1000);
		
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("arguments[0].value='"+numberOnly+"';", element);
		
//		((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.DIGIT_1));
//		((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.DIGIT_2));
//		((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.DIGIT_3));

	

//		driver.pressKey(new KeyEvent(AndroidKey.A)); // types letter A
//		driver.pressKey(new KeyEvent(AndroidKey.B)); // types letter B
		
		
		Thread.sleep(1000);
		
		WebElement element1 = driver.findElementByXPath("(//android.widget.TextView[@text='Cut OFF'])[1]/parent::android.view.View");
		element1.click();
		Thread.sleep(1000);
		element1.click();
		
		Thread.sleep(1000);
		
		
	}

	@When("User Click The Submit button")
	public void user_click_the_submit_button() throws InterruptedException {
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(7, TimeUnit.SECONDS);
		
		swipeUntilVisible(By.xpath("//android.widget.Button[@text='SUBMIT']"), 2);
		
		Thread.sleep(1000);
		WebElement element1 = driver.findElementByXPath("//android.widget.CheckBox[@resource-id='terms']");
		element1.click();
		Thread.sleep(1000);
		
		WebElement element11 = driver.findElementByXPath("//android.widget.Button[@text='SUBMIT']");
		element11.click();
		
		Thread.sleep(1000);
	}


	@When("User Click The {string} button in IPO page")
	public void user_click_the_button_in_ipo_page(String string) throws InterruptedException {
	    
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		WebElement element1 = driver.findElementByXPath("//android.widget.Button[@text='"+string+"']");
		element1.click();
		
		Thread.sleep(1000);
	}

	@When("User Verify The Popup to IPO Page")
	public void user_verify_the_popup_to_ipo_page() throws InterruptedException {
	    
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		try {
			
			WebElement element1 = driver.findElementByXPath("//android.widget.TextView[@text='Next Step: Check Mandate notification on your UPI app and approve.']");
			
			if (element1.isDisplayed()) {
				
				System.out.println("IPO its Working Fine");
				
			}
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		
		
		Thread.sleep(1000);
	}

	
	
	
	
}
