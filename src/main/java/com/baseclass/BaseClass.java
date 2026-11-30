package com.baseclass;

import java.net.MalformedURLException;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import java.time.Duration;
import java.util.Arrays;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileBy;
import io.appium.java_client.MobileElement;
import io.appium.java_client.TouchAction;
import io.appium.java_client.remote.MobileCapabilityType;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;

public class BaseClass {
	
            public static AppiumDriver driver;
            public static int swipeCount;
            public static String visibleText;
	
	public static AppiumDriver setUp() throws InterruptedException, MalformedURLException {
		
		
		   System.out.println("Mobile Testing");
		   Thread.sleep(2000);
		   
		   DesiredCapabilities caps = new DesiredCapabilities();
			caps.setCapability(MobileCapabilityType.PLATFORM_NAME, "Android");
			caps.setCapability(MobileCapabilityType.DEVICE_NAME, "OPPO F21s Pro");
			caps.setCapability(MobileCapabilityType.UDID, "1e86c4b1");
			Thread.sleep(2000);
			caps.setCapability("appPackage", "app.rocket.com");
		    caps.setCapability("appActivity", "app.turbotrader.com.MainActivity");
		    URL url = new URL("http://0.0.0.0:4723/wd/hub");
		    Thread.sleep(2000);
		      return driver = new AppiumDriver(url,caps);


	}
	
	public static AppiumDriver MyPhone() throws InterruptedException, MalformedURLException {
		
		
		   System.out.println("MY Mobile Phone Testing in Bow");
		   Thread.sleep(2000);
		  
    
//		DesiredCapabilities caps = new DesiredCapabilities();
//			caps.setCapability(MobileCapabilityType.PLATFORM_NAME, "Android");
//			caps.setCapability(MobileCapabilityType.DEVICE_NAME, "OnePlus Nord2 5G");
//			caps.setCapability(MobileCapabilityType.UDID, "DMBIDEZ59HEUFY5D");
//			
//			Thread.sleep(2000);
//			caps.setCapability("appPackage", "com.naviaall.app");
//		    caps.setCapability("appActivity", "all.navia.com.MainActivity");
		   
//		   DesiredCapabilities cap = new DesiredCapabilities();
//		   cap.setCapability("platformName", "Android");
//		   cap.setCapability("deviceName", "OnePlus Nord2 5G");
//		   cap.setCapability("udid", "DMBIDEZ59HEUFY5D");
//		   cap.setCapability("appPackage", "com.naviaall.app");
//		   cap.setCapability("appActivity", "all.navia.com.MainActivity"); // <-- Fix here
//		   cap.setCapability("automationName", "UiAutomator2");
		   
		   DesiredCapabilities caps = new DesiredCapabilities();

		   caps.setCapability("platformName", "Android");
		   caps.setCapability("automationName", "UiAutomator2");
		   caps.setCapability("deviceName", "OPPO F21s Pro");
		   caps.setCapability("udid", "1e86c4b1");

		   caps.setCapability("appPackage", "app.rocket.com");
		   caps.setCapability("appActivity", "app.turbotrader.com.MainActivity"); // <-- CHANGE if needed

//		   caps.setCapability("noReset", true);
//		   caps.setCapability("dontStopAppOnReset", true);




		    URL url = new URL("http://0.0.0.0:4723/wd/hub");
		    Thread.sleep(2000);

		    return driver = new AppiumDriver(url,caps);

	}
	
	public static AppiumDriver company() throws InterruptedException, MalformedURLException {
		
		DesiredCapabilities caps = new DesiredCapabilities();
		caps.setCapability("platformName", "Android");
		caps.setCapability("automationName", "UiAutomator2");
		caps.setCapability("deviceName", "OnePlus Nord2 5G");
		caps.setCapability("udid", "DMBIDEZ59HEUFY5D");
		caps.setCapability("appPackage", "app.rocket.com");
		caps.setCapability("appActivity", "app.turbotrader.com.MainActivity");
		caps.setCapability("ignoreHiddenApiPolicyError", true);

		
		   URL url = new URL("http://0.0.0.0:4723/wd/hub");
		    Thread.sleep(2000);
		
		 return driver = new AppiumDriver(url,caps);


	}
	
	public static AppiumDriver officePhone() throws InterruptedException, MalformedURLException {
		
		
		   System.out.println("Mobile Testing in NTP");
		   Thread.sleep(2000);
		  
       
//		DesiredCapabilities caps = new DesiredCapabilities();
//			caps.setCapability(MobileCapabilityType.PLATFORM_NAME, "Android");
//			caps.setCapability(MobileCapabilityType.DEVICE_NAME, "OnePlus Nord2 5G");
//			caps.setCapability(MobileCapabilityType.UDID, "DMBIDEZ59HEUFY5D");
//			
//			Thread.sleep(2000);
//			caps.setCapability("appPackage", "com.naviaall.app");
//		    caps.setCapability("appActivity", "all.navia.com.MainActivity");
		   
//		   DesiredCapabilities cap = new DesiredCapabilities();
//		   cap.setCapability("platformName", "Android");
//		   cap.setCapability("deviceName", "OnePlus Nord2 5G");
//		   cap.setCapability("udid", "DMBIDEZ59HEUFY5D");
//		   cap.setCapability("appPackage", "com.naviaall.app");
//		   cap.setCapability("appActivity", "all.navia.com.MainActivity"); // <-- Fix here
//		   cap.setCapability("automationName", "UiAutomator2");
		   
		   DesiredCapabilities caps = new DesiredCapabilities();

		   caps.setCapability("platformName", "Android");
		   caps.setCapability("automationName", "UiAutomator2");
		   caps.setCapability("deviceName", "OnePlus Nord2 5G");
		   caps.setCapability("udid", "DMBIDEZ59HEUFY5D");

		   caps.setCapability("appPackage", "app.rocket.com");
		   caps.setCapability("appActivity", "app.turbotrader.com.MainActivity"); // <-- CHANGE if needed

//		   caps.setCapability("noReset", true);
//		   caps.setCapability("dontStopAppOnReset", true);




		    URL url = new URL("http://0.0.0.0:4723/wd/hub");
		    Thread.sleep(2000);

		    return driver = new AppiumDriver(url,caps);

	}
	
	public static void swipeUntilVisible(By locator, int maxSwipes) {
	    int swipeCount = 0;
	    while (driver.findElements(locator).isEmpty() && swipeCount < maxSwipes) {
	        Dimension size = driver.manage().window().getSize();
	        int startY = (int) (size.height * 0.7);
	        int endY = (int) (size.height * 0.3);
	        int startX = size.width / 2;

	        new TouchAction<>(driver)
	            .press(PointOption.point(startX, startY))
	            .waitAction(WaitOptions.waitOptions(Duration.ofMillis(300)))
	            .moveTo(PointOption.point(startX, endY))
	            .release()
	            .perform();

	        swipeCount++;
	    }
	}

	
	
	public static void scrollToText(String visibleText) {
        driver.findElementByPartialLinkText(
            "new UiScrollable(new UiSelector().scrollable(true))" +
            ".scrollIntoView(new UiSelector().text('" + visibleText + "'))");
    }
	
	
	public static void scrollDownOnce() {
        int height = driver.manage().window().getSize().height;
        int width = driver.manage().window().getSize().width;

        int startX = width / 2;
        int startY = (int) (height * 0.6);
        int endY = (int) (height * 0.5);

        TouchAction action = new TouchAction(driver);
        action
            .press(PointOption.point(startX, startY))
            .waitAction(WaitOptions.waitOptions(Duration.ofMillis(500)))
            .moveTo(PointOption.point(startX, endY))
            .release()
            .perform();
    }
	
	public static void visibleScrollAndTap(By locator) {
	    try {
	    	
	        WebElement el = driver.findElement(locator);
	        // If element not fully visible, do a small scroll first
	        // (you can check location.getY() and compare with window height)
	        int y = el.getLocation().getY();
	        int height = driver.manage().window().getSize().height;
	        if (y > height - 200 || y < 100) {
	            // small swipe to adjust element position
	            new TouchAction<>(driver)
	                .press(PointOption.point(driver.manage().window().getSize().width / 2, (int) (height * 0.6)))
	                .waitAction(WaitOptions.waitOptions(Duration.ofMillis(300)))
	                .moveTo(PointOption.point(driver.manage().window().getSize().width / 2, (int) (height * 0.4)))
	                .release()
	                .perform();
	            // re-locate element after scrolling
	            el = driver.findElement(locator);
	        }
	        int centerX = el.getLocation().getX() + el.getSize().getWidth() / 2;
	        int centerY = el.getLocation().getY() + el.getSize().getHeight() / 2;
	        new TouchAction<>(driver).tap(PointOption.point(centerX, centerY)).perform();
	    } catch (Exception e) {
	        // fallback to plain click (or rethrow / log)
	        driver.findElement(locator).click();
	    }
	}
	
	
	
	public static void swipeUpUntilVisibleElement(String text, int maxSwipes) {
	    int width = driver.manage().window().getSize().width;
	    int height = driver.manage().window().getSize().height;
	    int startX = width / 2;
	    int startY = (int) (height * 0.75);
	    int endY = (int) (height * 0.30);

	    for (int i = 0; i < maxSwipes; i++) {
	        try {
	            MobileElement el = (MobileElement) driver.findElement(By.xpath(""+text+""));
	            el.click();
	            return;
	        } catch (NoSuchElementException e) {
	            new TouchAction<>(driver)
	                .press(PointOption.point(startX, startY))
	                .waitAction(WaitOptions.waitOptions(Duration.ofMillis(350)))
	                .moveTo(PointOption.point(startX, endY))
	                .release()
	                .perform();
	        }
	    }
	    throw new NoSuchElementException("Element with text '" + text + "' not found after " + maxSwipes + " swipes.");
	}
	
	
	
	 public static void scrollToEnd(AppiumDriver driver2, int maxSwipes) {
	        try {
	            String uiScroll = "new UiScrollable(new UiSelector().scrollable(true)).scrollToEnd(" + maxSwipes + ")";
	            driver.findElement(MobileBy.AndroidUIAutomator(uiScroll));
	        } catch (Exception e) {
	            System.out.println("scrollToEnd failed: " + e.getMessage());
	        }
	    }


	 
	 
	    public static void scrollToBeginning(AppiumDriver driver4, int maxSwipes) {
	        try {
	            String uiScroll = "new UiScrollable(new UiSelector().scrollable(true)).scrollToBeginning(" + maxSwipes + ")";
	            driver.findElement(MobileBy.AndroidUIAutomator(uiScroll));
	        } catch (Exception e) {
	            System.out.println("scrollToBeginning failed: " + e.getMessage());
	        }
	    }
	
	    public static void scrollUp(AppiumDriver driver) {
	        Dimension size = driver.manage().window().getSize();

	        int startX = size.width / 2;
	        int startY = (int) (size.height * 0.2);
	        int endY   = (int) (size.height * 0.8);

	        new TouchAction(driver)
	                .press(PointOption.point(startX, startY))
	                .waitAction(WaitOptions.waitOptions(Duration.ofMillis(800)))
	                .moveTo(PointOption.point(startX, endY))
	                .release()
	                .perform();
	    }
	
	    public static void singleScrollUp(AppiumDriver driver) {

	        Dimension size = driver.manage().window().getSize();

	        int startX = size.width / 2;
	        int startY = (int) (size.height * 0.30);   // Start near TOP
	        int endY   = (int) (size.height * 0.80);   // Move to BOTTOM

	        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

	        Sequence swipe = new Sequence(finger, 1);
	        swipe.addAction(finger.createPointerMove(Duration.ZERO,
	                PointerInput.Origin.viewport(), startX, startY));
	        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
	        swipe.addAction(finger.createPointerMove(Duration.ofMillis(800),
	                PointerInput.Origin.viewport(), startX, endY));
	        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

	        driver.perform(Arrays.asList(swipe));
	    }
	    
	    public static void singleScrollDown(AppiumDriver driver) {

	        Dimension size = driver.manage().window().getSize();

	        int startX = size.width / 2;
	        int startY = (int) (size.height * 0.80);   // Bottom
	        int endY   = (int) (size.height * 0.30);   // Top

	        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

	        Sequence swipe = new Sequence(finger, 1);
	        swipe.addAction(finger.createPointerMove(Duration.ZERO,
	                PointerInput.Origin.viewport(), startX, startY));
	        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
	        swipe.addAction(finger.createPointerMove(Duration.ofMillis(800),
	                PointerInput.Origin.viewport(), startX, endY));
	        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

	        driver.perform(Arrays.asList(swipe));
	    }
	
	
	

}
