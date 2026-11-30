package com.stepdefinition;

import static io.appium.java_client.touch.LongPressOptions.longPressOptions;
import static io.appium.java_client.touch.offset.ElementOption.element;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;

import com.baseclass.BaseClass;
import com.demo.Date;

import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class Navia_NTP extends BaseClass {

	
	@When("User Enter The UCC {string} and PassWord {string}")
	public void user_enter_the_ucc_and_pass_word(String string, String string2) throws InterruptedException {
	  
		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		WebElement ucc = driver.findElement(By.xpath(
				"//android.view.View[contains(@content-desc, 'Need Help')]/following-sibling::android.widget.EditText[1]"));
		ucc.click();
		ucc.sendKeys(string);

		Thread.sleep(1000);

//		WebElement uccPassWord = driver.findElement(By.xpath(
//				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[2]"));
//		uccPassWord.click();
//
//		uccPassWord.sendKeys(string2);

		WebElement uccPassWord = driver.findElement(By.xpath(
				"//android.view.View[contains(@content-desc, 'Need Help')]/following-sibling::android.widget.EditText[2]"));
		uccPassWord.click();

		uccPassWord.sendKeys(string2);

		Thread.sleep(1000);
		
		WebElement login2 = driver.findElement(By.xpath("//android.view.View[@content-desc='Send OTP']"));
		login2.click();
		
		Thread.sleep(2000);
		
	}

	@When("User Click and Handle The OTP page")
	public void user_click_and_handle_the_otp_page() throws InterruptedException {
	    
		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		
		
		
		try {
			
			WebElement elementByXPath = driver.findElementByXPath(
					"//android.widget.FrameLayout[@resource-id='com.google.android.gms:id/design_bottom_sheet']/android.widget.LinearLayout");

			if (elementByXPath.isDisplayed()) {
				
				driver.findElementByXPath(
						"//android.widget.Button[@resource-id='com.google.android.gms:id/positive_button']").click();
				
				 Thread.sleep(2000);
			        driver.findElement(By.xpath("//android.widget.Button[@content-desc='Login']")).click();
				
			}
			
			
			
			
		} catch (Exception e) {
			
			Thread.sleep(5000);
		    driver.activateApp("com.google.android.gm");

	        Thread.sleep(3000); 
	        
//	        try {
//	        	
//	        	driver.manage().timeouts().implicitlyWait(2, TimeUnit.MINUTES);
//		        WebElement elementByXPath2 = driver.findElementByXPath(
//						"//android.widget.TextView[@resource-id='com.google.android.gm:id/subject' and @text='BOLTPlus On Web(BOW)  Login OTP']");
//		        elementByXPath2.click();
//		        
//		        Thread.sleep(3000);
//		        
//			       
//		        WebElement element = driver
//						.findElement(By.xpath("//android.widget.TextView[@resource-id=\"com.google.android.gm:id/snippet\"]"));
//				String bodyText = element.getText();
//
//		        // ✅ Extract OTP (Assuming it's 6 digit)
//		        Pattern pattern = Pattern.compile("\\b\\d{6}\\b");
//		        Matcher matcher = pattern.matcher(bodyText);
//		        String otpCode = "";
//		        if (matcher.find()) {
//		            otpCode = matcher.group(0);
//		            System.out.println("OTP is: " + otpCode);
//		        }
//
//		        Thread.sleep(3000);
//		        // ✅ Step 4: Switch back to Navia App
//		        driver.activateApp("app.rocket.com");
//		        Thread.sleep(3000);
//		        // ✅ Step 5: Enter OTP into field
//		        driver.findElementByClassName("android.widget.EditText").click();
//		        driver.findElementByClassName("android.widget.EditText").sendKeys(otpCode);
//		        Thread.sleep(2000);
//		        driver.findElement(By.xpath("//android.widget.Button[@content-desc='Verify']")).click();
//				
//			} catch (Exception e2) {
				
				
				driver.manage().timeouts().implicitlyWait(2, TimeUnit.MINUTES);
		        WebElement elementByXPath2 = driver.findElementByXPath(
						"//android.widget.TextView[@resource-id='com.google.android.gm:id/subject' and @text='OTP for Login to Navia APP']");
		        elementByXPath2.click();
		        
		        Thread.sleep(3000);
		        
			       
		        WebElement element = driver
						.findElement(By.xpath("//android.view.View[contains(@text, 'Your OTP')]"));
				String bodyText = element.getText();

		        // ✅ Extract OTP (Assuming it's 6 digit)
		        Pattern pattern = Pattern.compile("\\b\\d{6}\\b");
		        Matcher matcher = pattern.matcher(bodyText);
		        String otpCode = "";
		        if (matcher.find()) {
		            otpCode = matcher.group(0);
		            System.out.println("OTP is: " + otpCode);
		        }
		        
		        Thread.sleep(1000);
		        
		        WebElement elementByXPath = driver.findElementByXPath("//android.widget.Button[@content-desc='Delete']");
		        elementByXPath.click();

		        Thread.sleep(3000);
		        // ✅ Step 4: Switch back to Navia App
		        driver.activateApp("com.naviaall.app");
		        Thread.sleep(3000);
		        // ✅ Step 5: Enter OTP into field
		        TouchAction<?> action = new TouchAction<>(driver);
		        action.tap(PointOption.point(437, 787)).perform();
		        Thread.sleep(2000);
		        driver.getKeyboard().sendKeys(otpCode);
		        Thread.sleep(2000);
		        driver.findElement(By.xpath("//android.widget.Button[@content-desc='Login']")).click();
			
			//}
	        
           //System.out.println("handle");
	        
		
		
		}
		
		Thread.sleep(2000);
		
	}
	
	@Given("User Click The Payment button")
	public void user_click_the_payment_button() throws InterruptedException {

		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

		scrollDownOnce();
		
		WebElement elementByXPath = driver.findElementByXPath("//android.widget.Button[@resource-id='pay_upi']");
	    elementByXPath.click();
	     
	    Thread.sleep(8000);
	    
	    WebElement elementByXPath1 = driver.findElementByXPath("//android.widget.Button[@resource-id='pay_cancel']");
	    elementByXPath1.click();
	    
	    Thread.sleep(2000);
	    
	    WebElement elementByXPath11= driver.findElementByXPath("//android.view.View[@content-desc='Mutual Fund']/android.widget.ImageView[1]");
	    elementByXPath11.click();
	    
//	    Thread.sleep(1000);
//	    TouchAction<?> action1 = new TouchAction<>(driver);
//		 action1.tap(PointOption.point(106, 2194)).perform();
	    Thread.sleep(1000);
	    
	}
	
	@Given("User Click The {string} Funds Pages")
	public void user_click_the_funds_pages(String string) throws InterruptedException {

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
	
	@SuppressWarnings("deprecation")
	@Given("User Enter The {string} Amount and Click The Add buttons")
	public void user_enter_the_amount_and_click_the_add_buttons(String string) throws InterruptedException {
	 
		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

		WebElement elementByXPath1 = driver.findElementByXPath("//android.widget.EditText[@resource-id='dep_amount']");
	    elementByXPath1.click();
	    Thread.sleep(2000);
	    driver.getKeyboard().sendKeys(string);
	    Thread.sleep(2000);
	    
	    scrollDownOnce();
	    
	    WebElement elementByXPath11 = driver.findElementByXPath("//android.widget.Button[@resource-id='deposit_amount']");
	    elementByXPath11.click();
	    
	    Thread.sleep(2000);
	    
	}
	
	@Given("Users Select The {string} UPI ID")
	public void users_select_the_upi_id(String string) throws InterruptedException, AWTException {

		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		WebElement elementByXPath11 = driver.findElementByXPath("//android.view.View[contains(@text, 'tab-content-upi_val')]//descendant::android.widget.EditText");
	    elementByXPath11.click();
	    elementByXPath11.sendKeys(string);
		    Thread.sleep(2000);
		
	}

	@SuppressWarnings("deprecation")
	@Given("Users Select The {string} UPI")
	public void users_select_the_upi(String string) throws InterruptedException, AWTException  {
	    
		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
//		
//		//driver.activateApp("com.google.android.chrome");
//		driver.activateApp("com.android.chrome");
//        Thread.sleep(3000);
        WebElement elementByXPath = driver.findElementByXPath("//android.widget.RadioButton[contains(@text, 'UPI')]");
	    elementByXPath.click();
	    
	    try {
	    	
	    	
			
		    Thread.sleep(3000);
		    WebElement elementByXPath1 = driver.findElementByXPath("//android.widget.RadioButton[@text='Apps & UPI ID']//parent::android.view.View");
			 elementByXPath1.click();
		    
			 scrollDownOnce();
		    //swipeUntilVisible(By.xpath("//android.widget.TextView[contains(@text, 'Pay with UPI ID / Number')]//parent::android.view.View//descendant::android.widget.EditText"),1);
		    
		    WebElement elementByXPath11 = driver.findElementByXPath("//android.widget.EditText");
		    elementByXPath11.click();
		    elementByXPath11.sendKeys(string);
			
		} catch (Exception e) {
			
			
			WebElement elementByXPath1 = driver.findElementByXPath("//android.widget.Button[@text='Continue']");
			 elementByXPath1.click();
			 Thread.sleep(1000);
			 driver.getKeyboard().sendKeys(string);
			 
		}

	    
//	    
//	    
	//	driver.findElementByAccessibilityId("//android.widget.TextView[@text='Reports\\nView your Ledger,Trade and Holding Details']").click();

		    
		 //   driver.getKeyboard().sendKeys(string);
		     
		    Thread.sleep(2000);

		    
	    
	}
	
	@Given("Users Click The Contiune button")
	public void users_click_the_contiune_button() throws InterruptedException {
		
		
		try {
			
			Thread.sleep(2000);
			driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
			
			scrollDownOnce();

				
				WebElement elementByXPath1 = driver.findElementByXPath("//android.widget.Button[@text='Continue']");
				 elementByXPath1.click();
				
			    
			    Thread.sleep(7000);
			    WebElement t = driver.findElementByXPath("//android.widget.Button[contains(@text, 'Cancel Payment')]");
				 t.click();
				 Thread.sleep(2000);
				    WebElement t1 = driver.findElementByXPath("//android.widget.Button[contains(@text, 'Yes, Cancel')]");
					 t1.click();
			    
					 Thread.sleep(2000);
			    driver.manage().timeouts().implicitlyWait(1, TimeUnit.MINUTES);
			    WebElement elementByXPath2 = driver.findElementByXPath("//android.widget.Button[contains(@text, 'Try again')]");
			    
			    if (elementByXPath2.isDisplayed()) {
			    	
			    	//driver.activateApp("com.naviaall.app");
			    	
			    	 WebElement elementByXPath21 = driver.findElementByXPath("//android.view.View[@content-desc='Add funds']/android.widget.ImageView");
					 elementByXPath21.click();
					 Thread.sleep(2000);
					 WebElement elementByXPath5 = driver.findElementByXPath("(//android.view.View[contains(@content-desc, 'Funds')]//child::android.widget.ImageView)[1]");
				     elementByXPath5.click();
				    
				    
				}
			    
			    else {
			    	
			    //	driver.activateApp("com.naviaall.app");
					
			    	WebElement elementByXPath11 = driver.findElementByXPath("//android.view.View[@content-desc='Add funds']/android.widget.ImageView");
					 elementByXPath11.click();
					 Thread.sleep(2000);
					 WebElement elementByXPath = driver.findElementByXPath("(//android.view.View[contains(@content-desc, 'Funds')]//child::android.widget.ImageView)[1]");
				     elementByXPath.click();
			    	
			    	
				}
			    
			    Thread.sleep(1000);
			    TouchAction<?> action = new TouchAction<>(driver);
				 action.tap(PointOption.point(101, 2148)).perform();
			    Thread.sleep(1000);
	
			 
			
		} catch (Exception e) {
			 Thread.sleep(1000);
			    TouchAction<?> action = new TouchAction<>(driver);
				 action.tap(PointOption.point(677, 1253)).perform();
			    Thread.sleep(1000);
			    
			    Thread.sleep(3000);
			    TouchAction<?> action1 = new TouchAction<>(driver);
				 action1.tap(PointOption.point(523, 2112)).perform();
			    Thread.sleep(1000);
			    
			    Thread.sleep(3000);
			    TouchAction<?> action11 = new TouchAction<>(driver);
				 action11.tap(PointOption.point(533, 2146)).perform();
			    Thread.sleep(1000);
			    
			  //  driver.activateApp("com.naviaall.app");
				
		    	WebElement elementByXPath11 = driver.findElementByXPath("//android.view.View[@content-desc='Add funds']/android.widget.ImageView");
				 elementByXPath11.click();
				 Thread.sleep(2000);
				 WebElement elementByXPath = driver.findElementByXPath("(//android.view.View[contains(@content-desc, 'Funds')]//child::android.widget.ImageView)[1]");
			     elementByXPath.click();
			
		}
		
		 WebElement elementByXPath = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'WATCHLIST')]");
	     elementByXPath.click();
		
	   
	
	    
	}
	@Given("User Click The Explore Option")
	public void user_click_the_explore_option() throws InterruptedException {

		Thread.sleep(4000);
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		
		   TouchAction<?> action = new TouchAction<>(driver);
		    action.tap(PointOption.point(1022, 523)).perform();
		
		 WebElement elementByXPath = driver.findElementByXPath("//android.widget.Button[@resource-id='tab-content-tab_explore']");
	     elementByXPath.click();
			
	     Thread.sleep(2000);
		
	     WebElement elementByXPath1 = driver.findElementByXPath("//android.widget.Button[@resource-id='tab-content-tab_explore']");
	     elementByXPath1.click();
			
	     Thread.sleep(1000);
		
	}
	
	@Given("User Click The {string} Pages")
	public void user_click_the_pages(String string) throws InterruptedException {

		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		try {
			
			WebElement elementByXPath1 = driver.findElementByXPath("//android.view.View[@content-desc='CLOSE']");
		     elementByXPath1.click();
			
		} catch (Exception e) {
			
			
			
		}
		
		scrollDownOnce();

		visibleScrollAndTap(By.xpath("//android.view.View[contains(@content-desc,'Mutual Fund')]"));
//        WebElement elementByXPath = driver.findElementByXPath("//android.view.View[contains(@content-desc,'Mutual Fund')]");
//        elementByXPath.click();
		
		Thread.sleep(5000);
		
	}
	
	

@When("Navigate to home page")
public void navigate_to_home_page() throws InterruptedException {
    
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	try {
		
		visibleScrollAndTap(By.xpath("//android.widget.ImageView[contains(@content-desc, 'WATCHLIST')]"));
		//driver.findElementByXPath("//android.widget.ImageView[@content-desc='WATCHLIST Tab 1 of 5']").click();
		
	} catch (Exception e) {
		
		
	}
	
	
	
}

@Given("User Select The {string} in {string} For {string} Option")
public void user_select_the_in_for_option(String string, String string2, String string3) throws InterruptedException {
   
	Thread.sleep(2000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	switch (string2) {
	case "Stock":
		
		WebElement element = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'Search')]");
		element.click();
		Thread.sleep(1000);
		
		WebElement element1 = driver.findElementByXPath("//android.widget.EditText");
		element1.sendKeys(string);
		Thread.sleep(1000);
		
		WebElement stock = driver.findElementByXPath("//android.view.View[contains(@content-desc,'STOCKS')]");
		stock.click();
		Thread.sleep(1000);
		
		WebElement stock1 = driver.findElementByXPath("//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'"+string3+"')]");
		stock1.click();
		Thread.sleep(1000);
		
		
		break;
		
    case "Feature":
		
    	WebElement elements = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'Search')]");
		elements.click();
		Thread.sleep(1000);
		
		WebElement element11 = driver.findElementByXPath("//android.widget.EditText");
		element11.sendKeys(string);
		Thread.sleep(1000);
		
		WebElement feature = driver.findElementByXPath("//android.view.View[contains(@content-desc,'FUTURES')]");
		feature.click();
		Thread.sleep(1000);
		
		WebElement feature1 = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'FUTURES')]//parent::android.view.View//descendant::android.widget.ImageView//preceding-sibling::android.view.View)[3]");
		feature1.click();
		Thread.sleep(1000);
		
		
		break;
		
    case "Option":
		
		
		
		
		break;

	default:
		
		System.err.println("Invalid Your Condition");
		break;
	}
	
	
	
	Thread.sleep(1000);
	
}

@Given("User Select The {string} To {string} Order")
public void user_select_the_to_order(String string, String string2) throws InterruptedException {
    
	Thread.sleep(2000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	switch (string2) {
	case "Stock":
		
		WebElement buy = driver.findElementByXPath("//android.view.View[contains(@content-desc,'"+string+"')]");
		buy.click();
		Thread.sleep(1000);
		
		WebElement delivery = driver.findElementByXPath("//android.view.View[contains(@content-desc,'Delivery')]");
		delivery.click();
		Thread.sleep(1000);
		
		WebElement limit = driver.findElementByXPath("//android.view.View[contains(@content-desc,'LIMIT')]");
		limit.click();
		Thread.sleep(1000);
		
		WebElement buy1 = driver.findElementByXPath("//android.widget.Button[contains(@content-desc,'BUY')]");
		buy1.click();
		Thread.sleep(2000);
		
		WebElement confirm = driver.findElementByXPath("//android.widget.Button[contains(@content-desc,'CONFIRM')]");
		confirm.click();
		Thread.sleep(2000);
		
		try {
			
			WebElement close = driver.findElementByXPath("//android.view.View[contains(@content-desc,'CLOSE')]");
			close.click();
			Thread.sleep(1000);
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		
		
		break;
		
    case "Feature":
		
    	WebElement buyStock = driver.findElementByXPath("//android.view.View[contains(@content-desc,'"+string+"')]");
		buyStock.click();
		Thread.sleep(1000);
		
		WebElement delivery1 = driver.findElementByXPath("//android.view.View[contains(@content-desc,'Delivery')]");
		delivery1.click();
		Thread.sleep(1000);
		
		WebElement limit1 = driver.findElementByXPath("//android.view.View[contains(@content-desc,'LIMIT')]");
		limit1.click();
		Thread.sleep(1000);
		
		WebElement buy11 = driver.findElementByXPath("//android.widget.Button[contains(@content-desc,'BUY')]");
		buy11.click();
		Thread.sleep(2000);
		
		WebElement confirm1 = driver.findElementByXPath("//android.widget.Button[contains(@content-desc,'CONFIRM')]");
		confirm1.click();
		Thread.sleep(2000);
		
		try {
			
			WebElement close = driver.findElementByXPath("//android.view.View[contains(@content-desc,'CLOSE')]");
			close.click();
			Thread.sleep(1000);
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		
		
		break;
		
    case "Option":
		
		
		
		
		break;

	default:
		
		System.err.println("Invalid Your Condition");
		break;
	}
	
	
	
	
	Thread.sleep(1000);
	
}
	
	
	
@Given("User Click The {string} Market Watch List Page")
public void user_click_the_market_watch_list_page(String string) throws InterruptedException {
    
	Thread.sleep(2000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	WebElement element = driver.findElementByXPath("//android.view.View[contains(@content-desc, '"+string+"')]");
	element.click();
	
	Thread.sleep(1000);
	
}
	
@When("User Click The Tools Pages")
public void user_click_the_tools_pages() throws InterruptedException {
    
	Thread.sleep(1000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	WebElement element = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'TOOLS')]");
	element.click();
	
	Thread.sleep(1000);
	
}

@When("User Select The {string} to Tools Options")
public void user_select_the_to_tools_options(String string) throws InterruptedException, AWTException {
   
	Thread.sleep(1000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	try {
		
		WebElement element = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'TOOLS')]");
		element.click();
		
		Thread.sleep(1000);
		
	} catch (Exception e) {
		// TODO: handle exception
	}
	
	switch (string) {
	
	case "InstaOptions":
		
		WebElement element = driver.findElementByXPath("//android.view.View[contains(@resource-id,'instaoptions')]");
		element.click();

		Thread.sleep(1000);
		driver.activateApp("com.android.chrome");
		Thread.sleep(1000);
		
		WebElement option1 = driver.findElementByXPath("//android.widget.TextView[contains(@text,'Home')]");
		option1.click();
		Thread.sleep(1000);
		
		WebElement option2 = driver.findElementByXPath("//android.widget.TextView[contains(@text,'Markets')]");
		option2.click();
		Thread.sleep(1000);
		
		WebElement option3 = driver.findElementByXPath("//android.widget.TextView[contains(@text,'Index Contributors')]");
		option3.click();
		Thread.sleep(1000);
		
		WebElement option4 = driver.findElementByXPath("//android.widget.TextView[contains(@text,'Oi Spurts')]");
		option4.click();
		Thread.sleep(1000);
		
		WebElement option5 = driver.findElementByXPath("//android.widget.TextView[contains(@text,'Find Strategy')]");
		option5.click();
		Thread.sleep(1000);
		
		
		   driver.activateApp("app.rocket.com");
		   Thread.sleep(1000);
		break;
		
    case "BuyBack":
    	
    	try {
    		
    		WebElement element1 = driver.findElementByXPath("//android.view.View[contains(@resource-id,'buyback')]");
    		element1.click();
			
		} catch (Exception e) {
			
			WebElement elemnt = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'TOOLS')]");
			elemnt.click();
			
			
			Thread.sleep(1000);
			WebElement element1 = driver.findElementByXPath("//android.view.View[contains(@resource-id,'buyback')]");
			element1.click();
		}
		
    	

		Thread.sleep(1000);
		driver.activateApp("com.android.chrome");
		Thread.sleep(1000);
		
		WebElement past = driver.findElementByXPath("//android.view.View[@resource-id='past-bbo-tab']");
		past.click();
		Thread.sleep(1000);
		
		driver.activateApp("app.rocket.com");
		   Thread.sleep(1000);
		break;
		
    case "World Market":
		
    	WebElement element2= driver.findElementByXPath("//android.view.View[contains(@resource-id,'world_market')]");
		element2.click();
		Thread.sleep(1000);
		
		WebElement select1 = driver.findElementByXPath("//android.view.View[@resource-id='1']");
		select1.click();
		Thread.sleep(1000);
		
		WebElement select2 = driver.findElementByXPath("//android.view.View[@resource-id='2']");
		select2.click();
		Thread.sleep(1000);
		
		WebElement select3 = driver.findElementByXPath("//android.view.View[@resource-id='3']");
		select3.click();
		Thread.sleep(1000);
		
		WebElement select4 = driver.findElementByXPath("//android.view.View[@resource-id='0']");
		select4.click();
		Thread.sleep(1000);
		
		WebElement back = driver.findElementByXPath("//android.widget.Image[@text='back']");
		back.click();
		Thread.sleep(1000);
		
		
		break;

    case "Trusted Partner":
		
    	WebElement element3 = driver.findElementByXPath("//android.widget.Image[contains(@text,'trusted_partner')]");
		element3.click();

		Thread.sleep(1000);
		driver.activateApp("com.android.chrome");
		Thread.sleep(1000);
		
//		WebElement past1 = driver.findElementByXPath("//android.view.View[@resource-id='past-bbo-tab']");
//		past1.click();
		Thread.sleep(1000);
		
		driver.activateApp("app.rocket.com");
		   Thread.sleep(1000);
		
		break;
		
    case "API":
		
    	WebElement element4 = driver.findElementByXPath("//android.view.View[contains(@resource-id,'api')]");
		element4.click();

		Thread.sleep(1000);
		driver.activateApp("com.android.chrome");
		Thread.sleep(1000);
		

		Thread.sleep(1000);
		
		driver.activateApp("app.rocket.com");
		   Thread.sleep(1000);
		
		break;
		
    case "Blogs":
		
    	WebElement element5 = driver.findElementByXPath("//android.view.View[contains(@resource-id,'blog')]");
		element5.click();

		Thread.sleep(1000);
		driver.activateApp("com.android.chrome");
		Thread.sleep(1000);
		
		WebElement past1 = driver.findElementByXPath("//android.widget.TextView[@text='IPO']");
		past1.click();

		Thread.sleep(1000);
		
		driver.activateApp("app.rocket.com");
		   Thread.sleep(1000);
		
		break;
		
    case "Demo Videos":
		
    	WebElement element6 = driver.findElementByXPath("//android.view.View[contains(@resource-id,'demo_videos')]");
		element6.click();

		
		try {
			
			Thread.sleep(1000);
			driver.activateApp("com.google.android.youtybe");
			Thread.sleep(1000);
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		
        for (int i = 1; i <=15; i++) {
			
			Robot robot=new Robot();
			
			robot.keyPress(KeyEvent.VK_BACK_SPACE);
			robot.keyRelease(KeyEvent.VK_BACK_SPACE);
			

		}
		

		Thread.sleep(1000);
		
		driver.activateApp("app.rocket.com");
		   Thread.sleep(1000);
		
		break;
		
    case "Ban List":
		
    	WebElement element7= driver.findElementByXPath("//android.view.View[contains(@resource-id,'ban_list')]");
		element7.click();
		Thread.sleep(1000);
		
		WebElement select11 = driver.findElementByXPath("//android.view.View[contains(@text,'Possible Entrance')]");
		select11.click();
		Thread.sleep(1000);
		
		WebElement select21 = driver.findElementByXPath("//android.view.View[contains(@text,'Possible Exits')]");
		select21.click();
		Thread.sleep(1000);
		
		WebElement select31 = driver.findElementByXPath("//android.view.View[contains(@text,'All')]");
		select31.click();
		Thread.sleep(1000);
		
		WebElement select41 = driver.findElementByXPath("//android.view.View[contains(@text,'Securities in Ban')]");
		select41.click();
		Thread.sleep(1000);
		
		WebElement back1 = driver.findElementByXPath("//android.widget.Image[contains(@text,'back')]");
		back1.click();
		Thread.sleep(1000);
		
		
		break;
		
    case "Global":
		
    	WebElement element8= driver.findElementByXPath("//android.view.View[contains(@resource-id,'global')]");
		element8.click();
		Thread.sleep(1000);
		
		WebElement back8 = driver.findElementByXPath("//android.widget.Image[contains(@text,'back')]");
		back8.click();
		Thread.sleep(1000);
		
		break;
		
		
		
	default:
		
		System.err.println("Invalid Your Condition");
		break;
	}
	
	Thread.sleep(1000);
	
	
	
	WebElement watchList = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'WATCHLIST')]");
	watchList.click();
	Thread.sleep(1000);
	
	
}
	
@When("User Select The {string} stock for {string} to Click The INFO Optins")
public void user_select_the_stock_for_to_click_the_info_optins(String string, String string2) throws InterruptedException {
    

	Thread.sleep(1000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	WebElement search = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'Search')]");
	search.click();
	Thread.sleep(1000);
	
	WebElement value = driver.findElementByXPath("//android.widget.EditText");
	value.sendKeys(string);
	Thread.sleep(1000);
	
	
	WebElement watchList = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'"+string2+"')])[1]");
	watchList.click();
	Thread.sleep(1000);
	
//	WebElement watchList1 = driver.findElementByXPath("//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'"+string2+"')]/android.widget.ImageView[1]");
//	watchList1.click();
	
	
	
	Thread.sleep(1000);
	
}
	
	
@When("User Click The Filter {string} Options")
public void user_click_the_filter_options(String string) throws InterruptedException {
    
	Thread.sleep(1000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	WebElement filter = driver.findElementByXPath("(//android.webkit.WebView[contains(@text,'Analysis')]//descendant::android.widget.TextView)[1]");
	filter.click();
	Thread.sleep(1000);
	
	try {
		
		WebElement watchList11 = driver.findElementByXPath("//android.widget.TextView[contains(@text,'"+string+"')]");
		watchList11.click();
		Thread.sleep(1000);
		
		
	} catch (Exception e) {
		
		swipeUpUntilVisibleElement("//android.widget.TextView[contains(@text,'"+string+"')]", 4);
		visibleScrollAndTap(By.xpath("//android.widget.TextView[contains(@text,'"+string+"')]"));
		
//		WebElement watchList11 = driver.findElementByXPath("//android.widget.TextView[contains(@text,'"+string+"')]");
//		watchList11.click();
		Thread.sleep(1000);
		
		
	}
	
	
	WebElement filter1 = driver.findElementByXPath("(//android.webkit.WebView[contains(@text,'Analysis')]//descendant::android.widget.TextView)[1]");
	filter1.click();
	Thread.sleep(1000);
	
	Thread.sleep(1000);
	
}

@When("User Click The Trading View Option")
public void user_click_the_trading_view_option() throws InterruptedException {
    
	Thread.sleep(1000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	WebElement trade = driver.findElementByXPath("//android.view.View[contains(@text,'Analysis')]/descendant::android.widget.TextView[1]");
	trade.click();
	Thread.sleep(3000);
	
	WebElement back = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'Share')]/preceding-sibling::android.widget.ImageView");
	back.click();
	Thread.sleep(3000);
	
	
	Thread.sleep(1000);
	
}
	
@When("User Click The Analysis Page")
public void user_click_the_analysis_page() throws InterruptedException {
    
	Thread.sleep(1000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	WebElement watchList11 = driver.findElementByXPath("//android.view.View[contains(@content-desc,'ANALYSIS')]");
	watchList11.click();
	
	
	Thread.sleep(1000);
	
	
}

@When("User Seleck The {string} Value to {string} in Alert Page")
public void user_seleck_the_value_to_in_alert_page(String string, String string2) throws InterruptedException, AWTException {
    
	Thread.sleep(1000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	WebElement watchList11 = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'Share')]//parent::android.view.View");
	String text = watchList11.getAttribute("contentDescription");
	System.out.println(text);
	Thread.sleep(1000);
	
	String[] parts = text.split("\n");

	if (parts.length > 1) {
	    String values = parts[1].trim().split(" ")[0]; 
	    System.out.println("Stock Value : " + values);
	    
	    String value = values.replaceAll("[^0-9.]", "");
	    
	    Thread.sleep(1000);
	    
	    switch (string2) {
	    
		case "Greater than":
			
			double d1 = Double.parseDouble(value);
		    double d2 = Double.parseDouble(string);
		    
		    double d3=d1+d2;

		 String newString = String.valueOf(d3);
		 
		 Thread.sleep(1000);
		    
		    WebElement alert = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'Set Alert')]");
			alert.click();
			Thread.sleep(1000);
			
			WebElement alert1 = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'"+string2+"')]");
			alert1.click();
			Thread.sleep(1000);
			
			WebElement textValue = driver.findElementByXPath("//android.widget.EditText");
			textValue.click();
			Thread.sleep(1000);
			textValue.sendKeys(newString);
			Thread.sleep(1000);
			
			Robot s=new Robot();
			s.keyPress(KeyEvent.VK_ENTER);
			s.keyRelease(KeyEvent.VK_ENTER);
			
			
			WebElement save = driver.findElementByXPath("//android.widget.Button[contains(@content-desc,'Save')]");
			save.click();
			
			break;
			
        case "Less than":
			
			double s1 = Double.parseDouble(value);
		    double s2 = Double.parseDouble(string);
		    
		    double s3=s1+s2;

		 String newString1 = String.valueOf(s3);
		 
		 Thread.sleep(1000);
		    
		    WebElement alerts1 = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'Set Alert')]");
			alerts1.click();
			Thread.sleep(1000);
			
			WebElement alert11 = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'"+string2+"')]");
			alert11.click();
			Thread.sleep(1000);
			
			WebElement textValue1 = driver.findElementByXPath("//android.widget.EditText");
			textValue1.click();
			Thread.sleep(1000);
			textValue1.sendKeys(newString1);
			Thread.sleep(1000);
			
			Robot ss1=new Robot();
			ss1.keyPress(KeyEvent.VK_ENTER);
			ss1.keyRelease(KeyEvent.VK_ENTER);
			
			
			WebElement save1 = driver.findElementByXPath("//android.widget.Button[contains(@content-desc,'Save')]");
			save1.click();
			
			break;

		default:
			break;
		}
	    
	    
	    
	
		Thread.sleep(1000);
		
		try {
			
			WebElement popup = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'Alert added successuly')]");
			
			if (popup.isDisplayed()) {
				
				WebElement close = driver.findElementByXPath("//android.widget.Button[contains(@content-desc,'CLOSE')]");
				close.click();
				
				Thread.sleep(1000);
				
				WebElement close1 = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'Share')]/preceding-sibling::android.widget.ImageView");
				close1.click();
				
				Thread.sleep(1000);
				
				WebElement clear = driver.findElementByXPath("(//android.view.View[@content-desc='ALL']//parent::android.view.View//parent::android.view.View//child::android.widget.ImageView)[1]");
				clear.click();
				
			}
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		
		Thread.sleep(1000);
		
		
	    
	    
	} else {
	    System.err.println("Stock Text Value : " + text);
	    
	    Thread.sleep(1000);
		
		WebElement close1 = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'Share')]/preceding-sibling::android.widget.ImageView");
		close1.click();
		
		Thread.sleep(1000);
		
		WebElement clear = driver.findElementByXPath("(//android.view.View[@content-desc='ALL']//parent::android.view.View//parent::android.view.View//child::android.widget.ImageView)[1]");
		clear.click();
	}
	
	Thread.sleep(1000);
	
}


@When("User Select The {string} stock for {string} to The Market WatchList")
public void user_select_the_stock_for_to_the_market_watch_list(String string, String string2) throws InterruptedException {
   
	Thread.sleep(1000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	WebElement watchList11 = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'Search')]");
	watchList11.click();
	Thread.sleep(1000);
	
	WebElement watchList = driver.findElementByXPath("//android.widget.EditText");
	watchList.sendKeys(string);
	Thread.sleep(1000);
	
	WebElement stock = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'"+string2+"')])[1]");
	stock.click();
	Thread.sleep(1000);
	
	
}

@When("User Create a {string} Market WatchList")
public void user_create_a_market_watch_list(String string) throws InterruptedException {
    
	
	Thread.sleep(1000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	TouchAction<?> action = new TouchAction<>(driver);
	 action.tap(PointOption.point(1013, 331)).perform();

	
	WebElement confirm = driver.findElementByXPath("//android.widget.Button[contains(@content-desc,'CONFIRM')]");
	confirm.click();
	Thread.sleep(1000);
	
	WebElement watchList = driver.findElementByXPath("//android.widget.EditText");
	watchList.click();
	watchList.sendKeys(string);
	Thread.sleep(1000);
	
	WebElement create = driver.findElementByXPath("//android.widget.Button[contains(@content-desc,'Create')]");
	create.click();
	Thread.sleep(1000);
	
	
}

@When("User Search Any {string} Stocks")
public void user_search_any_stocks(String string) throws InterruptedException {
    
	Thread.sleep(1000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	WebElement watchList11 = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'Search')]");
	watchList11.click();
	Thread.sleep(1000);
	
	WebElement watchList = driver.findElementByXPath("//android.widget.EditText");
	watchList.sendKeys(string);
	Thread.sleep(1000);

	
}

@When("User Add and Remove {string} The Stock for {string}")
public void user_add_and_remove_the_stock_for(String string, String string2) throws InterruptedException {
   
	Thread.sleep(1000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	WebElement add = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'"+string2+"')])[1]//following-sibling::android.widget.ImageView");
	add.click();
	Thread.sleep(1000);
	
	WebElement back = driver.findElementByXPath("(//android.view.View[@content-desc='ALL']//parent::android.view.View//parent::android.view.View//child::android.widget.ImageView)[1]");
	back.click();
	Thread.sleep(1000);
	
	WebElement remove = driver.findElementByXPath("//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'"+string2+"')]");
	remove.click();
	Thread.sleep(1000);
	
	WebElement delete = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'"+string2+"')]//following-sibling::android.widget.ImageView)[4]");
	delete.click();
	
	Thread.sleep(1000);
	
}

@When("User Add and Remove {string} The Current Feature for {string}")
public void user_add_and_remove_the_current_feature_for(String string, String string2) throws InterruptedException {
    
	Thread.sleep(1000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	WebElement feature = driver.findElementByXPath("//android.view.View[contains(@content-desc,'FUTURES')]");
	feature.click();
	Thread.sleep(1000);
	
	LocalDate today = LocalDate.now();

	// Print current year
	int year = today.getYear();
	String lastTwo = String.valueOf(year).substring(2);
	//System.out.println("Year: " + year);

	// Print current month in 3 letters format (JAN, FEB...)
	String month = today.format(DateTimeFormatter.ofPattern("MMM")).toUpperCase();
	//System.out.println("Month: " + month);
	
	String s=""+string+""+lastTwo+""+month+"FUT";
	System.out.println(s);
	
	WebElement add = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+s+"') and contains(@content-desc,'"+string2+"')])[1]//following-sibling::android.widget.ImageView");
	add.click();
	Thread.sleep(1000);
	
	WebElement back = driver.findElementByXPath("(//android.view.View[@content-desc='ALL']//parent::android.view.View//parent::android.view.View//child::android.widget.ImageView)[1]");
	back.click();
	Thread.sleep(1000);
	
	try {
		
		if (string.equals("SENSEX")) {
			
			WebElement remove = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'"+string2+"')])[2]");
			remove.click();
			Thread.sleep(1000);
			
			
			WebElement delete = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'"+string2+"')]//following-sibling::android.widget.ImageView)[5]");
			delete.click();
			
		}
		
		else {
			
			WebElement remove = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'"+string2+"')])[1]");
			remove.click();
			Thread.sleep(1000);
			
			
			WebElement delete = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'"+string2+"')]//following-sibling::android.widget.ImageView)[4]");
			delete.click();
			
		}
		
		
	} catch (Exception e) {
		// TODO: handle exception
	}
	

	
	Thread.sleep(1000);
	
}


@When("User Add and Remove {string} The Current Options for {string}")
public void user_add_and_remove_the_current_options_for(String string, String string2) throws InterruptedException {
   
	Thread.sleep(1000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	WebElement feature = driver.findElementByXPath("//android.view.View[contains(@content-desc,'FUTURES')]");
	feature.click();
	Thread.sleep(1000);
	
	LocalDate today = LocalDate.now();

	// Print current year
	int year = today.getYear();
	String lastTwo = String.valueOf(year).substring(2);
	//System.out.println("Year: " + year);

	// Print current month in 3 letters format (JAN, FEB...)
	String month = today.format(DateTimeFormatter.ofPattern("MMM")).toUpperCase();
	//System.out.println("Month: " + month);
	
	String s=""+string+""+lastTwo+""+month+"FUT";
	System.out.println(s);
	
	WebElement add = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+s+"') and contains(@content-desc,'"+string2+"')])[1]//following-sibling::android.widget.ImageView");
	add.click();
	Thread.sleep(1000);
	
	WebElement back = driver.findElementByXPath("(//android.view.View[@content-desc='ALL']//parent::android.view.View//parent::android.view.View//child::android.widget.ImageView)[1]");
	back.click();
	Thread.sleep(1000);
	
	
	try {
		
		if (string.equals("SENSEX")) {
			
			WebElement remove = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'"+string2+"')])[2]");
			remove.click();
			Thread.sleep(1000);
			
			WebElement info = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'"+string2+"')]//following-sibling::android.widget.ImageView)[2]");
			info.click();
			Thread.sleep(1000);
			
		}
		
		else {
			
			WebElement remove = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'"+string2+"')])[1]");
			remove.click();
			Thread.sleep(1000);
			
			WebElement info = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'"+string2+"')]//following-sibling::android.widget.ImageView)[1]");
			info.click();
			Thread.sleep(1000);
			
		}
		
		
	} catch (Exception e) {
		// TODO: handle exception
	}
	
	
	
	
	switch (string) {
	
	case "NIFTY":
		
		WebElement watchList11 = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'Share')]//parent::android.view.View");
		String sf = watchList11.getAttribute("contentDescription");
		Thread.sleep(1000);
		
		String priceLine = sf.split("\n")[2];

		String price = priceLine.trim().split("\\s+")[0];
	
		    String value = price.replaceAll("[^0-9.]", "");
		    System.out.println(value);
	
		double doubleValue = Double.parseDouble(value);

		int intValues = (int) doubleValue;
		

		int roundedValue11;
		if (doubleValue % 50 > 0) {
		    roundedValue11 = ((intValues / 50) + 1) * 50; // Round up
		} else {
		    roundedValue11 = (intValues / 50) * 50; // Round down or stay as is
		}
		
		String purple11 = "\u001B[35m";

		System.out.println(purple11+"Nifty Current Strike Value: " + roundedValue11);
		
		WebElement f = driver.findElementByXPath("//android.view.View[contains(@content-desc,'F&O')]");
		f.click();
		Thread.sleep(1000);
		
		WebElement strike = driver.findElementByXPath("//android.view.View[contains(@content-desc,'"+roundedValue11+"')]");
		strike.click();
		Thread.sleep(1000);
		
		WebElement addS = driver.findElementByXPath("//android.view.View[contains(@content-desc,'Long press buy/sell')]/android.widget.ImageView[1]");
		addS.click();
		Thread.sleep(1000);
		
		WebElement close = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'Share')]/preceding-sibling::android.widget.ImageView");
		close.click();
		Thread.sleep(1000);
		
		WebElement stock = driver.findElementByXPath("//android.view.View[contains(@content-desc,'NIFTY') and contains(@content-desc,'W')]");
		stock.click();
		Thread.sleep(1000);
		
		WebElement delete = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'"+string2+"')]//following-sibling::android.widget.ImageView)[4]");
		delete.click();
		
		Thread.sleep(1000);
		
		
		break;
		
	case "SENSEX":
		
		WebElement watchList111 = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'Share')]//parent::android.view.View");
		String sf1 = watchList111.getAttribute("contentDescription");
		Thread.sleep(1000);
		
		String priceLine1 = sf1.split("\n")[2];

		String price1 = priceLine1.trim().split("\\s+")[0];
	
		    String value1 = price1.replaceAll("[^0-9.]", "");
		    System.out.println(value1);
	
		double doubleValue1 = Double.parseDouble(value1);

		int intValue1 = (int) doubleValue1;

		// Round to nearest 50, adjusting based on the fractional part
		int roundedValue111;
		if (doubleValue1 % 100 > 0) {
			roundedValue111 = ((intValue1 / 100) + 1) * 100; // Round up
		} else {
			roundedValue111 = (intValue1 / 100) * 100; // Round down or stay as is
		}
		
		
		String purple1 = "\u001B[35m";
		

		System.out.println(purple1+"Sensex Current Strike Value: " + roundedValue111);
		
		Thread.sleep(2000);
		
		WebElement f1 = driver.findElementByXPath("//android.view.View[contains(@content-desc,'F&O')]");
		f1.click();
		Thread.sleep(1000);
		
		WebElement strike1 = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'"+roundedValue111+"')]");
		strike1.click();
		Thread.sleep(1000);
		
		WebElement addS1 = driver.findElementByXPath("//android.view.View[contains(@content-desc,'Long press buy/sell')]/android.widget.ImageView[2]");
		addS1.click();
		Thread.sleep(1000);
		
		WebElement close1 = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'Share')]/preceding-sibling::android.widget.ImageView");
		close1.click();
		Thread.sleep(1000);
		
		WebElement stock1 = driver.findElementByXPath("//android.view.View[contains(@content-desc,'SENSEX') and contains(@content-desc,'W')]");
		stock1.click();
		Thread.sleep(1000);
		
		WebElement delete1 = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'"+string2+"')]//following-sibling::android.widget.ImageView)[5]");
		delete1.click();
		
		Thread.sleep(1000);
		
		
		break;
		
		
	case "MCX":
		
		WebElement jp = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'Share')]//parent::android.view.View");
		String d = jp.getAttribute("contentDescription");
		Thread.sleep(1000);
		
		String as = d.split("\n")[2];

		String dx = as.trim().split("\\s+")[0];
	
		    String z = dx.replaceAll("[^0-9.]", "");
		    System.out.println(z);
	
		double q = Double.parseDouble(z);

		int intValue11 = (int) q;

		// Round to nearest 50, adjusting based on the fractional part
		int e;
		if (q % 100 > 0) {
			e = ((intValue11 / 100) + 1) * 100; // Round up
		} else {
			e = (intValue11 / 100) * 100; // Round down or stay as is
		}
		
		
		String purple1e = "\u001B[35m";
		

		System.out.println(purple1e+"Sensex Current Strike Value: " + e);
		
		Thread.sleep(2000);
		
		WebElement l = driver.findElementByXPath("//android.view.View[contains(@content-desc,'F&O')]");
		l.click();
		Thread.sleep(1000);
		
		try {
			
			WebElement t = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'"+e+"')]");
			t.click();
			Thread.sleep(1000);
			
		} catch (Exception e2) {
			
			WebElement t = driver.findElementByXPath("//android.view.View[contains(@content-desc,'"+e+"')]");
			t.click();
			Thread.sleep(1000);
		}
		
		
		WebElement fc = driver.findElementByXPath("//android.view.View[contains(@content-desc,'Long press buy/sell')]/android.widget.ImageView[1]");
		fc.click();
		Thread.sleep(1000);
		
		WebElement qq = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'Share')]/preceding-sibling::android.widget.ImageView");
		qq.click();
		Thread.sleep(1000);
		
		WebElement ww = driver.findElementByXPath("//android.view.View[contains(@content-desc,'MCX') and contains(@content-desc,'"+e+"')]");
		ww.click();
		Thread.sleep(1000);
		
		WebElement wwe = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'"+string2+"')]//following-sibling::android.widget.ImageView)[4]");
		wwe.click();
		
		Thread.sleep(1000);
		
		
		break;

	default:
		break;
	}
	
	
}


@When("User Long Press {string} Market WatchList to ReName {string}")
public void user_long_press_market_watch_list_to_re_name(String string, String string2) throws InterruptedException {
    
	Thread.sleep(1000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	WebElement el = driver.findElement(By.xpath("//android.view.View[contains(@content-desc,'"+string+"')]"));

    // Perform long press
    new TouchAction<>(driver)
        .longPress(longPressOptions()
            .withElement(element(el))
            .withDuration(Duration.ofSeconds(2)))
        .release()
        .perform();
    Thread.sleep(1000);
    
    WebElement elementByXPath11 = driver.findElementByXPath("//android.view.View[contains(@content-desc,'Rename')]");
    elementByXPath11.click();
    Thread.sleep(1000);

    WebElement rename = driver.findElementByXPath("//android.widget.EditText[contains(@text,'Automation')]");
    rename.click();
    Thread.sleep(1000);
    rename.clear();
    Thread.sleep(1000);
    rename.sendKeys(string2);
    Thread.sleep(1000);
    
    WebElement save = driver.findElementByXPath("//android.widget.Button[contains(@content-desc,'Save')]");
	save.click();
	Thread.sleep(1000);
	
	WebElement yes = driver.findElementByXPath("//android.widget.Button[contains(@content-desc,'YES')]");
	yes.click();
	Thread.sleep(1000);
	
	
}



@When("User Long Press {string} Market WatchList to Delete")
public void user_long_press_market_watch_list_to_delete(String string) throws InterruptedException {
    
	Thread.sleep(1000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	WebElement el = driver.findElement(By.xpath("//android.view.View[contains(@content-desc,'"+string+"')]"));

    // Perform long press
    new TouchAction<>(driver)
        .longPress(longPressOptions()
            .withElement(element(el))
            .withDuration(Duration.ofSeconds(2)))
        .release()
        .perform();
    Thread.sleep(1000);
    
    WebElement elementByXPath11 = driver.findElementByXPath("//android.view.View[contains(@content-desc,'Delete')]");
    elementByXPath11.click();
    Thread.sleep(1000);
	
	WebElement yes = driver.findElementByXPath("//android.widget.Button[contains(@content-desc,'YES')]");
	yes.click();
	Thread.sleep(1000);
	
}

@When("User Select {string} The Current Feature and Info Open")
public void user_select_the_current_feature_and_info_open(String string) throws InterruptedException {
   
	Thread.sleep(1000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	try {
		
		String currentMonth = LocalDate.now()
                .getMonth()
                .getDisplayName(TextStyle.SHORT, Locale.ENGLISH);
		
		WebElement date = driver.findElementByXPath("//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc, '"+currentMonth+"')]");
		date.click();
		Thread.sleep(1000);
		
		WebElement date1 = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc, '"+currentMonth+"')]//following-sibling::android.widget.ImageView)[1]");
		date1.click();
		Thread.sleep(1000);
		
	} catch (Exception e) {
		
		String nextMonth = LocalDate.now()
                .plusMonths(1)
                .getMonth()
                .getDisplayName(TextStyle.SHORT, Locale.ENGLISH);
		
		
		WebElement date = driver.findElementByXPath("//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc, '"+nextMonth+"')]");
		date.click();
		Thread.sleep(1000);
		
		WebElement date1 = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc, '"+nextMonth+"')]//following-sibling::android.widget.ImageView)[1]");
		date1.click();
		Thread.sleep(1000);
		
	}
	
	
	
	Thread.sleep(1000);
	
}

@When("User Click The F&O Options")
public void user_click_the_f_o_options() throws InterruptedException {
    
	Thread.sleep(1000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	
	WebElement f = driver.findElementByXPath("//android.view.View[contains(@content-desc,'F&O')]");
	f.click();
	
	
	Thread.sleep(1000);
	
}

@When("User Click The OI Options")
public void user_click_the_oi_options() throws InterruptedException, IOException {
   
	Thread.sleep(1000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	WebElement oi = driver.findElementByXPath("//android.view.View[contains(@content-desc,'OI')]");
	oi.click();
	
	Thread.sleep(1000);
	
	try {
      
        String timestamp = LocalDateTime.now()
                            .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        String path = "D:\\Project\\Mobile_Test\\Images\\OI_" + timestamp + ".png";
        File dest = new File(path);

        dest.getParentFile().mkdirs();

        FileUtils.copyFile(src, dest);

        System.out.println("Screenshot saved: " + dest.getAbsolutePath());

    } catch (Exception e) {
        System.out.println("Screenshot error: " );
      
    }


	
	Thread.sleep(1000);
	
}

@When("User Click The Greeks Options")
public void user_click_the_greeks_options() throws InterruptedException, IOException {
	
	Thread.sleep(1000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	WebElement greeks = driver.findElementByXPath("//android.view.View[contains(@content-desc,'Greeks')]");
	greeks.click();
	
	Thread.sleep(1000);
	
	try {
	      
        String timestamp = LocalDateTime.now()
                            .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        String path = "D:\\Project\\Mobile_Test\\Images\\Greeks_" + timestamp + ".png";
        File dest = new File(path);

        dest.getParentFile().mkdirs();

        FileUtils.copyFile(src, dest);

        System.out.println("Screenshot saved: " + dest.getAbsolutePath());

    } catch (Exception e) {
        System.out.println("Screenshot error: " );
      
    }
	
	Thread.sleep(1000);
	
}

@When("User Click The LTP Options")
public void user_click_the_ltp_options() throws InterruptedException, IOException {
    
	Thread.sleep(1000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	WebElement ltp = driver.findElementByXPath("//android.view.View[@content-desc='LTP']");
	ltp.click();
	
	Thread.sleep(1000);
	
	try {
	      
        String timestamp = LocalDateTime.now()
                            .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        String path = "D:\\Project\\Mobile_Test\\Images\\LTP_" + timestamp + ".png";
        File dest = new File(path);

        dest.getParentFile().mkdirs();

        FileUtils.copyFile(src, dest);

        System.out.println("Screenshot saved: " + dest.getAbsolutePath());

    } catch (Exception e) {
        System.out.println("Screenshot error: " );
      
    }
	
	Thread.sleep(1000);
	
}

@When("User Select Current Sport to Add\\/save the Strategy Builder")
public void user_select_current_sport_to_add_save_the_strategy_builder() throws InterruptedException {
    
	Thread.sleep(1000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	WebElement watchList111 = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'Share')]//parent::android.view.View");
	String sf1 = watchList111.getAttribute("contentDescription");
	Thread.sleep(1000);
	
	System.out.println(watchList111);
	String priceLine1 = sf1.split("\n")[2];

	String price1 = priceLine1.trim().split("\\s+")[0];

	    String value1 = price1.replaceAll("[^0-9.]", "");
	    System.out.println(value1);

	double doubleValue1 = Double.parseDouble(value1);

	int intValue1 = (int) doubleValue1;

	// Round to nearest 50, adjusting based on the fractional part
	int roundedValue111;
	if (doubleValue1 % 100 > 0) {
		roundedValue111 = ((intValue1 / 100) + 1) * 100; // Round up
	} else {
		roundedValue111 = (intValue1 / 100) * 100; // Round down or stay as is
	}
	
	
	String purple1 = "\u001B[35m";
	

	System.out.println(purple1+"Sensex Current Strike Value: " + roundedValue111);
	
	Thread.sleep(1000);
	WebElement strike = driver.findElementByXPath("//android.view.View[contains(@content-desc,'"+roundedValue111+"')]");
	strike.click();
	
	Thread.sleep(1000);
	WebElement buy = driver.findElement(By.xpath("(//android.view.View[@content-desc='B'])[1]"));

    new TouchAction<>(driver)
        .longPress(longPressOptions()
            .withElement(element(buy))
            .withDuration(Duration.ofSeconds(2)))
        .release()
        .perform();
    Thread.sleep(1000);
    
    WebElement sell = driver.findElement(By.xpath("(//android.view.View[@content-desc='S'])[2]"));

    new TouchAction<>(driver)
        .longPress(longPressOptions()
            .withElement(element(sell))
            .withDuration(Duration.ofSeconds(2)))
        .release()
        .perform();
    Thread.sleep(1000);
    
	WebElement continue1 = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'Continue')]");
	continue1.click();
	
	Thread.sleep(1000);
	
	WebElement delivery = driver.findElementByXPath("//android.view.View[contains(@text,'Toggle')]");
	delivery.click();
	
	Thread.sleep(1000);
	
	 TouchAction<?> action = new TouchAction<>(driver);
	 action.tap(PointOption.point(312, 355)).perform();
	 
	 String timestamp = LocalDateTime.now()
             .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
	 
	 WebElement textvalue = driver.findElementByXPath("//android.widget.EditText");
		textvalue.click();
		Thread.sleep(1000);
		textvalue.sendKeys("Testing - "+timestamp);
		Thread.sleep(1000);
	
		
		 WebElement addstratege = driver.findElementByXPath("//android.widget.Button[@content-desc='Add Strategy']");
			addstratege.click();
			Thread.sleep(1000);
	
	
}

@When("User Click The Place Order")
public void user_click_the_place_order() throws InterruptedException {
   
	Thread.sleep(1000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	 TouchAction<?> action = new TouchAction<>(driver);
	 action.tap(PointOption.point(925, 355)).perform();
	
		Thread.sleep(1000);
		
		WebElement delivery = driver.findElementByXPath("//android.widget.Button[@text='YES']");
		delivery.click();
		Thread.sleep(1000);
		
		try {
			
			WebElement ok = driver.findElementByXPath("//android.widget.Button[@text='OK']");
			ok.click();
			Thread.sleep(1000);
			
			WebElement back = driver.findElementByXPath("//android.view.View[contains(@content-desc,'Strategy Builder')]//preceding-sibling::android.widget.ImageView");
			back.click();
			Thread.sleep(1000);
			
			WebElement back1 = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'BANKNIFTY')]//following-sibling::android.widget.ImageView)[1]");
			back1.click();
			Thread.sleep(1000);
			
			WebElement back11 = driver.findElementByXPath("(//android.view.View[@content-desc='ALL']//parent::android.view.View//parent::android.view.View//child::android.widget.ImageView)[1]");
			back11.click();
			Thread.sleep(1000);
			
		} catch (Exception e) {
			
			WebElement back = driver.findElementByXPath("//android.view.View[contains(@content-desc,'Strategy Builder')]//preceding-sibling::android.widget.ImageView");
			back.click();
			Thread.sleep(1000);
			
			WebElement back1 = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'BANKNIFTY')]//following-sibling::android.widget.ImageView)[1]");
			back1.click();
			Thread.sleep(1000);
			
			WebElement back11 = driver.findElementByXPath("(//android.view.View[@content-desc='ALL']//parent::android.view.View//parent::android.view.View//child::android.widget.ImageView)[1]");
			back11.click();
			Thread.sleep(1000);
			
		}
		
	
	Thread.sleep(1000);
	
}

@When("User Market WatchList {string} Add The Any Stock")
public void user_market_watch_list_add_the_any_stock(String string) throws InterruptedException {
    
	Thread.sleep(1000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	
	
	Thread.sleep(1000);
	
}

@When("User Select The {string} Stock and Add The Basket {string}")
public void user_select_the_stock_and_add_the_basket(String string, String string2) throws InterruptedException {
    
	Thread.sleep(1000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	
	swipeUntilVisible(By.xpath("//android.view.View[contains(@content-desc, '"+string+"')]"),2);
	
	WebElement element = driver.findElementByXPath("(//android.view.View[contains(@content-desc, '"+string+"')])[1]");
	
	        if (element.isDisplayed()) {
	            element.click();
	            String purple = "\u001B[35m";
	            System.out.println(purple+"Element clicked successfully.");
	        } else {
	            System.out.println("Element not visible after scrolling.");
	        }

	
	String attribute = element.getAttribute("contentDescription");
	System.out.println(attribute);

	driver.findElementByXPath("//android.view.View[@content-desc='B']").click();
	Thread.sleep(1000);
	
	WebElement basket = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'Basket')]");
	basket.click();
	Thread.sleep(1000);
	
	WebElement add = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'"+string2+"')]");
	add.click();
	Thread.sleep(1000);
	
	WebElement confirm = driver.findElementByXPath("//android.widget.Button[@content-desc='CONFIRM']");
	confirm.click();
	Thread.sleep(1000);
	
	
	try {
		
		WebElement popup = driver.findElementByXPath("//android.view.View[contains(@content-desc,'Your order has been successfully')]");
		
		if (popup.isDisplayed()) {
			
			System.out.println("");
			
			WebElement close = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'Added to basket')]//following-sibling::android.widget.ImageView)[1]");
			close.click();
			Thread.sleep(1000);
			
		}
		
	} catch (Exception e) {
		// TODO: handle exception
	}
	
	
	
	Thread.sleep(1000);
	
}

@When("User Click The {string} Options in Order Placing")
public void user_click_the_options_in_order_placing(String string) throws InterruptedException {
    
	Thread.sleep(1000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	WebElement close = driver.findElementByXPath("//android.view.View[@content-desc='"+string+"']");
	close.click();
	Thread.sleep(1000);
	
	
}

@When("User Click The Delivery Options")
public void user_click_the_delivery_options() throws InterruptedException {
	
	Thread.sleep(1000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	WebElement close = driver.findElementByXPath("//android.view.View[@content-desc='Delivery']");
	close.click();
	Thread.sleep(1000);
	
   
}

@When("User Click The {string} Options in Activity Page")
public void user_click_the_options_in_activity_page(String string) throws InterruptedException {
   
	Thread.sleep(1000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	WebElement close = driver.findElementByXPath("//android.widget.Button[@content-desc='"+string+"']");
	close.click();
	Thread.sleep(1000);
	
	WebElement close1 = driver.findElementByXPath("//android.view.View[@content-desc='PROCEED']");
	close1.click();
	Thread.sleep(1000);
	
	try {
		
		WebElement pop = driver.findElementByXPath("//android.view.View[@content-desc='PROCEED']");
		Thread.sleep(1000);
		
		if (pop.isDisplayed()) {
			
			 TouchAction<?> action = new TouchAction<>(driver);
			 action.tap(PointOption.point(533, 1507)).perform();
			 
			 WebElement back = driver.findElementByXPath("//android.view.View[contains(@content-desc,'Available Margin')]/android.widget.ImageView[1]");
				back.click();
				Thread.sleep(1000);
			
		}
		
		
	} catch (Exception e) {
		// TODO: handle exception
	}
	
	Thread.sleep(1000);
	
}

@When("User Select The Position Page and Take The ScreenShort")
public void user_select_the_position_page_and_take_the_screen_short() throws InterruptedException {
  
	Thread.sleep(1000);
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
	WebElement position = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'POSITION')]");
	position.click();
	Thread.sleep(1000);
	
	try {
	      
        String timestamp = LocalDateTime.now()
                            .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        String path = "D:\\Project\\Mobile_Test\\Images\\Position_Page" + timestamp + ".png";
        File dest = new File(path);

        dest.getParentFile().mkdirs();

        FileUtils.copyFile(src, dest);

        System.out.println("Screenshot saved: " + dest.getAbsolutePath());

    } catch (Exception e) {
        System.out.println("Screenshot error: " );
      
    }
	
	
	
}









	
	
}
