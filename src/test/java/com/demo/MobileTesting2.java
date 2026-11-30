package com.demo;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.remote.MobileCapabilityType;

public class MobileTesting2 {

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
		ucc.sendKeys("60051527");
		
		Thread.sleep(5000);

		WebElement uccPassWord = driver.findElement(By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[2]"));
		uccPassWord.click();

		uccPassWord.sendKeys("60051527@123");
	
		Thread.sleep(5000);
		
		WebElement login2 = driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Login\"]"));
		login2.click();
		
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//android.widget.Button[@resource-id=\"com.google.android.gms:id/cancel\"]")).click();

		Thread.sleep(5000);
         driver.activateApp("com.google.android.gm");
         
 		Thread.sleep(5000);

	}
	
}
