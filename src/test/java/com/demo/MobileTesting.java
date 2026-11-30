package com.demo;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileBy;
import io.appium.java_client.MobileElement;
import io.appium.java_client.remote.MobileCapabilityType;

public class MobileTesting {
	
	
	public static void main(String[] args) throws MalformedURLException, InterruptedException {
		
		   System.out.println("Hello World");

	        
		DesiredCapabilities caps = new DesiredCapabilities();
		caps.setCapability(MobileCapabilityType.PLATFORM_NAME, "Android");
		caps.setCapability(MobileCapabilityType.DEVICE_NAME, "OPPO F17");
		caps.setCapability(MobileCapabilityType.UDID, "62d8882c");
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

		WebElement ucc = driver.findElement(By.className("android.widget.EditText"));
		ucc.sendKeys("63832650");
	}

}
