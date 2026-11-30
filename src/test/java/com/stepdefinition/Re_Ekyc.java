package com.stepdefinition;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebElement;

import com.baseclass.BaseClass;

import io.cucumber.java.en.Given;

public class Re_Ekyc extends BaseClass  {
	
	@Given("User Click The Profile button")
	public void user_click_the_profile_button() throws InterruptedException {
		
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		WebElement logo = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'Hello')]");
		logo.click();
		Thread.sleep(1000);
		
		WebElement icon = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'Login to web')]//child::android.widget.ImageView)[2]");
		icon.click();
		Thread.sleep(1000);
		
		WebElement agree = driver.findElementByXPath("//android.view.View[contains(@content-desc,'Camera Access')]/android.view.View[1]");
		agree.click();
		Thread.sleep(1000);
		
		WebElement agree1 = driver.findElementByXPath("//android.view.View[contains(@content-desc,'Accept')]");
		agree1.click();
		Thread.sleep(1000);
		
		Thread.sleep(1000);
		driver.activateApp("com.android.chrome");
		Thread.sleep(1000);
		
	}

	@Given("User Check The {string} Options in Re-Ekyc")
	public void user_check_the_options_in_re_ekyc(String string) throws InterruptedException, AWTException {
	    
		
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		WebElement list = driver.findElementByXPath("(//android.view.View[contains(@text,'logo')]//following-sibling::android.widget.TextView)[1]");
		list.click();
		Thread.sleep(1000);
		
		
		
		switch (string) {
		
		case "Mobile No":
			
			WebElement options = driver.findElementByXPath("//android.view.View[contains(@content-desc,'Mobile No')]");
			options.click();
			Thread.sleep(1000);
			
			break;

        case "Change of address":
			
			WebElement add = driver.findElementByXPath("//android.view.View[contains(@content-desc,'Change of address')]");
			add.click();
			Thread.sleep(1000);
			
			for (int i = 1; i <=3; i++) {
				
				Robot robot=new Robot();
				robot.setAutoDelay(500);
				robot.keyPress(KeyEvent.VK_DOWN);
				robot.keyRelease(KeyEvent.VK_DOWN);
				

			}
			
			Thread.sleep(1000);
			
			
              for (int i = 1; i <=3; i++) {
				
				Robot robot=new Robot();
				robot.setAutoDelay(500);
				robot.keyPress(KeyEvent.VK_UP);
				robot.keyRelease(KeyEvent.VK_UP);
				

			}
              
              Thread.sleep(1000);
			
			break;
			
			
        case "Nomination":
			
			WebElement nom = driver.findElementByXPath("//android.view.View[contains(@content-desc,'Nomination')]");
			nom.click();
			Thread.sleep(1000);
			
			WebElement agree = driver.findElementByXPath("//android.widget.CheckBox[contains(@resource-id,'nonmine_agree')]");
			agree.click();
			Thread.sleep(1000);
			
			break;
			
        case "Bank":
			
			WebElement ban = driver.findElementByXPath("//android.view.View[contains(@content-desc,'Bank')]");
			ban.click();
			Thread.sleep(1000);
			
Thread.sleep(1000);
			
			for (int i = 1; i <=3; i++) {
				
				Robot robot=new Robot();
				robot.setAutoDelay(500);
				robot.keyPress(KeyEvent.VK_DOWN);
				robot.keyRelease(KeyEvent.VK_DOWN);
				

			}
			
			Thread.sleep(1000);
			
			
              for (int i = 1; i <=3; i++) {
				
				Robot robot=new Robot();
				robot.setAutoDelay(500);
				robot.keyPress(KeyEvent.VK_UP);
				robot.keyRelease(KeyEvent.VK_UP);
				

			}
              
              Thread.sleep(1000);
			
			break;
			
        case "Segment":
			
			WebElement seg = driver.findElementByXPath("//android.view.View[contains(@content-desc,'Segment')]");
			seg.click();
			Thread.sleep(1000);

			
			for (int i = 1; i <=3; i++) {
				
				Robot robot=new Robot();
				robot.setAutoDelay(500);
				robot.keyPress(KeyEvent.VK_DOWN);
				robot.keyRelease(KeyEvent.VK_DOWN);
				

			}
			
			Thread.sleep(1000);
			
			WebElement acc = driver.findElementByXPath("//android.widget.TextView[contains(@text,'Agree')]");
			acc.click();
			Thread.sleep(1000);
	
			for (int i = 1; i <=5; i++) {
				
				Robot robot=new Robot();
				robot.setAutoDelay(500);
				robot.keyPress(KeyEvent.VK_DOWN);
				robot.keyRelease(KeyEvent.VK_DOWN);
				

			}
			
			Thread.sleep(1000);
			
			
              for (int i = 1; i <=5; i++) {
				
				Robot robot=new Robot();
				robot.setAutoDelay(500);
				robot.keyPress(KeyEvent.VK_UP);
				robot.keyRelease(KeyEvent.VK_UP);
				

			}
              
              Thread.sleep(1000);
			
			break;
			
			
        case "Income Declaration":
			
			WebElement inc = driver.findElementByXPath("//android.view.View[contains(@content-desc,'Income Declaration')]");
			inc.click();
			Thread.sleep(1000);
			
			break;
			
			
        case "DDPI":
			
			WebElement ddpi = driver.findElementByXPath("//android.view.View[contains(@content-desc,'DDPI')]");
			ddpi.click();
			Thread.sleep(1000);
			
			break;
			
        case "DIS Slip Req":
			
			WebElement dis = driver.findElementByXPath("//android.view.View[contains(@content-desc,'DIS Slip Req')]");
			dis.click();
			Thread.sleep(1000);
			

Thread.sleep(1000);
			
			for (int i = 1; i <=3; i++) {
				
				Robot robot=new Robot();
				robot.setAutoDelay(500);
				robot.keyPress(KeyEvent.VK_DOWN);
				robot.keyRelease(KeyEvent.VK_DOWN);
				

			}
			
			Thread.sleep(1000);
			
			
              for (int i = 1; i <=3; i++) {
				
				Robot robot=new Robot();
				robot.setAutoDelay(500);
				robot.keyPress(KeyEvent.VK_UP);
				robot.keyRelease(KeyEvent.VK_UP);
				

			}
              
              Thread.sleep(1000);
			
			break;
			
        case "Service Status":
			
			WebElement ser = driver.findElementByXPath("//android.view.View[contains(@content-desc,'Service Status')]");
			ser.click();
			Thread.sleep(1000);
			

Thread.sleep(1000);
			
			for (int i = 1; i <=10; i++) {
				
				Robot robot=new Robot();
				robot.setAutoDelay(500);
				robot.keyPress(KeyEvent.VK_DOWN);
				robot.keyRelease(KeyEvent.VK_DOWN);
				

			}
			
			Thread.sleep(1000);
			
			
              for (int i = 1; i <=10; i++) {
				
				Robot robot=new Robot();
				robot.setAutoDelay(500);
				robot.keyPress(KeyEvent.VK_UP);
				robot.keyRelease(KeyEvent.VK_UP);
				

			}
              
              Thread.sleep(1000);
			
			break;
			
			
        case "Logout":
			
			WebElement log = driver.findElementByXPath("//android.view.View[contains(@content-desc,'Logout')]");
			log.click();
			Thread.sleep(1000);
			
			break;
			
			
			
		default:
			break;
		}
		
		
		
		
	}

}
