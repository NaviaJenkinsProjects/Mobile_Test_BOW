package com.stepdefinition;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.baseclass.BaseClass;

import io.appium.java_client.MobileBy.ByAccessibilityId;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.ElementOption;
import io.appium.java_client.touch.offset.PointOption;
import io.cucumber.java.en.Given;

public class Mutual_Fund extends BaseClass{
	
	@Given("User Click The Account Page")
	public void user_click_the_account_page() throws InterruptedException {
	    
		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);

		try {
			
			WebElement elementByXPath = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'Nifty 50')]//following-sibling::android.widget.ImageView)[3]");
			elementByXPath.click();
			
		} catch (Exception e) {
			
			WebElement elementByXPath = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'Nifty 50')]//following-sibling::android.widget.ImageView)[2]");
			elementByXPath.click();
			
		}
		
		
		
		Thread.sleep(1000);
	}

	@Given("User Click The {string} Page")
	public void user_click_the_page(String string) throws InterruptedException {

		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		scrollDownOnce();
        WebElement elementByXPath = driver.findElementByXPath("//android.view.View[contains(@content-desc,'Mutual Fund')]");
        elementByXPath.click();
		
		Thread.sleep(5000);
		
	}

	@Given("User Click The Explore Options")
	public void user_click_the_explore_options() throws InterruptedException {

		Thread.sleep(4000);
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		
		   TouchAction<?> action = new TouchAction<>(driver);
		    action.tap(PointOption.point(1022, 523)).perform();
		
		 WebElement elementByXPath = driver.findElementByXPath("//android.widget.Button[@text='Explore']");
	     elementByXPath.click();
			
//	     Thread.sleep(2000);
//		
//	     WebElement elementByXPath1 = driver.findElementByXPath("//android.widget.Button[@resource-id='tab-content-tab_explore']");
//	     elementByXPath1.click();
			
	     Thread.sleep(1000);
		
	}

	@Given("User Search Any {string} Stock and OneTime To Invest")
	public void user_search_any_stock_and_one_time_to_invest(String string) throws InterruptedException, AWTException {

		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		
		WebElement elementByXPath4 = driver.findElementByXPath("//android.view.View[@text='tab-content-searchbox']/descendant::android.widget.EditText");
	    elementByXPath4.click();
	    elementByXPath4.sendKeys(string);

//		WebElement elementByXPath = driver.findElementByXPath("//android.view.View[@text='tab-content-searchbox']");
//	    elementByXPath.click();
//	    
//	    Thread.sleep(2000);
//	    
//	    
//	    Robot robot1 = new Robot();
//		robot1.setAutoDelay(100);  // delay between keypress and release
//
//            StringSelection selection2 = new StringSelection(string);
//            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection2, null);
//
//            Thread.sleep(1000); // Wait 1 sec to ensure clipboard is ready
//
//            // 2. Press Ctrl + V (Paste)
//            robot1.keyPress(KeyEvent.VK_CONTROL);
//            robot1.keyPress(KeyEvent.VK_V);
//            robot1.keyRelease(KeyEvent.VK_V);
//            robot1.keyRelease(KeyEvent.VK_CONTROL);
	    
	    Thread.sleep(2000);
	    
	    WebElement elementByXPath1 = driver.findElementByXPath("//android.widget.TextView[@text='"+string+"']");
	    elementByXPath1.click();
	    
	    Thread.sleep(2000);
	    
	    TouchAction<?> action = new TouchAction<>(driver);
	    action.tap(PointOption.point(500, 1200)).perform();

	    
//	    WebElement elementByXPath2 = driver.findElementByXPath("//android.view.View[@content-desc='Mutual Fund Invest in Direct Mutual fund at 0 brokerage']");
//	    elementByXPath2.click();
	    
        Thread.sleep(2000);
	    
	    WebElement elementByXPath41 = driver.findElementByXPath("//android.widget.TextView[@text='One-Time']");
	    elementByXPath41.click();
	     
	    Thread.sleep(2000);
	}

	@Given("User Click The {string} Amount")
	public void user_click_the_amount(String string) throws InterruptedException, AWTException {

		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		 Thread.sleep(2000);
		 
//		    TouchAction<?> action = new TouchAction<>(driver);
//		    action.tap(PointOption.point(600, 900)).perform();
//		    
//		    driver.getKeyboard().sendKeys(string);

		    WebElement elementByXPath4 = driver.findElementByXPath("//android.view.View[@text='tab-content-ot_amt']/descendant::android.widget.EditText");
		    elementByXPath4.click();
		    elementByXPath4.sendKeys(string);
		     
		    Thread.sleep(2000);

		    WebElement elementByXPath = driver.findElementByXPath("//android.widget.Button[@resource-id='sbmt_ot']");
		    elementByXPath.click();
		     
		    Thread.sleep(2000);
		
	}

	@Given("User Select The {string} UPI ID")
	public void user_select_the_upi_id(String string) throws InterruptedException, AWTException {

		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
	    
	    WebElement elementByXPath4 = driver.findElementByXPath("//android.view.View[@text='tab-content-upi_val']/descendant::android.widget.EditText");
	    elementByXPath4.click();
	    elementByXPath4.sendKeys(string);

		     
		    Thread.sleep(2000);
		
	}

	@Given("User Click The Pay button")
	public void user_click_the_pay_button() throws InterruptedException {

		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

		scrollDownOnce();
		
		WebElement elementByXPath = driver.findElementByXPath("//android.widget.Button[@resource-id='pay_upi']");
	    elementByXPath.click();
	     
	    Thread.sleep(15000);
	    
	    WebElement elementByXPath1= driver.findElementByXPath("//android.widget.Button[@resource-id='pay_cancel']");
	    elementByXPath1.click();
	    
	    Thread.sleep(2000);
	    
	    WebElement elementByXPath11= driver.findElementByXPath("//android.view.View[@content-desc='Mutual Fund']/android.widget.ImageView[1]");
	    elementByXPath11.click();
	    
//	    Thread.sleep(1000);
//	    TouchAction<?> action1 = new TouchAction<>(driver);
//		 action1.tap(PointOption.point(106, 2194)).perform();
	    Thread.sleep(1000);
	    
	}
	
	

}
