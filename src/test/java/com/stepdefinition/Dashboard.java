package com.stepdefinition;

import java.time.Duration;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import com.baseclass.BaseClass;

import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class Dashboard extends BaseClass {
	
	@When("User Search Any {string} default market watchlist")
	public void user_search_any_default_market_watchlist(String string) throws InterruptedException {
	    
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		
		try {
			
			WebElement watchList11 = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"')])[2]");
			watchList11.click();
			Thread.sleep(1000);
			
		} catch (Exception e) {
			
			WebElement watchList11 = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"')])[1]");
			watchList11.click();
			Thread.sleep(1000);
		}
		
		
		
	}

	@When("User Open The {string} to NSE Info Option for Buy")
	public void user_open_the_to_nse_info_option_for_buy(String string) throws InterruptedException {
	    
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
//		WebElement watchList11 = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'NSE')])[1]");
//		watchList11.click();
		
		visibleScrollAndTap(By.xpath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'NSE')])[1]"));
		
		WebElement info = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'NSE')]//following-sibling::android.widget.ImageView)[1]");
		info.click();

		WebElement buy = driver.findElementByXPath("//android.view.View[@content-desc='Buy']");
		buy.click();
		
		WebElement delivery = driver.findElementByXPath("//android.view.View[@content-desc='Delivery']");
		delivery.click();
		
		WebElement stockname = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'NSE')])[1]");
		String s = stockname.getAttribute("contentDescription");
		
		String marginRequired = "Margin required : " +
		        s.split("Margin required :")[1].split("\n")[0].replace(",", "").trim();

		String availableMargin = "Available Margin : " +
		        s.split("Available Margin :")[1].trim();
		
		String r = "\u001B[31m";
		
		if (marginRequired.equals("0")) {

			System.err.println(r+"Stock which displays a Margin value as 0, which is a failed validation case.");

		} else {
			String blue = "\u001B[34m";
			System.out.println(blue+marginRequired);
			System.out.println(blue + "Margin value is correctly displayed on the screen");

		}
		
		
		System.out.println(availableMargin);
		
		WebElement back = driver.findElementByXPath("//android.view.View[contains(@content-desc,'"+string+"')]/android.widget.ImageView[1]");
		back.click();
		
		
	}

	@When("User Open The {string} to NSE Info Option for Sell")
	public void user_open_the_to_nse_info_option_for_sell(String string) throws InterruptedException {
		
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		WebElement watchList11 = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'NSE')])[1]");
		watchList11.click();
		
		//visibleScrollAndTap(By.xpath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'NSE')])[1]"));
		
		WebElement info = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'NSE')]//following-sibling::android.widget.ImageView)[1]");
		info.click();

		WebElement buy = driver.findElementByXPath("//android.view.View[@content-desc='Sell']");
		buy.click();
		
		WebElement delivery = driver.findElementByXPath("//android.view.View[@content-desc='Delivery']");
		delivery.click();
		
		String r = "\u001B[31m";
		
		WebElement stockname = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'NSE')])[1]");
		String s = stockname.getAttribute("contentDescription");
		
		String marginRequired = "Margin required : " +
		        s.split("Margin required :")[1].split("\n")[0].replace(",", "").trim();

		String availableMargin = "Available Margin : " +
		        s.split("Available Margin :")[1].trim();
		
		if (marginRequired.equals("0")) {

			System.err.println(r+"Stock which displays a Margin value as 0, which is a failed validation case.");

		} else {
			String blue = "\u001B[34m";
			System.out.println(blue+marginRequired);
			System.out.println(blue + "Margin value is correctly displayed on the screen");

		}
		
		
		System.out.println(availableMargin);
		
		WebElement back = driver.findElementByXPath("//android.view.View[contains(@content-desc,'"+string+"')]/android.widget.ImageView[1]");
		back.click();
		
	}

	@When("User Open The {string} to BSE Info Option for Buy")
	public void user_open_the_to_bse_info_option_for_buy(String string) throws InterruptedException {
	    
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
//		WebElement watchList11 = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'NSE')])[1]");
//		watchList11.click();
		
		visibleScrollAndTap(By.xpath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'BSE')])[1]"));
		
		WebElement info = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'BSE')]//following-sibling::android.widget.ImageView)[1]");
		info.click();

		WebElement buy = driver.findElementByXPath("//android.view.View[@content-desc='Buy']");
		buy.click();
		
		WebElement delivery = driver.findElementByXPath("//android.view.View[@content-desc='Delivery']");
		delivery.click();
		
		WebElement stockname = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'BSE')])[1]");
		String s = stockname.getAttribute("contentDescription");
		
		String marginRequired = "Margin required : " +
		        s.split("Margin required :")[1].split("\n")[0].replace(",", "").trim();

		String availableMargin = "Available Margin : " +
		        s.split("Available Margin :")[1].trim();
		
		String r = "\u001B[31m";
		
		if (marginRequired.equals("0")) {

			System.err.println(r+"Stock which displays a Margin value as 0, which is a failed validation case.");

		} else {
			String blue = "\u001B[34m";
			System.out.println(blue+marginRequired);
			System.out.println(blue + "Margin value is correctly displayed on the screen");

		}
		
		
		System.out.println(availableMargin);
		
		WebElement back = driver.findElementByXPath("//android.view.View[contains(@content-desc,'"+string+"')]/android.widget.ImageView[1]");
		back.click();
		
	}

	@When("User Open The {string} to BSE Info Option for Sell")
	public void user_open_the_to_bse_info_option_for_sell(String string) throws InterruptedException {
	  
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		WebElement watchList11 = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'BSE')])[1]");
		watchList11.click();
		
		//visibleScrollAndTap(By.xpath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'NSE')])[1]"));
		
		WebElement info = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'BSE')]//following-sibling::android.widget.ImageView)[1]");
		info.click();

		WebElement buy = driver.findElementByXPath("//android.view.View[@content-desc='Sell']");
		buy.click();
		
		WebElement delivery = driver.findElementByXPath("//android.view.View[@content-desc='Delivery']");
		delivery.click();
		
		String r = "\u001B[31m";
		
		WebElement stockname = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'BSE')])[1]");
		String s = stockname.getAttribute("contentDescription");
		
		String marginRequired = "Margin required : " +
		        s.split("Margin required :")[1].split("\n")[0].replace(",", "").trim();

		String availableMargin = "Available Margin : " +
		        s.split("Available Margin :")[1].trim();
		
		if (marginRequired.equals("0")) {

			System.err.println(r+"Stock which displays a Margin value as 0, which is a failed validation case.");

		} else {
			String blue = "\u001B[34m";
			System.out.println(blue+marginRequired);
			System.out.println(blue + "Margin value is correctly displayed on the screen");

		}
		
		
		System.out.println(availableMargin);
		
		WebElement back = driver.findElementByXPath("//android.view.View[contains(@content-desc,'"+string+"')]/android.widget.ImageView[1]");
		back.click();
		
	}
	
	
	@When("User Search The {string} Current Feature {string} Option for Buy")
	public void user_search_the_current_feature_option_for_buy(String string, String string2) throws InterruptedException {
	    
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		WebElement watchList11 = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'Search')]");
		watchList11.click();
		
		WebElement watchList111 = driver.findElementByXPath("//android.widget.EditText");
		watchList111.click();
		watchList111.clear();
		watchList111.sendKeys(string);
		
		Thread.sleep(1000);
		WebElement watchList1111 = driver.findElementByXPath("//android.view.View[contains(@content-desc,'FUTURES')]");
		watchList1111.click();
		
		visibleScrollAndTap(By.xpath("(//android.view.View[contains(@content-desc,'"+string+"2') and contains(@content-desc,'"+string2+"')])[1]"));
		

		WebElement buy = driver.findElementByXPath("//android.view.View[@content-desc='Buy']");
		buy.click();
		
		WebElement delivery = driver.findElementByXPath("//android.view.View[@content-desc='Delivery']");
		delivery.click();
		
		WebElement stockname = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'"+string2+"')])[1]");
		String s = stockname.getAttribute("contentDescription");
		
		String marginRequired = "Margin required : " +
		        s.split("Margin required :")[1].split("\n")[0].replace(",", "").trim();

		String availableMargin = "Available Margin : " +
		        s.split("Available Margin :")[1].trim();
		
		String r = "\u001B[31m";
		
		if (marginRequired.equals("0")) {

			System.err.println(r+"Stock which displays a Margin value as 0, which is a failed validation case.");

		} else {
			String blue = "\u001B[34m";
			System.out.println(blue+marginRequired);
			System.out.println(blue + "Margin value is correctly displayed on the screen");

		}
		
		
		System.out.println(availableMargin);
		
		WebElement back = driver.findElementByXPath("//android.view.View[contains(@content-desc,'"+string+"')]/android.widget.ImageView[1]");
		back.click();
		
		
		
	}

	@When("User Search The {string} Current Feature {string} Option for Sell")
	public void user_search_the_current_feature_option_for_sell(String string, String string2) throws InterruptedException {
	    
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		WebElement watchList11 = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'Search')]");
		watchList11.click();
		
		WebElement watchList111 = driver.findElementByXPath("//android.widget.EditText");
		watchList111.click();
		watchList111.clear();
		watchList111.sendKeys(string);
		
		Thread.sleep(1000);
		WebElement watchList1111 = driver.findElementByXPath("//android.view.View[contains(@content-desc,'FUTURES')]");
		watchList1111.click();
		
		visibleScrollAndTap(By.xpath("(//android.view.View[contains(@content-desc,'"+string+"2') and contains(@content-desc,'"+string2+"')])[1]"));
		

		WebElement buy = driver.findElementByXPath("//android.view.View[@content-desc='Sell']");
		buy.click();
		
		WebElement delivery = driver.findElementByXPath("//android.view.View[@content-desc='Delivery']");
		delivery.click();
		
		WebElement stockname = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"') and contains(@content-desc,'"+string2+"')])[1]");
		String s = stockname.getAttribute("contentDescription");
		
		String marginRequired = "Margin required : " +
		        s.split("Margin required :")[1].split("\n")[0].replace(",", "").trim();

		String availableMargin = "Available Margin : " +
		        s.split("Available Margin :")[1].trim();
		
		String r = "\u001B[31m";
		
		if (marginRequired.equals("0")) {

			System.err.println(r+"Stock which displays a Margin value as 0, which is a failed validation case.");

		} else {
			String blue = "\u001B[34m";
			System.out.println(blue+marginRequired);
			System.out.println(blue + "Margin value is correctly displayed on the screen");

		}
		
		
		System.out.println(availableMargin);
		
		WebElement back = driver.findElementByXPath("//android.view.View[contains(@content-desc,'"+string+"')]/android.widget.ImageView[1]");
		back.click();
		
	}

	
	
	@Given("User Check The {string} Default MarketWatch {string} List")
	public void user_check_the_default_market_watch_list(String string, String string2) throws InterruptedException {
	   
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		switch (string) {
		case "NIFTY":
			
			
			WebElement nifty = driver.findElementByXPath("(//android.widget.HorizontalScrollView//child::android.view.View[contains(@content-desc,'NIFTY')])[1]");
			nifty.click();
			

			Set<String> stockSet = new LinkedHashSet<>();
		    Dimension size = driver.manage().window().getSize();

		    int startX = size.width / 2;
		    int startY = (int) (size.height * 0.75);
		    int endY   = (int) (size.height * 0.35);

		    boolean endReached = false;
		    String lastPageSource = "";

		    while (!endReached) {

		        // 1️⃣ Capture visible elements
		        List elements = driver.findElementsByXPath("//android.view.View[contains(@content-desc,'EQ') and contains(@content-desc,'NSE')]");

		        for (Object el : elements) {
		        	
		        	String s = ((WebElement) el).getAttribute("contentDescription");
		            stockSet.add(s);
		            
		        }

		        // 2️⃣ Scroll using TouchAction alternative (W3C swipe)
		        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		        Sequence swipe = new Sequence(finger, 1);

		        swipe.addAction(finger.createPointerMove(Duration.ZERO,
		                PointerInput.Origin.viewport(), startX, startY));
		        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		        swipe.addAction(finger.createPointerMove(Duration.ofMillis(800),
		                PointerInput.Origin.viewport(), startX, endY));
		        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		        ((AppiumDriver) driver).perform(Collections.singletonList(swipe));

		        Thread.sleep(2000);

		        // 3️⃣ Detect bottom of page
		        String currentPageSource = driver.getPageSource();
		        if (currentPageSource.equals(lastPageSource)) {
		            endReached = true;
		        }
		        lastPageSource = currentPageSource;
		    }

		   // System.out.println("Total Unique Stocks: " + stockSet.size());

		    if (stockSet.size() == 50) {
		    	
		    	String purple = "\u001B[35m";
		        System.out.println(purple+"Correct – All Stocks Loaded in Nifty");
		        
		    } else {
		    	
		    	String red = "\u001B[31m";
		        System.out.println(red+"NIFTY Stocks Count Mismatch: " + stockSet.size());
		    }
			
			break;
			
		
			case "SENSEX":
				
				
				WebElement sensex = driver.findElementByXPath("(//android.widget.HorizontalScrollView//child::android.view.View[contains(@content-desc,'SENSEX')])[1]");
				sensex.click();
				

				Set<String> stockSet1 = new LinkedHashSet<>();
			    Dimension size1 = driver.manage().window().getSize();

			    int startX1 = size1.width / 2;
			    int startY1 = (int) (size1.height * 0.75);
			    int endY1   = (int) (size1.height * 0.35);

			    boolean endReached1 = false;
			    String lastPageSource1 = "";

			    while (!endReached1) {

			        // 1️⃣ Capture visible elements
			        List elements = driver.findElementsByXPath("//android.view.View[contains(@content-desc,'A') and contains(@content-desc,'BSE')]");

			        for (Object el : elements) {
			        	
			        	String s = ((WebElement) el).getAttribute("contentDescription");
			            stockSet1.add(s);
			        }

			        // 2️⃣ Scroll using TouchAction alternative (W3C swipe)
			        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
			        Sequence swipe = new Sequence(finger, 1);

			        swipe.addAction(finger.createPointerMove(Duration.ZERO,
			                PointerInput.Origin.viewport(), startX1, startY1));
			        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
			        swipe.addAction(finger.createPointerMove(Duration.ofMillis(800),
			                PointerInput.Origin.viewport(), startX1, endY1));
			        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

			        ((AppiumDriver) driver).perform(Collections.singletonList(swipe));

			        Thread.sleep(2000);

			        // 3️⃣ Detect bottom of page
			        String currentPageSource = driver.getPageSource();
			        if (currentPageSource.equals(lastPageSource1)) {
			            endReached1 = true;
			        }
			        lastPageSource1 = currentPageSource;
			    }

			   // System.out.println("Total Unique Stocks: " + stockSet.size());

			    if (stockSet1.size() == 31) {
			    	
			    	String purple = "\u001B[35m";
			        System.out.println(purple+"Correct – All Stocks Loaded in Sensex");
			        
			    } else {
			    	
			    	String red = "\u001B[31m";
			        System.out.println(red+"SENSEX Stocks Count Mismatch: " + stockSet1.size());
			    }
				
				break;
				
            case "BANKNIFTY":
				
				
				WebElement bank = driver.findElementByXPath("(//android.widget.HorizontalScrollView//child::android.view.View[contains(@content-desc,'BANKNIFTY')])[1]");
				bank.click();
				

				Set<String> stockSet11 = new LinkedHashSet<>();
			    Dimension size11 = driver.manage().window().getSize();

			    int startX11 = size11.width / 2;
			    int startY11 = (int) (size11.height * 0.75);
			    int endY11   = (int) (size11.height * 0.35);

			    boolean endReached11 = false;
			    String lastPageSource11 = "";

			    while (!endReached11) {

			        // 1️⃣ Capture visible elements
			        List elements = driver.findElementsByXPath("//android.view.View[contains(@content-desc,'EQ') and contains(@content-desc,'NSE')]");

			        for (Object el : elements) {
			        	String s = ((WebElement) el).getAttribute("contentDescription");
			            stockSet11.add(s);
			        }

			        // 2️⃣ Scroll using TouchAction alternative (W3C swipe)
			        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
			        Sequence swipe = new Sequence(finger, 1);

			        swipe.addAction(finger.createPointerMove(Duration.ZERO,
			                PointerInput.Origin.viewport(), startX11, startY11));
			        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
			        swipe.addAction(finger.createPointerMove(Duration.ofMillis(800),
			                PointerInput.Origin.viewport(), startX11, endY11));
			        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

			        ((AppiumDriver) driver).perform(Collections.singletonList(swipe));

			        Thread.sleep(2000);

			        // 3️⃣ Detect bottom of page
			        String currentPageSource = driver.getPageSource();
			        if (currentPageSource.equals(lastPageSource11)) {
			            endReached11 = true;
			        }
			        lastPageSource11 = currentPageSource;
			    }

			   // System.out.println("Total Unique Stocks: " + stockSet.size());

			    if (stockSet11.size() == 14) {
			    	
			    	String purple = "\u001B[35m";
			        System.out.println(purple+"Correct – All Stocks Loaded in BankNifty");
			        
			    } else {
			    	
			    	String red = "\u001B[31m";
			        System.out.println(red+"BANKNIFTY Stocks Count Mismatch: " + stockSet11.size());
			    }
				
				break;
				
                  case "FINNIFTY":
				
				
				WebElement fin = driver.findElementByXPath("(//android.widget.HorizontalScrollView//child::android.view.View[contains(@content-desc,'FINNIFTY')])[1]");
				fin.click();
				

				Set<String> stockSet111 = new LinkedHashSet<>();
			    Dimension size111 = driver.manage().window().getSize();

			    int startX111 = size111.width / 2;
			    int startY111 = (int) (size111.height * 0.75);
			    int endY111   = (int) (size111.height * 0.35);

			    boolean endReached111 = false;
			    String lastPageSource111 = "";

			    while (!endReached111) {

			        // 1️⃣ Capture visible elements
			        List elements = driver.findElementsByXPath("//android.view.View[contains(@content-desc,'EQ') and contains(@content-desc,'NSE')]");

			        for (Object el : elements) {
			        	String s = ((WebElement) el).getAttribute("contentDescription");
			            stockSet111.add(s);
			        }

			        // 2️⃣ Scroll using TouchAction alternative (W3C swipe)
			        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
			        Sequence swipe = new Sequence(finger, 1);

			        swipe.addAction(finger.createPointerMove(Duration.ZERO,
			                PointerInput.Origin.viewport(), startX111, startY111));
			        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
			        swipe.addAction(finger.createPointerMove(Duration.ofMillis(800),
			                PointerInput.Origin.viewport(), startX111, endY111));
			        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

			        ((AppiumDriver) driver).perform(Collections.singletonList(swipe));

			        Thread.sleep(2000);

			        // 3️⃣ Detect bottom of page
			        String currentPageSource = driver.getPageSource();
			        if (currentPageSource.equals(lastPageSource111)) {
			            endReached111 = true;
			        }
			        lastPageSource111 = currentPageSource;
			    }

			   // System.out.println("Total Unique Stocks: " + stockSet.size());

			    if (stockSet111.size() == 20) {
			    	
			    	String purple = "\u001B[35m";
			        System.out.println(purple+"Correct – All Stocks Loaded in FinNifty");
			        
			    } else {
			    	
			    	String red = "\u001B[31m";
			        System.out.println(red+"FINNIFTY Stocks Count Mismatch: " + stockSet111.size());
			    }
				
				break;

		default:
			break;
		}
		
		
		
		
		
	}
	
	
	
	

}
