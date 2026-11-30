package com.stepdefinition;

import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.baseclass.BaseClass;

import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import io.cucumber.java.en.When;

public class Navia_Bow extends BaseClass {

	@When("User Enter The UCC {string} and PassWord {string} to Bow")
	public void user_enter_the_ucc_and_pass_word_to_bow(String string, String string2) throws InterruptedException {
	    
		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		WebElement ucc = driver.findElement(By.xpath(
				"//android.view.View[contains(@content-desc, 'Need Help')]/following-sibling::android.widget.EditText[1]"));
		ucc.click();
		ucc.sendKeys(string);

		Thread.sleep(1000);

		WebElement uccPassWord = driver.findElement(By.xpath(
				"//android.view.View[contains(@content-desc, 'Need Help')]/following-sibling::android.widget.EditText[2]"));
		uccPassWord.click();

		uccPassWord.sendKeys(string2);

		Thread.sleep(1000);
		
		WebElement login2 = driver.findElement(By.xpath("//android.widget.Button[contains(@content-desc,'Login')]"));
		login2.click();
		
		Thread.sleep(2000);
		
	}

	@When("User Click and Handle The OTP page in Bow")
	public void user_click_and_handle_the_otp_page_in_bow() throws InterruptedException {
	   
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

				
				
				driver.manage().timeouts().implicitlyWait(2, TimeUnit.MINUTES);
		        WebElement elementByXPath2 = driver.findElementByXPath(
						"(//android.widget.TextView[contains(@text,'BOLTPLUSOnWeb')])[1]");
		        elementByXPath2.click();
		        
		        Thread.sleep(1000);
		        
			       
		        WebElement element = driver
						.findElement(By.xpath("//android.widget.TextView[contains(@text,'Your One Time')]//following-sibling::android.view.View"));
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
		        driver.activateApp("app.rocket.com");
		        Thread.sleep(1000);
		       
		        WebElement otpv = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'OTP')]//following-sibling::android.widget.EditText)[1]");
		        otpv.click();
		        
		        Thread.sleep(1000);
		        driver.getKeyboard().sendKeys(otpCode);
		        Thread.sleep(1000);
		        driver.findElement(By.xpath("//android.widget.Button[contains(@content-desc,'Verify')]")).click();
			
		
		
		}
		
		Thread.sleep(2000);
		
	}
	
	
	
	
	
}
