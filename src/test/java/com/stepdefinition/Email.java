package com.stepdefinition;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.TouchAction;
import io.appium.java_client.remote.MobileCapabilityType;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;

public class Email {

	
	public static void main(String[] args) throws MalformedURLException, InterruptedException {
		
		  System.out.println("Hello World");

	        
			DesiredCapabilities caps = new DesiredCapabilities();
			caps.setCapability(MobileCapabilityType.PLATFORM_NAME, "Android");
			caps.setCapability(MobileCapabilityType.DEVICE_NAME, "OnePlus Nord2 5G");
			caps.setCapability(MobileCapabilityType.UDID, "DMBIDEZ59HEUFY5D");
	   //  caps.setCapability("appPackage", "com.coloros.calculator");
	     caps.setCapability("appPackage", "app.rocket.com");

			//Setting the capability for the starting activity of the app to "io.appium.android.apis.ApiDemos".
	     caps.setCapability("appActivity", "app.turbotrader.com.MainActivity");
	    // caps.setCapability("appActivity", "com.android.calculator2.Calculator");

	     URL url = new URL("http://0.0.0.0:4723/wd/hub");

	     AppiumDriver driver = new AppiumDriver(url,caps);

	     
	     Thread.sleep(5000);
			WebElement login = driver.findElement(By.xpath("//android.view.View[@content-desc=\"Login Now\"]"));
			login.click();
			
	        Thread.sleep(5000);
	        
	        WebElement ucc = driver.findElement(By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[1]"));
			ucc.click();
			ucc.sendKeys("81228619");
			
			Thread.sleep(1000);

			WebElement uccPassWord = driver.findElement(By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[2]"));
			uccPassWord.click();
			
			uccPassWord.sendKeys("Kutti@281997");
			
			Thread.sleep(1000);
			
			WebElement login2 = driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Login\"]"));
			login2.click();
			
			Thread.sleep(5000);
			
			driver.findElement(By.xpath("//android.widget.Button[@resource-id=\"com.google.android.gms:id/cancel\"]")).click();

			Thread.sleep(8000);
			
			driver.findElement(By.xpath("//android.widget.EditText")).click();
			
	      driver.activateApp("com.google.android.gm");
	      
	      Thread.sleep(10000);

          // Get the screen size
          int screenWidth = driver.manage().window().getSize().width;
          int screenHeight = driver.manage().window().getSize().height;

          // Define swipe start and end points
          int startX = screenWidth / 2;
          int startY = (int) (screenHeight * 0.2); // Swipe start point at 20% from the top
          int endY = (int) (screenHeight * 0.8);   // Swipe end point at 80% from the top

          // Perform the swipe action
          new TouchAction<>(driver)
                  .press(PointOption.point(startX, startY))
                  .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(1)))
                  .moveTo(PointOption.point(startX, endY))
                  .release()
                  .perform();

          // Optionally, wait for a few seconds to see the refresh
          Thread.sleep(5000);
          System.out.println("finish");
          
          driver.findElement(By.xpath("//android.widget.TextView[@resource-id=\"com.google.android.gm:id/senders\"]")).click();
          
          Thread.sleep(2000);

          WebElement element = driver.findElement(By.xpath("//android.widget.TextView[@resource-id=\"com.google.android.gm:id/snippet\"]"));
          String text = element.getText();
          
          System.out.println(text);
          
       
          
          Pattern pattern = Pattern.compile("\\b\\d{6}\\b");
          Matcher matcher = pattern.matcher(text);

          // Find the OTP in the text
          if (matcher.find()) {
              String otp = matcher.group();
              System.out.println("Extracted OTP: " + otp);
          
              driver.activateApp("app.rocket.com");
              // Quit the driver
              Thread.sleep(2000);
              
              driver.findElement(By.xpath("//android.widget.EditText")).sendKeys(otp);
          
          } 

          
          
          

	      
	}
	
}
