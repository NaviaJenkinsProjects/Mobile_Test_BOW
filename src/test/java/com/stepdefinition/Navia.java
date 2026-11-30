package com.stepdefinition;

import static io.appium.java_client.touch.LongPressOptions.longPressOptions;
import static io.appium.java_client.touch.offset.ElementOption.element;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.baseclass.BaseClass;

import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class Navia extends BaseClass {

	@When("User Navigate To Watchlist")
	public void user_navigate_to_watchlist() throws InterruptedException {

		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		
		try {
			
			driver.findElementByXPath("//android.widget.ImageView[@content-desc='WATCHLIST Tab 1 of 5']").click();
			
		} catch (Exception e) {
			
			System.out.println("User Naviagate to WatchList");
			
		}
		
		try {
			
			driver.findElementByXPath("//android.widget.Image[@text='back']").click();
			Thread.sleep(2000);
			driver.findElementByXPath("//android.widget.ImageView[@content-desc='WATCHLIST Tab 1 of 5']").click();
			
		} catch (Exception e) {
			
			System.out.println("User Naviagate to WatchList");
			
		}
		
    try {
    	
    	System.out.println("Hi");
	
    } catch (Exception e) {
	
    	System.out.println(e);
    }
		
		Thread.sleep(2000);
	}

	@When("User Add The Stock")
	public void user_add_the_stock() throws InterruptedException {

//		Thread.sleep(2000);
//		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
//
//		 TouchAction<?> action = new TouchAction<>(driver);
//		 action.tap(PointOption.point(989, 485)).perform();
//		Thread.sleep(2000);
//
//		action.tap(PointOption.point(82, 182)).perform();
//
//		Thread.sleep(1000);

	}

	@When("User Remove The Stock")
	public void user_remove_the_stock() throws InterruptedException, AWTException {

		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

		
		swipeUntilVisible(By.xpath("//android.view.View[contains(@content-desc, 'SWIGGY')]"),2);
		
		WebElement element = driver.findElementByXPath("(//android.view.View[contains(@content-desc, 'SWIGGY')])[1]");
		
		        if (element.isDisplayed()) {
		            element.click();
		            String purple = "\u001B[35m";
		            System.out.println(purple+"Element clicked successfully.");
		        } else {
		            System.out.println("Element not visible after scrolling.");
		        }
		//js.executeScript("arguments[0].scrollIntoView(true);", elementByXPath);

		//String text = element.getText();
		//System.out.println(text);
		
		String attribute = element.getAttribute("contentDescription");
		System.out.println(attribute);

		driver.findElementByXPath(
				"//android.view.View[contains(@content-desc, 'SWIGGY')]/android.widget.ImageView[4]").click();

		Thread.sleep(2000);

	}
	
	@When("User Handle The OTP Page")
	public void user_handle_the_otp_page() throws InterruptedException {
	    
		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		
		
		
		try {
			
			WebElement elementByXPath = driver.findElementByXPath(
					"//android.widget.FrameLayout[@resource-id='com.google.android.gms:id/design_bottom_sheet']/android.widget.LinearLayout");

			if (elementByXPath.isDisplayed()) {
				
				driver.findElementByXPath(
						"//android.widget.Button[@resource-id='com.google.android.gms:id/positive_button']").click();
				
			}
			
		} catch (Exception e) {
			
			Thread.sleep(5000);
		    driver.activateApp("com.google.android.gm");

	        Thread.sleep(3000); 
	        
	        
	        driver.manage().timeouts().implicitlyWait(2, TimeUnit.MINUTES);
	        WebElement elementByXPath2 = driver.findElementByXPath(
					"//android.widget.TextView[@resource-id='com.google.android.gm:id/subject' and @text='BOLTPlus On Web(BOW)  Login OTP']");
	        elementByXPath2.click();

	        Thread.sleep(3000);
	        
	       
	        WebElement element = driver
					.findElement(By.xpath("//android.widget.TextView[@resource-id=\"com.google.android.gm:id/snippet\"]"));
			String bodyText = element.getText();

	        // ✅ Extract OTP (Assuming it's 6 digit)
	        Pattern pattern = Pattern.compile("\\b\\d{6}\\b");
	        Matcher matcher = pattern.matcher(bodyText);
	        String otpCode = "";
	        if (matcher.find()) {
	            otpCode = matcher.group(0);
	            System.out.println("OTP is: " + otpCode);
	        }

	        Thread.sleep(3000);
	        
	        driver.findElementByXPath("//android.widget.Button[@content-desc='Delete']").click();
	        Thread.sleep(2000);
	        
	        // ✅ Step 4: Switch back to Navia App
	        driver.activateApp("app.rocket.com");
	        Thread.sleep(3000);
	        // ✅ Step 5: Enter OTP into field
	        driver.findElementByClassName("android.widget.EditText").click();
	        driver.findElementByClassName("android.widget.EditText").sendKeys(otpCode);
	        Thread.sleep(2000);
	        driver.findElement(By.xpath("//android.widget.Button[@content-desc='Verify']")).click();
		
		
		}
		
		Thread.sleep(2000);
		
	}
	
	@When("User Click Added Scrip Chart and check the One minute , One hour and Day Fluctuation for BSE Sensex")
	public void user_click_added_scrip_chart_and_check_the_one_minute_one_hour_and_day_fluctuation_for_bse_sensex()
			throws InterruptedException {
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//android.view.View[@content-desc='TEST']")).click();
		
		

		TouchAction touchAction = new TouchAction(driver);

//		touchAction.tap(PointOption.point(76, 332)).perform();
//		Thread.sleep(1000);

		touchAction.tap(PointOption.point(152, 1029)).perform();
		Thread.sleep(1000);

		touchAction.tap(PointOption.point(76, 327)).perform();
		Thread.sleep(1000);

		touchAction.tap(PointOption.point(123, 2035)).perform();
		Thread.sleep(1000);

		touchAction.tap(PointOption.point(470, 285)).perform();
		Thread.sleep(1000);

		touchAction.tap(PointOption.point(71, 194)).perform();
		Thread.sleep(1000);

	}
	
	@Given("User Select The {string} Chart Mode")
	public void user_select_the_chart_mode(String string) throws InterruptedException {
	    
		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		
//		TouchAction<?> action = new TouchAction<>(driver);
//		 action.tap(PointOption.point(331, 187)).perform();
//		 Thread.sleep(1000);
		switch (string) {
		
		case "Bars":
			
			TouchAction<?> action = new TouchAction<>(driver);
			 action.tap(PointOption.point(336, 192)).perform();
			 Thread.sleep(1000);
			driver.findElementByXPath("//android.widget.ImageView[@content-desc='Bars']").click();
			
			break;
			
        case "Candles":
			
        	TouchAction<?> action1 = new TouchAction<>(driver);
			 action1.tap(PointOption.point(336, 187)).perform();
			 Thread.sleep(1000);
			driver.findElementByXPath("//android.widget.ImageView[@content-desc='Candles']").click();
			
			break;
			
        case "Hellow Candles":
			
        	TouchAction<?> action2 = new TouchAction<>(driver);
			 action2.tap(PointOption.point(336, 187)).perform();
			 Thread.sleep(1000);
			driver.findElementByXPath("//android.widget.ImageView[@content-desc='Hollow Candles']").click();
			
			break;	
			
         case "Line":
			
        	 TouchAction<?> action3 = new TouchAction<>(driver);
			 action3.tap(PointOption.point(336, 187)).perform();
			 Thread.sleep(1000);
			driver.findElementByXPath("//android.widget.ImageView[@content-desc='Line']").click();
			
			break;
			
         case "Area":
 			
        	 TouchAction<?> action5 = new TouchAction<>(driver);
			 action5.tap(PointOption.point(336, 187)).perform();
			 Thread.sleep(1000);
 			driver.findElementByXPath("//android.widget.ImageView[@content-desc='Area']").click();
 			
 			break;
 			
         case "Baseline":
 			
        	 TouchAction<?> action4 = new TouchAction<>(driver);
			 action4.tap(PointOption.point(336, 187)).perform();
			 Thread.sleep(1000);
 			driver.findElementByXPath("//android.widget.ImageView[@content-desc='Baseline']").click();
 			
 			break;
 			
         case "Heikin Ashi":
 			
        	 TouchAction<?> action7 = new TouchAction<>(driver);
			 action7.tap(PointOption.point(336, 187)).perform();
			 Thread.sleep(1000);
 			driver.findElementByXPath("//android.widget.ImageView[@content-desc='Heikin Ashi']").click();
 			
 			break;

		default:
			
			System.err.println("Invalid Your Chart Options");
			
			break;
		}
		
		Thread.sleep(2000);
		
		
	}
	
	
	@Given("User Click The Funds button")
	public void user_click_the_funds_button() throws InterruptedException {
	    
		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
          try {
			
			WebElement elementByXPath1 = driver.findElementByXPath("//android.view.View[@content-desc='CLOSE']");
		     elementByXPath1.click();
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		WebElement elementByXPath = driver.findElementByXPath("//android.view.View[contains(@content-desc, 'Funds')]");
	    elementByXPath.click();

	    Thread.sleep(2000);
	    
	}

	@Given("User Click The {string} Funds Page")
	public void user_click_the_funds_page(String string) throws InterruptedException {

		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

		switch (string) {
		
		case "Withdraw":
			
			WebElement elementByXPath = driver.findElementByXPath("//android.widget.ImageView[@content-desc='Withdraw']");
		    elementByXPath.click();
			
			break;
			
         case "Add Fund":
			
			WebElement elementByXPath1 = driver.findElementByXPath("//android.widget.ImageView[@content-desc='Add funds']");
		    elementByXPath1.click();
			
			break;

		default:
			
			System.err.println("Invalid Your Condision");
			
			break;
		}
		
	    
	    Thread.sleep(2000);

	}

	@Given("User Select The {string} Amount")
	public void user_select_the_amount(String value) throws InterruptedException {
	     
		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		WebDriverWait wait = new WebDriverWait(driver, 20);
	    WebElement amountField = (WebElement) wait.until(
	        ExpectedConditions.elementToBeClickable(By.xpath("//android.widget.EditText[@resource-id='wid_amt']"))
	    );
	    amountField.click(); // Focus
	    Thread.sleep(500);

	     TouchAction<?> action1 = new TouchAction<>(driver);
		 action1.tap(PointOption.point(144, 1710)).perform();
	    
	    Thread.sleep(2000);
	    
	}

	@Given("User Click The Withdraw button")
	public void user_click_the_withdraw_button() throws InterruptedException {
	     
		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		//swipeUntilVisible(By.xpath("//android.widget.Button[@resource-id='withdraw_submit']"), 1);

		//scrollToText("Withdraw ₹");
		
		scrollDownOnce();
	    
	    Thread.sleep(2000);
		
		
		 WebElement elementByXPath = driver.findElementByXPath("//android.widget.Button[@resource-id='withdraw_submit']");
		 elementByXPath.click();
	    
	    Thread.sleep(2000);
	    
	    WebElement elementByXPath1 = driver.findElementByXPath("//android.view.View[@content-desc='Withdraw']/android.widget.ImageView");
	    elementByXPath1.click();
	    
	    Thread.sleep(2000);
		
	}

	@SuppressWarnings("deprecation")
	@Given("User Enter The {string} Amount and Click The Add button")
	public void user_enter_the_amount_and_click_the_add_button(String string) throws InterruptedException {
	 
		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

		WebElement elementByXPath1 = driver.findElementByXPath("//android.widget.EditText[@resource-id='dep_amount']");
	    elementByXPath1.click();
	    Thread.sleep(2000);
	    driver.getKeyboard().sendKeys(string);
	    Thread.sleep(2000);
	    
	    WebElement elementByXPath11 = driver.findElementByXPath("//android.widget.Button[@resource-id='deposit_amount']");
	    elementByXPath11.click();
	    
	    Thread.sleep(2000);
	    
	}

	@SuppressWarnings("deprecation")
	@Given("User Select The {string} UPI")
	public void user_select_the_upi(String string) throws InterruptedException {
	    
		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		Thread.sleep(2000);
		
		 WebElement elementByXPath11 = driver.findElementByXPath("//android.widget.RadioButton[@text='UPI googlepay phonepe popclubapp paytm']");
		 elementByXPath11.click();
	    
	    Thread.sleep(2000);
	    
	    TouchAction<?> action11 = new TouchAction<>(driver);
		 action11.tap(PointOption.point(475, 930)).perform();
	    
//	     WebElement elementByXPath1 = driver.findElementByXPath("//android.widget.RadioButton[@text='UPI googlepay phonepe popclubapp paytm']");
//		 elementByXPath1.click();
		 
		 driver.getKeyboard().sendKeys(string);
	    
	    Thread.sleep(2000);
	    
	}

	@Given("User Click The Contiune button")
	public void user_click_the_contiune_button() throws InterruptedException {
	   
		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

		 WebElement elementByXPath1 = driver.findElementByXPath("//android.widget.Button[@text='Continue']");
		 elementByXPath1.click();
	    
	    Thread.sleep(2000);
	    
	    
	    driver.manage().timeouts().implicitlyWait(1, TimeUnit.MINUTES);
	    WebElement elementByXPath2 = driver.findElementByXPath("//android.widget.Button[@text='Try again']");
	    
	    if (elementByXPath2.isDisplayed()) {
	    	
	    	 WebElement elementByXPath21 = driver.findElementByXPath("//android.view.View[@content-desc='Add funds']/android.widget.ImageView");
			 elementByXPath21.click();
			 Thread.sleep(2000);
			 WebElement elementByXPath5 = driver.findElementByXPath("//android.view.View[@content-desc='Funds']/android.widget.ImageView");
		     elementByXPath5.click();
		    
		    
		}
	    
	    else {
			
	    	WebElement elementByXPath11 = driver.findElementByXPath("//android.view.View[@content-desc='Add funds']/android.widget.ImageView");
			 elementByXPath11.click();
			 Thread.sleep(2000);
			 WebElement elementByXPath = driver.findElementByXPath("//android.view.View[@content-desc='Funds']/android.widget.ImageView");
		     elementByXPath.click();
	    	
	    	
		}
	    
	    Thread.sleep(1000);
	    TouchAction<?> action = new TouchAction<>(driver);
		 action.tap(PointOption.point(101, 2148)).perform();
	    Thread.sleep(1000);
	    
	}
	
	@When("User Click The {string} Any Stock")
	public void user_click_the_any_stock(String string) throws InterruptedException {

		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		swipeUntilVisible(By.xpath("//android.view.View[contains(@content-desc, '"+string+"') and contains(@content-desc, 'NSE')]"), 2);
		
		WebElement elementByXPath1 = driver.findElementByXPath("//android.view.View[contains(@content-desc, '"+string+"') and contains(@content-desc, 'NSE')]");
	    elementByXPath1.click();
		
		Thread.sleep(2000);
		
	}
	@When("User Seleck The {string} button")
	public void user_seleck_the_button(String string) throws InterruptedException {

		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		switch (string) {
		
		case "Buy":
			
			WebElement elementByXPath1 = driver.findElementByXPath("//android.view.View[@content-desc='B']");
		    elementByXPath1.click();
			
			break;
			
        case "Sell":
			
			WebElement elementByXPath = driver.findElementByXPath("//android.view.View[@content-desc='S']");
		    elementByXPath.click();
			
			break;
		

		default:
			
			System.err.println("Invalid Your Condision");
			
			break;
		}
		
		Thread.sleep(2000);
		
	}
	@When("User Click The Buy Options")
	public void user_click_the_buy_options() throws InterruptedException {

		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		WebElement elementByXPath5 = driver.findElementByXPath("//android.view.View[@content-desc='Delivery']");
	    elementByXPath5.click();
		
		Thread.sleep(1000);
		
		WebElement elementByXPath4 = driver.findElementByXPath("//android.view.View[@content-desc='LIMIT']");
	    elementByXPath4.click();
		
		Thread.sleep(1000);
		
		TouchAction<?> action = new TouchAction<>(driver);
		 action.tap(PointOption.point(538, 2160)).perform();
		
		Thread.sleep(2000);
		
	}
	@When("User Click The Confirm button")
	public void user_click_the_confirm_button() throws InterruptedException {

		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		WebElement elementByXPath = driver.findElementByXPath("//android.widget.Button[@content-desc='CONFIRM']");
	    elementByXPath.click();
	    
	    Thread.sleep(2000);
	    WebElement elementByXPath1 = driver.findElementByXPath("//android.view.View[@content-desc='OPEN']");
	    elementByXPath1.click();
		
		Thread.sleep(2000);
		
	}
	@When("User Click The {string} option button")
	public void user_click_the_option_button(String string) throws InterruptedException {

		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		try {
			
			WebElement elementByXPath1 = driver.findElementByXPath("//android.view.View[@content-desc='CLOSE']");
			   
			if (elementByXPath1.isDisplayed()) {
				
				WebElement elementByXPath = driver.findElementByXPath("//android.view.View[@content-desc='CLOSE']");
			    elementByXPath.click();
				
			}
			
		} catch (Exception e) {
			
			System.out.println("Its Working AMO Order");
			
		}
		
		
		
		WebElement el = driver.findElement(By.xpath("(//android.view.View[@content-desc='HISTORY'])[1]"));

        // Perform long press
        new TouchAction<>(driver)
            .longPress(longPressOptions()
                .withElement(element(el))
                .withDuration(Duration.ofSeconds(2)))
            .release()
            .perform();
        Thread.sleep(1000);
        
        WebElement elementByXPath11 = driver.findElementByXPath("//android.widget.Button[@content-desc='"+string+"']");
	    elementByXPath11.click();
        
        
		
		Thread.sleep(2000);
		
	}
	@When("User Modify The {string} Value")
	public void user_modify_the_value(String string) throws InterruptedException {

		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		 WebElement elementByXPath1 = driver.findElementByXPath("//android.view.View[@content-desc='LIMIT']");
		 elementByXPath1.click();
		 Thread.sleep(1000);
		 
		 WebElement elementByXPath = driver.findElementByXPath("//android.widget.Button[@content-desc='Cancel all order']");
		 elementByXPath.click();
		 Thread.sleep(1000);	
		 elementByXPath.clear();
		 
		 String existingText = elementByXPath.getText();
		 System.out.println(existingText);

		 for (int i = 0; i < existingText.length(); i++) {
			 elementByXPath.sendKeys(Keys.BACK_SPACE);
		 }
		 
		 Thread.sleep(1000);
		 elementByXPath.sendKeys(string);
		 
//		 TouchAction<?> action = new TouchAction<>(driver);
//		 action.tap(PointOption.point(792, 533)).perform();
//		 Thread.sleep(1000);
		 Thread.sleep(2000);
		 WebElement elementByXPath11 = driver.findElementByXPath("//android.widget.Button[@content-desc='MODIFY']");
		 elementByXPath11.click();
		 Thread.sleep(1000);
		 
		 
		 
		
		Thread.sleep(2000);
		
	}
	@When("User Select The Confirm button")
	public void user_select_the_confirm_button() throws InterruptedException {

		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		 WebElement elementByXPath1 = driver.findElementByXPath("//android.widget.Button[@content-desc='CONFIRM']");
		 elementByXPath1.click();
		
		Thread.sleep(2000);
		
	}
	@When("User Click The Yes button")
	public void user_click_the_yes_button() throws InterruptedException {

		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		 WebElement elementByXPath1 = driver.findElementByXPath("//android.widget.Button[@content-desc='YES']");
		 elementByXPath1.click();
		
		Thread.sleep(2000);
		
	}
	
	@Given("User Click The Top button")
	public void user_click_the_top_button() throws InterruptedException {
	   
		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		WebElement elementByXPath1a = driver.findElementByXPath("//android.view.View[contains(@content-desc,'Nifty 50')]");
		 elementByXPath1a.click();
		
		Thread.sleep(2000);
		
	}

	@Given("User Select The {string} Options in Chart")
	public void user_select_the_options_in_chart(String string) throws InterruptedException {
	    
		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		switch (string) {
		
		case "Nifty 50":
			
			TouchAction<?> action = new TouchAction<>(driver);
			 action.tap(PointOption.point(467, 289)).perform();
			 
			 Thread.sleep(1000);
			 
			 WebElement elementByXPath1 = driver.findElementByXPath("//android.view.View[@content-desc='Open Chart']");
			 elementByXPath1.click();
			 
            Thread.sleep(1000);
			 
			 action.tap(PointOption.point(1003, 197)).perform();
			
			break;
			
        case "Sensex":
			
			TouchAction<?> action1 = new TouchAction<>(driver);
			 action1.tap(PointOption.point(966, 289)).perform();
			
              Thread.sleep(1000);
			 
			 WebElement elementByXPath11 = driver.findElementByXPath("//android.view.View[@content-desc='Open Chart']");
			 elementByXPath11.click();
			 
			 Thread.sleep(1000);
			 
			 action1.tap(PointOption.point(1003, 197)).perform();
			break;
		
        case "Bank Nifty":
	
	       TouchAction<?> action2 = new TouchAction<>(driver);
	       action2.tap(PointOption.point(467, 513)).perform();
	       
	       Thread.sleep(1000);
			 
			 WebElement elementByXPath111 = driver.findElementByXPath("//android.view.View[@content-desc='Open Chart']");
			 elementByXPath111.click();
			 
           Thread.sleep(1000);
			 
			 action2.tap(PointOption.point(1003, 197)).perform();
	
	         break;

		default:
			
			System.err.println("Invalid Your Condition");
			
			break;
		}
		 
		Thread.sleep(2000);
		
	}
	
	@When("User Select The Chart {string} Timing")
	public void user_select_the_chart_timing(String string) throws InterruptedException {
	    
		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		 
		 TouchAction<?> action1 = new TouchAction<>(driver);
		 action1.tap(PointOption.point(197, 197)).perform();
		 
		 Thread.sleep(1000);
		 
		 try {
			 
			 WebElement elementByXPath111 = driver.findElementByXPath("//android.view.View[@content-desc='"+string+"']");
			 elementByXPath111.click();
			
		} catch (Exception e) {
			
			scrollDownOnce();
			visibleScrollAndTap(By.xpath("//android.view.View[@content-desc='"+string+"']"));
			//WebElement elementByXPath111 = driver.findElementByXPath("//android.view.View[@content-desc='"+string+"']");
			// elementByXPath111.click();
		}
		 
		 
		
		Thread.sleep(2000);
		
	}

	@When("User Close The Chart")
	public void user_close_the_chart() throws InterruptedException {
	    
		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		TouchAction<?> action1 = new TouchAction<>(driver);
		 action1.tap(PointOption.point(1018, 178)).perform();
		
		Thread.sleep(2000);
		
	}

	@When("User Click The Tools Page")
	public void user_click_the_tools_page() throws InterruptedException {
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(7, TimeUnit.SECONDS);
		Thread.sleep(1000);
		WebElement elementByXPath = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc, 'TOOLS')]");
		elementByXPath.click();
		
		
		Thread.sleep(1000);
	}
	
	@When("User Click The {string} Tools Options")
	public void user_click_the_tools_options(String string) throws InterruptedException {
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		Thread.sleep(2000);
		WebElement elementByXPath = driver.findElementByXPath("//android.widget.TextView[@text='"+string+"']/parent::android.view.View");
		 elementByXPath.click();
		
		Thread.sleep(1000);
	}
	
	@When("User Click The {string} Market Watch List")
	public void user_click_the_market_watch_list(String string) throws InterruptedException {
	    
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		WebElement elementByXPath = driver.findElementByXPath("//android.view.View[contains(@content-desc,'"+string+"')]");
		elementByXPath.click();
		
		Thread.sleep(1000);
	}

	@SuppressWarnings("deprecation")
	@When("User Search The {string} Stock")
	public void user_search_the_stock(String string) throws InterruptedException, AWTException {
	    
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		WebElement elementByXPath = driver.findElementByXPath("//android.widget.ImageView[@content-desc='Search']");
		elementByXPath.click();
		
		Thread.sleep(1000);
		
//		  Robot robot1 = new Robot();
//			robot1.setAutoDelay(100);  
//	
//	            StringSelection selection2 = new StringSelection(string);
//	            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection2, null);
//	
//	            Thread.sleep(1000); 
//	
//	            robot1.keyPress(KeyEvent.VK_CONTROL);
//	            robot1.keyPress(KeyEvent.VK_V);
//	            robot1.keyRelease(KeyEvent.VK_V);
//	            robot1.keyRelease(KeyEvent.VK_CONTROL);
		
		driver.getKeyboard().sendKeys(string);
		
		Thread.sleep(2000);
		
		WebElement elementByXPath5 = driver.findElementByXPath("//android.view.View[@content-desc='FUTURES']");
		elementByXPath5.click();
		
		
		Thread.sleep(2000);
		
	}

	@When("User Add The Curent Feature Options")
	public void user_add_the_curent_feature_options() throws InterruptedException {
	   
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		WebElement elementByXPath = driver.findElementByXPath("(//android.view.View/child::android.view.View/child::android.widget.ImageView)[7]");
		elementByXPath.click();
		
		Thread.sleep(1000);
		
		WebElement elementByXPath1 = driver.findElementByXPath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.ImageView[1]");
		elementByXPath1.click();
		
		Thread.sleep(1000);
	}

	@When("User Slect The Delevery to Limit Order")
	public void user_slect_the_delevery_to_limit_order() throws InterruptedException {
		
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		try {
			
			WebElement elementByXPath1 = driver.findElementByXPath("//android.view.View[@content-desc='Delivery']");
			elementByXPath1.click();
			
		} catch (Exception e) {
			
			System.out.println("Alredy Delivery Option Click");
		}
		
		try {
			
			WebElement elementByXPath1 = driver.findElementByXPath("//android.view.View[@content-desc='LIMIT']");
			elementByXPath1.click();
			
		} catch (Exception e) {
			
			System.out.println("Alredy Limit Option Click");
		}
		
		
		
		
		Thread.sleep(1000);
		
	}
	
	
	
	
	
	
	
	
	

}
