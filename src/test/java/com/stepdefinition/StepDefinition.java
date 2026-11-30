package com.stepdefinition;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.baseclass.BaseClass;

import atu.testrecorder.ATUTestRecorder;
import atu.testrecorder.exceptions.ATUTestRecorderException;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinition extends BaseClass {

	public static ATUTestRecorder recorder;

	@Before
	public static void beforeStartTestCase() throws ATUTestRecorderException, InterruptedException {
		DateFormat dateFormat = new SimpleDateFormat("yy-MM-dd HH-mm-ss");
		Date date = new Date();
		recorder = new ATUTestRecorder("D:\\Project\\Mobile_Test\\VideoRecorder",
				"RecordedVideo-" + dateFormat.format(date), false);
		recorder.start();

	}

	@After
	public static void afterTestCase() throws ATUTestRecorderException {
		recorder.stop();

	}
	
	@Given("User Click The Start the Appium Server")
	public void user_click_the_start_the_appium_server() throws InterruptedException {
	   
		Thread.sleep(2000);
		
		String purple = "\u001B[35m";
		System.out.println(purple+"User Start the Appium Server");
		
		Thread.sleep(2000);
		
	}

	@When("User Click The {string} Notifications")
	public void user_click_the_notifications(String string) throws InterruptedException {
	    
		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		switch (string) {
		
		case "Allow":
			
			driver.findElementByXPath("//android.widget.Button[@resource-id='com.android.permissioncontroller:id/permission_allow_button']").click();
			
			break;
			
        case "Donot Allow":
			
			driver.findElementByXPath("//android.widget.Button[@resource-id='com.android.permissioncontroller:id/permission_deny_and_dont_ask_again_button']").click();
			
			break;

		default:
			
			System.out.println("Invalid Your Condision");
			break;
		}
		
		
		Thread.sleep(2000);
		

		
		
	}

	@Given("User Start the Appium Server")
	public void user_start_the_appium_server() throws InterruptedException {

		System.out.println("Launch");
		Thread.sleep(2000);

		TouchAction touchAction = new TouchAction(driver);

		touchAction.tap(PointOption.point(965, 222)).perform();
		Thread.sleep(1000);

	}

	@When("User Click Login")
	public void user_click_login() throws InterruptedException {
		Thread.sleep(6000);

		TouchAction touchAction = new TouchAction(driver);

		touchAction.tap(PointOption.point(953, 237)).perform();
		Thread.sleep(1000);

		WebElement login = driver.findElement(By.xpath("//android.view.View[@content-desc=\"Login Now\"]"));
		login.click();

		Thread.sleep(5000);

	}

	@When("User enter UCC {string} and Password {string}")
	public void user_enter_ucc_and_password(String string, String string2) throws InterruptedException {
		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
//		WebElement ucc = driver.findElement(By.xpath(
//				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[1]"));
//		ucc.click();
//		ucc.sendKeys(string);

		WebElement ucc = driver.findElement(By.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[1]"));
		ucc.click();
		ucc.sendKeys(string);

		Thread.sleep(1000);

//		WebElement uccPassWord = driver.findElement(By.xpath(
//				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[2]"));
//		uccPassWord.click();
//
//		uccPassWord.sendKeys(string2);

		WebElement uccPassWord = driver.findElement(By.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[2]"));
		uccPassWord.click();

		uccPassWord.sendKeys(string2);

		Thread.sleep(1000);
		
		WebElement login2 = driver.findElement(By.xpath("//android.widget.Button[@content-desc='Login']"));
		login2.click();
		
		Thread.sleep(2000);
	}
	
	@When("User Open The App and Set The {string} PIN in Six Number")
	public void user_open_the_app_and_set_the_pin_in_six_number(String string) throws InterruptedException {
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		Thread.sleep(2000);
		
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("your_xpath_here")));

		driver.findElement(By.xpath("//android.view.View[contains(@content-desc,'Create a 6-digit navia PIN')]"))
		.click();

		Thread.sleep(3000);

		driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Continue\"]")).click();

		Thread.sleep(5000);
		
		driver.manage().timeouts().implicitlyWait(50, TimeUnit.SECONDS);
		  

		driver.findElementByAccessibilityId("5").click();
		driver.findElementByAccessibilityId("5").click();
		driver.findElementByAccessibilityId("5").click();
		driver.findElementByAccessibilityId("5").click();
		driver.findElementByAccessibilityId("5").click();
		driver.findElementByAccessibilityId("5").click();
		
		Thread.sleep(3000);

		driver.findElementByAccessibilityId("5").click();
		driver.findElementByAccessibilityId("5").click();
		driver.findElementByAccessibilityId("5").click();
		driver.findElementByAccessibilityId("5").click();
		driver.findElementByAccessibilityId("5").click();
		driver.findElementByAccessibilityId("5").click();
		
		
		
		
		Thread.sleep(3000);

		driver.findElement(By.xpath("//android.widget.Button[@content-desc='Agree and continue']")).click();
		
		Thread.sleep(2000);
		
	}


	@When("User Click Login button")
	public void user_click_login_button() throws InterruptedException, AWTException {
		Thread.sleep(5000);

		WebElement login2 = driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Login\"]"));
		login2.click();

		Thread.sleep(5000);

		// driver.findElement(By.xpath("//android.widget.Button[@resource-id=\"com.google.android.gms:id/cancel\"]"))
		// .click();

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
		int endY = (int) (screenHeight * 0.8); // Swipe end point at 80% from the top

		// Perform the swipe action
		new TouchAction<>(driver).press(PointOption.point(startX, startY))
				.waitAction(WaitOptions.waitOptions(Duration.ofSeconds(1))).moveTo(PointOption.point(startX, endY))
				.release().perform();

		// Optionally, wait for a few seconds to see the refresh
		Thread.sleep(5000);
		System.out.println("finish");

		driver.findElement(By.xpath("//android.widget.TextView[@resource-id=\"com.google.android.gm:id/senders\"]"))
				.click();

		Thread.sleep(2000);

		WebElement element = driver
				.findElement(By.xpath("//android.widget.TextView[@resource-id=\"com.google.android.gm:id/snippet\"]"));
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
		driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Verify\"]")).click();

		
		Thread.sleep(5000);

		driver.findElement(By.xpath("//android.view.View[contains(@content-desc,'Create a 6-digit navia PIN')]"))
				.click();

		Thread.sleep(3000);

		driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Continue\"]")).click();

		Thread.sleep(3000);

		driver.findElement(By.xpath("//android.view.View[@content-desc=\"1\"]")).click();

		driver.findElement(By.xpath("//android.view.View[@content-desc=\"2\"]")).click();

		driver.findElement(By.xpath("//android.view.View[@content-desc=\"3\"]")).click();

		driver.findElement(By.xpath("//android.view.View[@content-desc=\"4\"]")).click();

		driver.findElement(By.xpath("//android.view.View[@content-desc=\"5\"]")).click();

		driver.findElement(By.xpath("//android.view.View[@content-desc=\"6\"]")).click();

		Thread.sleep(3000);

		driver.findElement(By.xpath("//android.view.View[@content-desc=\"1\"]")).click();

		driver.findElement(By.xpath("//android.view.View[@content-desc=\"2\"]")).click();

		driver.findElement(By.xpath("//android.view.View[@content-desc=\"3\"]")).click();

		Thread.sleep(1000);

		driver.findElement(By.xpath("//android.view.View[@content-desc=\"4\"]")).click();

		driver.findElement(By.xpath("//android.view.View[@content-desc=\"5\"]")).click();

		driver.findElement(By.xpath("//android.view.View[@content-desc=\"6\"]")).click();

		Thread.sleep(3000);

		driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Agree and continue\"]")).click();

		////////////////////////////////////////////////////////
//        driver.activateApp("com.google.android.gm");         
//		Thread.sleep(3000);
//	
//		
//			Thread.sleep(15000)   
//
//		driver.findElement(By.id("com.google.android.gm:id/senders")).click();
//// 	
// 		Thread.sleep(7000);
// 		
// 		
////        
////
// 		WebElement otp = driver.findElement(By.xpath("//android.widget.TextView[@text=\"Your One Time Password (OTP) for BOLTPlus On Web login is \"]//following-sibling::android.view.View"));
// 		String text = otp.getText();
//// 		
//		System.out.println(text);
//		
// 		Thread.sleep(3000);

//// 		 		
// 	
//// 		
////		Thread.sleep(5000);
//// 		driver.activateApp("com.android.chrome");
////	
////		Thread.sleep(5000);
////
//// 		driver.findElement(By.xpath("//android.widget.EditText[@resource-id=\"com.android.chrome:id/search_box_text\"]")).click();
////		Thread.sleep(2000);
////
//// 		driver.findElement(By.xpath("//android.widget.EditText[@resource-id=\"com.android.chrome:id/url_bar\"]")).sendKeys("https://yopmail.com/en/");
////		Thread.sleep(2000);
////		
////		driver.findElement(By.xpath("//android.widget.TextView[@resource-id=\"com.android.chrome:id/line_2\" and @text=\"https://yopmail.com/en/\"]")).click();
////		Thread.sleep(4000);
////
////		driver.findElement(By.className("android.widget.Button")).click();
////		Thread.sleep(4000);
////
////		driver.findElement(By.xpath("//android.widget.Button[contains(text(),'BOLTPLUSOnWeb@BSEIndia.in')]")).click();
////		
////		
//	//	driver.findElement(By.className("android.widget.Button")).click();

//		Thread.sleep(5000);
//		
//		
//
//		driver.findElement(By.xpath("(//android.widget.Button[contains(@text,'OLTPlus On Web(BOW) Login OTP')])[1]")).click();
//
//	
//		WebElement element = driver.findElement(By.className("android.view.View"));
	}

	@When("User click search button and user search terms {string}")
	public void user_click_search_button_and_user_search_terms(String string) throws InterruptedException {
		
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

		WebElement element = driver.findElementByXPath("//android.widget.ImageView[@content-desc='Search']");
		element.click();
		Thread.sleep(1000);

		driver.findElementByXPath("//android.widget.EditText").sendKeys(string);
		Thread.sleep(1000);
		
		driver.findElementByXPath("//android.view.View[@content-desc='FUTURES']").click();
		Thread.sleep(1000);
		
		driver.findElementByXPath("(//android.view.View[contains(@content-desc,'"+string+"')]//following-sibling::android.widget.ImageView)[1]").click();
		Thread.sleep(1000);
		
		driver.findElementByXPath("(//android.view.View[@content-desc='ALL']//parent::android.view.View//parent::android.view.View//child::android.widget.ImageView)[1]").click();
		Thread.sleep(1000);

	}

	@When("User add Scrip")
	public void user_add_scrip() throws InterruptedException {

		driver.findElement(By.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[9]/android.view.View/android.view.View[1]/android.widget.ImageView"))
				.click();
//		Thread.sleep(2000);

		driver.findElement(By.xpath("//android.widget.ImageView[@index='2']")).click();
		Thread.sleep(2000);

	}

	@When("User Click Added Scrip Chart and check the One minute , One hour and Day Fluctuation")
	public void user_click_added_scrip_chart_and_check_the_one_minute_one_hour_and_day_fluctuation()
			throws InterruptedException {

		TouchAction touchAction = new TouchAction(driver);

		Thread.sleep(2000);

		touchAction.tap(PointOption.point(104, 2243)).perform();
		
		driver.findElement(By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.ImageView")).click();

		Thread.sleep(2000);

		driver.findElement(By.xpath("//android.view.View[contains(@content-desc,'IDEA')]")).click();
		Thread.sleep(2000);

		int x = 363;
		int y = 753;

		// Create a new TouchAction object

		// Tap on the coordinates
		touchAction.tap(PointOption.point(x, y)).perform();

		Thread.sleep(2000);

		driver.findElement(By.xpath("//android.view.View[contains(@content-desc,'IDEA')]/android.widget.ImageView[2]")).click();

		Thread.sleep(1000);

		touchAction.tap(PointOption.point(138, 1029)).perform();

		Thread.sleep(2000);

		driver.findElement(By.xpath("//android.widget.TextView[@text=\"D\"]")).click();

		Thread.sleep(1000);

		touchAction.tap(PointOption.point(148, 1650)).perform();

		Thread.sleep(2000);


		driver.findElement(By.xpath("//android.widget.TextView[@text=\"1h\"]")).click();
		
		Thread.sleep(2000);

		touchAction.tap(PointOption.point(47, 175)).perform();

	}

	@When("User Click Account and Add Funds")
	public void user_click_account_and_add_funds() throws InterruptedException {
		Thread.sleep(5000);

		TouchAction touchAction = new TouchAction(driver);
//
		// touchAction.tap(PointOption.point(968, 2253)).perform();

		// Thread.sleep(3000);
		driver.findElement(By.xpath("//android.widget.ImageView[contains(@bounds,'[864,2187][1080,2245]')]")).click();

		// driver.findElement(By.xpath("//android.view.View[contains(@content-desc,'Account
		// Funds Margin available Add/Withdraw')]")).click();
		Thread.sleep(2000);

			
			driver.findElement(By.xpath("//android.view.View[@content-desc=\"CLOSE\"]")).click();
			
	
		touchAction.tap(PointOption.point(266, 911)).perform();

		int x = 246;
		int y = 921;

		// Create a new TouchAction object

		// Tap on the coordinates
		touchAction.tap(PointOption.point(x, y)).perform();
		Thread.sleep(2000);
		System.out.println("Add Funds");

		touchAction.tap(PointOption.point(242, 925)).perform();

		Thread.sleep(3000);

		touchAction.tap(PointOption.point(157, 650)).perform();

		Thread.sleep(1000);
//////////

		touchAction.tap(PointOption.point(128, 436)).perform();
		Thread.sleep(5000);

		// driver.getKeyboard().;

//		WebElement element = driver.findElement(By.xpath("//android.view.View[@bounds='[157, 650]']"));
//		Thread.sleep(2000);
//		
//		touchAction.tap(ElementOption.element(element)).perform();
//
//        // Send keys to the element using sendKeys()
//        element.sendKeys("50");

		touchAction.tap(PointOption.point(163, 1345)).perform();
		Thread.sleep(5000);

		touchAction.tap(PointOption.point(432, 2243)).perform();
		Thread.sleep(3000);

		touchAction.tap(PointOption.point(427, 849)).perform();

		Thread.sleep(1000);

		driver.getKeyboard().sendKeys("7");
		driver.getKeyboard().sendKeys("3");
		driver.getKeyboard().sendKeys("5");
		driver.getKeyboard().sendKeys("8");
		driver.getKeyboard().sendKeys("3");
		driver.getKeyboard().sendKeys("0");
		driver.getKeyboard().sendKeys("2");
		driver.getKeyboard().sendKeys("5");
		driver.getKeyboard().sendKeys("8");
		driver.getKeyboard().sendKeys("1");

		Thread.sleep(1000);

		touchAction.tap(PointOption.point(707, 1404)).perform();
		Thread.sleep(15000);

		touchAction.tap(PointOption.point(81, 194)).perform();
		Thread.sleep(1000);

		touchAction.tap(PointOption.point(81, 194)).perform();
		Thread.sleep(4000);

		touchAction.tap(PointOption.point(109, 2243)).perform();
		// driver.findElement(By.xpath("//android.widget.ImageView[@content-desc=\"WATCHLIST
		// Tab 1 of 5\"]")).click();
		Thread.sleep(1000);

	}

	@When("User Click BSE SenSex")
	public void user_click_bse_sen_sex() throws InterruptedException {
		Thread.sleep(1000);

		TouchAction touchAction = new TouchAction(driver);

		touchAction.tap(PointOption.point(228, 142)).perform();
	}

	@When("User Select Nifty50 and Open Chart")
	public void user_select_nifty50_and_open_chart() throws InterruptedException {
		Thread.sleep(1000);

		TouchAction touchAction = new TouchAction(driver);

		touchAction.tap(PointOption.point(468, 291)).perform();
		Thread.sleep(2000);

		//touchAction.tap(PointOption.point(346, 564)).perform();
		
		driver.findElement(By.xpath("//android.view.View[@content-desc=\"Open Chart\"]")).click();
				
	}

	

	@When("User Select S&P BSE SENSEX and Open Chart")
	public void user_select_s_p_bse_sensex_and_open_chart() throws InterruptedException {
		Thread.sleep(1000);

		TouchAction touchAction = new TouchAction(driver);

		touchAction.tap(PointOption.point(228, 142)).perform();

		touchAction.tap(PointOption.point(965, 286)).perform();
		Thread.sleep(4000);

		driver.findElement(By.xpath("//android.view.View[@content-desc=\"Open Chart\"]")).click();

		//touchAction.tap(PointOption.point(754, 555)).perform();
		Thread.sleep(2000);

//		driver.findElement(By.xpath("//android.view.View[@content-desc=\"CLOSE\"]")).click();
//		Thread.sleep(3000);

	}

	@When("User Place order")
	public void user_place_order() throws InterruptedException {
		Thread.sleep(2000);

		driver.findElement(By.xpath("//android.view.View[contains(@content-desc,'IDEA')]")).click();
		Thread.sleep(2000);

		TouchAction touchAction = new TouchAction(driver);

		touchAction.tap(PointOption.point(730, 754)).perform();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//android.view.View[@content-desc=\"LIMIT\"]")).click();
		Thread.sleep(1000);

//		WebElement element = driver.findElement(By.xpath("//android.widget.EditText[@bounds='[542,467][936,566]']"));
//		String text = element.getText();
//		System.out.println(text + "data");
//		Thread.sleep(5000);
//
//		double number = Double.parseDouble(text);
//		number -= 1;
//		String result = String.valueOf(number);
//		Thread.sleep(1000);
//
//		System.out.println(result);
//		Thread.sleep(1000);
//
//		char[] charArray = result.toCharArray();
//
//		// Assuming the input string has exactly 5 characters as "15.21"
//		String str1 = String.valueOf(charArray[0]);
//		String str2 = String.valueOf(charArray[1]);
//		String str3 = String.valueOf(charArray[2]); // This will be the '.'
//		String str4 = String.valueOf(charArray[3]);
//		// String str5 = String.valueOf(charArray[4]);
//
//		// Print each string stored in the separate variables
//		System.out.println("str1: " + str1);
//		System.out.println("str2: " + str2);
//		System.out.println("str3: " + str3);
//		System.out.println("str4: " + str4);
//		// System.out.println("str5: " + str5);
//
//		driver.findElement(By.xpath("//android.widget.EditText[@bounds='[542,467][936,566]']")).click();
//		Thread.sleep(1000);
//
//		WebElement element2 = driver.findElement(By.xpath("//android.widget.EditText[@bounds='[542,467][936,566]']"));
//		element2.sendKeys(Keys.BACK_SPACE);
//		//////////////
//
//		// driver.findElement(By.xpath("//android.view.View[@content-desc=\"MARKET\"]")).click();
//
//		Thread.sleep(15000);
		// driver.findElement(By.xpath("//android.view.View[@content-desc=\"LIMIT\"]")).click();

		// WebElement element4 =
		// driver.findElement(By.xpath("(//android.view.View[contains(@content-desc,'Price
		// Product Order Advanced Validity Disclosed
		// qty')]//child::android.widget.EditText)[2]"));
		// element4.sendKeys(result);

		// WebElement element14 =
		// driver.findElement(By.xpath("//android.widget.EditText[@bounds='[542,467][936,566]']"));
		// element14.sendKeys(str1);

//		WebElement element5 = driver.findElement(By.xpath("//android.widget.EditText[@bounds='[542,467][936,566]']"));
//		element5.sendKeys(str2);
//
//		WebElement element6 = driver.findElement(By.xpath("//android.widget.EditText[@bounds='[542,467][936,566]']"));
//		element6.sendKeys(str3);
//
//		WebElement element7 = driver.findElement(By.xpath("//android.widget.EditText[@bounds='[542,467][936,566]']"));
//		element7.sendKeys(str4);
//		Thread.sleep(1000);

		// WebElement element8 =
		// driver.findElement(By.xpath("//android.widget.EditText[@bounds='[542,467][936,566]']"));
		// element8.sendKeys(str5);

		driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"BUY\"]")).click();

		driver.findElement(By.xpath("//android.view.View[@content-desc=\"PROCEED\"]")).click();
		Thread.sleep(2000);

		// driver.findElement(By.xpath("//android.widget.ImageView[@resource-id=\"app.rocket.com:id/ivClose\"]")).click();
		Thread.sleep(3000);

		driver.findElement(By.xpath("//android.view.View[@content-desc=\"OPEN\"]")).click();
		Thread.sleep(4000);

		driver.findElement(By.xpath("//android.widget.ImageView[contains(@content-desc,'IDEA')]")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//android.view.View[@content-desc=\"Modify\"]")).click();
		Thread.sleep(3000);

		touchAction.tap(PointOption.point(763, 517)).perform();
		Thread.sleep(8000);

		driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"MODIFY\"]")).click();

		driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"CONFIRM\"]")).click();

		driver.findElement(By.xpath("//android.widget.ImageView[contains(@content-desc,'IDEA')]")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//android.view.View[@content-desc=\"Cancel\"]")).click();

		driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"YES\"]")).click();

	}

	@When("User Delete Scrip")
	public void user_delete_scrip() throws InterruptedException {

		Thread.sleep(1000);

		// driver.findElement(By.xpath("//android.view.View[contains(@content-desc,'IDEA')]")).click();
		TouchAction touchAction = new TouchAction(driver);
		Thread.sleep(1000);

		touchAction.tap(PointOption.point(612, 759)).perform();
		Thread.sleep(6000);

	}

	@When("User Click Tools")
	public void user_click_tools() throws InterruptedException {
		Thread.sleep(2000);

		TouchAction touchAction = new TouchAction(driver);

		touchAction.tap(PointOption.point(754, 2243)).perform();
		Thread.sleep(1000);

	}

	@When("User Click World Market")
	public void user_click_world_market() {

		driver.findElement(
				By.xpath("//android.webkit.WebView[@text=\"Tools\"]/android.view.View[1]/android.view.View[1]"))
				.click();
	}

	@When("User Click Commodities , Forex and crypto")
	public void user_click_commodities_forex_and_crypto() throws InterruptedException {
		Thread.sleep(8000);

		driver.findElement(By.xpath("//android.view.View[@text=\"Commodities\"]")).click();
		Thread.sleep(4000);

		driver.findElement(By.xpath("//android.widget.Button[@text=\"All\"]")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//android.view.View[@text=\"Forex\"]")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//android.widget.Button[@text=\"All\"]")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//android.view.View[@text=\"Crypto\"]")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//android.widget.Button[@text=\"All\"]")).click();

	}

	@When("User Navigate to Tools Home Page")
	public void user_navigate_to_tools_home_page() {

		driver.findElement(By.xpath("//android.widget.Image[@text=\"back\"]")).click();
	}

	@When("User Click Result Calendar")
	public void user_click_result_calendar() {

		driver.findElement(
				By.xpath("//android.webkit.WebView[@text=\"Tools\"]/android.view.View[1]/android.view.View[14]"))
				.click();
	}

	@When("User Click ForthComing , Historical and Today")
	public void user_click_forth_coming_historical_and_today() throws InterruptedException {
		Thread.sleep(20000);
		System.out.println("Result Calendar");
	}

	@When("User Click Ban List and Check")
	public void user_click_ban_list_and_check() throws InterruptedException {
		Thread.sleep(1000);

		driver.findElement(By.xpath("//android.widget.TextView[@text=\"Ban List\"]")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//android.view.View[@text=\"Possible Entrance\"]")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//android.view.View[@text=\"Possible Exits\"]")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//android.view.View[@text=\"All\"]")).click();

	}

	@When("User Click Cross Currency and Check")
	public void user_click_cross_currency_and_check() {
		driver.findElement(By.xpath("//android.widget.TextView[@text=\"Cross Currency\"]")).click();

		int startX = 566;
		int startY = 1039;
		int endX = 985;
		int endY = 1995;

		// Perform the swipe
		new TouchAction<>(driver).press(PointOption.point(startX, startY))
				.waitAction(WaitOptions.waitOptions(Duration.ofSeconds(1))).moveTo(PointOption.point(endX, endY))
				.release().perform();

	}

	@When("User Click Forex Heat and Check")
	public void user_click_forex_heat_and_check() {

		driver.findElement(
				By.xpath("//android.webkit.WebView[@text=\"Tools\"]/android.view.View[1]/android.view.View[10]"))
				.click();

		int startX1 = 566;
		int startY1 = 1039;
		int endX1 = 985;
		int endY1 = 1995;

		new TouchAction<>(driver).press(PointOption.point(startX1, startY1))
				.waitAction(WaitOptions.waitOptions(Duration.ofSeconds(1))).moveTo(PointOption.point(endX1, endY1))
				.release().perform();
	}

	@When("User Click Demo Videos and Check")
	public void user_click_demo_videos_and_check() {

		driver.findElement(By.xpath("//android.widget.TextView[@text=\"Demo Videos\"]")).click();

		driver.activateApp("com.google.android.youtube");

		driver.findElement(By.xpath("//android.widget.ImageButton[@content-desc=\"Navigate up\"]")).click();

	}

	@When("User Click Support and Check")
	public void user_click_world_support_and_check() throws InterruptedException, AWTException {

		driver.findElement(By.xpath("//android.widget.TextView[@text=\"Support\"]")).click();

		driver.activateApp("com.android.chrome");
		Thread.sleep(3000);

		driver.findElement(By.xpath("(//android.widget.TextView[@text=\"Hindi\"])[2]")).click();
		Thread.sleep(3000);

		driver.findElement(By.xpath("//android.widget.TextView[@text=\"अंग्रेज़ी\"]")).click();

		Robot robot = new Robot();

		for (int i = 1; i <= 10; i++) {
			robot.keyPress(KeyEvent.VK_DOWN);
			robot.keyRelease(KeyEvent.VK_DOWN);

		}

		for (int i = 1; i <= 10; i++) {
			robot.keyPress(KeyEvent.VK_UP);
			robot.keyRelease(KeyEvent.VK_UP);

		}

		driver.activateApp("app.rocket.com");

	}

	@When("User Click marginCalculator and Check")
	public void user_click_margin_calculator_and_check() throws InterruptedException, AWTException {

		driver.findElement(By.xpath("//android.widget.TextView[@text=\"Margin Calculator\"]")).click();

		driver.activateApp("com.android.chrome");
		Thread.sleep(3000);
		Robot robot = new Robot();

		for (int i = 1; i <= 23; i++) {
			Thread.sleep(1000);

			robot.keyPress(KeyEvent.VK_DOWN);
			robot.keyRelease(KeyEvent.VK_DOWN);

		}
		driver.activateApp("app.rocket.com");

	}

	@When("User Click global and Check")
	public void user_click_global_and_check() throws AWTException, InterruptedException {
		Thread.sleep(5000);

		WebElement element = driver.findElement(
				By.xpath("//android.webkit.WebView[@text=\"Tools\"]/android.view.View[1]/android.view.View[12]"));

		element.click();
		Thread.sleep(8000);

		driver.findElement(By.xpath(
				"//android.view.View[@text=\"Invest In Global Stock Markets And ETF's With Us At Zero Charges\"]/android.view.View[3]/android.view.View[4]"))
				.click();
		for (int i = 1; i <= 16; i++) {
			Thread.sleep(1000);
			Robot robot1 = new Robot();

			robot1.keyPress(KeyEvent.VK_DOWN);
			robot1.keyRelease(KeyEvent.VK_DOWN);

		}
	}

	@When("User Click Basket and Check")
	public void user_click_basket_and_check() throws InterruptedException {

		driver.findElement(By.xpath("//android.widget.TextView[@text=\"Basket\"]")).click();
		Thread.sleep(3000);

		driver.findElement(By.xpath("//android.widget.Button[@text=\"Default Baskets\"]")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//android.widget.Button[@text=\"My Baskets\"]")).click();

		driver.findElement(By.xpath("//android.widget.Button[@text=\"Add Basket\"]")).click();

		driver.findElement(By.xpath(
				"//android.view.View[@text=\"Rocket\"]/android.view.View[2]/android.view.View/android.view.View/android.view.View/android.widget.EditText[1]"))
				.click();
		Thread.sleep(1000);

		driver.findElement(By.xpath(
				"//android.view.View[@text=\"Rocket\"]/android.view.View[2]/android.view.View/android.view.View/android.view.View/android.widget.EditText[1]"))
				.sendKeys("Testing purpose");

		driver.findElement(By.xpath("//android.widget.Button[@text=\"Add\"]")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//android.widget.Button[@text=\"CLOSE\"]")).click();

	}

	@When("User add scrip and click price alert {string}")
	public void user_add_scrip_and_click_price_alert(String string) throws InterruptedException {
//		driver.findElement(By.xpath("//android.widget.ImageView[@content-desc=\"Search\"]")).click();
//
//		Thread.sleep(4000);
//
//		driver.findElement(By.xpath("//android.widget.EditText")).sendKeys(string);
//		Thread.sleep(3000);
//	
//		driver.findElement(By.xpath(
//				"//android.view.View/android.view.View[10]//android.view.View/android.view.View[1]/android.widget.ImageView"))
//				.click();
//		Thread.sleep(2000);
//
//		driver.findElement(By.xpath("//android.widget.ImageView[@index='2']")).click();
//		Thread.sleep(2000);

		driver.findElement(By.xpath("//android.view.View[contains(@content-desc,'IDEA')]")).click();
		Thread.sleep(2000);

		TouchAction touchAction = new TouchAction(driver);

		touchAction.tap(PointOption.point(223, 735)).perform();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//android.widget.ImageView[@content-desc=\"Set Alert\"]")).click();
		Thread.sleep(5000);

		touchAction.tap(PointOption.point(199, 1750)).perform();
		touchAction.tap(PointOption.point(218, 1760)).perform();

		Thread.sleep(8000);

		driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Save\"]")).click();

		driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"CLOSE\"]")).click();
		Thread.sleep(3000);

		touchAction.tap(PointOption.point(43, 171)).perform();

	}

	@When("User Click priceAlert and Check")
	public void user_click_price_alert_and_check() throws InterruptedException {

		driver.findElement(By.xpath("//android.widget.TextView[@text=\"Price Alert\"]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//android.widget.Button[@text=\"Current\"]")).click();
	}

	@When("User Search {string} and click Futures")
	public void user_search_and_click_futures(String string) throws InterruptedException {
		Thread.sleep(1000);

		driver.findElement(By.xpath("//android.widget.ImageView[@content-desc=\"Search\"]")).click();

		Thread.sleep(4000);

		driver.findElement(By.xpath("//android.widget.EditText")).sendKeys(string);
		Thread.sleep(3000);

		driver.findElement(By.xpath("//android.view.View[@content-desc=\"FUTURES\"]")).click();

	}

	@When("User Click Add {string} and clear Search box")
	public void user_click_add_and_clear_search_box(String string) throws InterruptedException {

		driver.findElement(By.xpath("//android.view.View[contains(@content-desc,'" + string
				+ "')]//following-sibling::android.widget.ImageView")).click();

		driver.findElement(By.xpath("//android.view.View[@content-desc=\"CLEAR\"]")).click();
		TouchAction touchAction = new TouchAction(driver);

		touchAction.tap(PointOption.point(81, 194)).perform();
		Thread.sleep(2000);

		// driver.findElement(By.xpath("//android.widget.ImageView[@resource-id=\"app.rocket.com:id/ivClose\"]")).click();
	}

	@When("User Click {string} i icon and check F&O")
	public void user_click_i_icon_and_check_f_o(String string) throws InterruptedException {

		Thread.sleep(2000);

		TouchAction touchAction = new TouchAction(driver);

		touchAction.tap(PointOption.point(133, 564)).perform();

		Thread.sleep(2000);

		touchAction.tap(PointOption.point(237, 749)).perform();
		Thread.sleep(2000);
	}

	@When("User Set Alert , Select Greater than and High , enter amount and Save")
	public void user_set_alert_select_greater_than_and_high_enter_amount_and_save() throws InterruptedException {

		driver.findElement(By.xpath("//android.widget.ImageView[@content-desc=\"Set Alert\"]")).click();

		driver.findElement(By.xpath("//android.view.View[@content-desc=\"High\"]")).click();
		Thread.sleep(2000);

		WebElement element = driver.findElement(By.xpath("//android.view.View[contains(@content-desc,'ADD ALERT')]"));

		String attribute = element.getAttribute("content-desc");

		System.out.println(attribute);

		// Remove unwanted characters and spaces
		String cleanedString = attribute.replaceAll("[^0-9,\\.]", "").replaceAll("\\s+", "");

		// Replace comma with empty string and parse the number
		String numberString = cleanedString.replace(",", "");
		double number = Double.parseDouble(numberString);

		// Add 5 to the number
		double result = number + 5;

		String resultString = String.format("%.2f", result);

		// Print the result string
		System.out.println(resultString);
		// Print the result formatted to two decimal places
		System.out.printf("%.2f%n", result);
		driver.findElement(By.xpath("//android.widget.EditText[@bounds='[60,1656][1020,1800]']")).click();
		Thread.sleep(3000);

		driver.findElement(By.xpath("//android.widget.EditText[@bounds='[60,1003][1020,1147]']"))
				.sendKeys(resultString);
		Thread.sleep(2000);

		driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Save\"]")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"CLOSE\"]")).click();
	}

	@When("User Set Alert, Select Less , enter amount and save")
	public void user_set_alert_select_less_enter_amount_and_save() throws InterruptedException {
		driver.findElement(By.xpath("//android.widget.ImageView[@content-desc=\"Set Alert\"]")).click();

		driver.findElement(By.xpath("//android.widget.ImageView[@content-desc=\"Less than\"]")).click();

		driver.findElement(By.xpath("//android.view.View[@content-desc=\"High\"]")).click();

		WebElement element = driver.findElement(By.xpath("//android.view.View[contains(@content-desc,'ADD ALERT')]"));

		// Get the value of the "content-desc" attribute
		String attribute = element.getAttribute("content-desc");
		System.out.println("Original attribute: " + attribute);

		// Remove unwanted characters and spaces
		String cleanedString = attribute.replaceAll("[^0-9,\\.]", "").replaceAll("\\s+", "");

		// Replace comma with empty string and parse the number
		String numberString = cleanedString.replace(",", "");

		// Convert to double
		double number = Double.parseDouble(numberString);

		// Subtract 5 from the number
		double result = number - 5;

		// Convert the result to a string with two decimal places
		String resultString = String.format("%.2f", result);

		// Print the result string
		System.out.println("Result after subtraction: " + resultString);

		driver.findElement(By.xpath("//android.widget.EditText[@bounds='[60,1656][1020,1800]']")).click();
		Thread.sleep(8000);

		driver.findElement(By.xpath("//android.widget.EditText[@bounds='[60,1003][1020,1147]']"))
				.sendKeys(resultString);
		Thread.sleep(8000);

		driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Save\"]")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"CLOSE\"]")).click();

		TouchAction touchAction = new TouchAction(driver);

		touchAction.tap(PointOption.point(52, 166)).perform();
	}

	@When("User Delete Future Scrip")
	public void user_delete_future_scrip() throws InterruptedException {
		TouchAction touchAction = new TouchAction(driver);

		touchAction.tap(PointOption.point(133, 564)).perform();

		Thread.sleep(2000);
		touchAction.tap(PointOption.point(612, 754)).perform();

	}

	@When("User Click TrustedPartners and check")
	public void user_click_trusted_partners_and_check() throws InterruptedException, AWTException {

		driver.findElement(By.xpath("//android.widget.TextView[@text=\"Trusted Partners\"]")).click();

		driver.activateApp("com.android.chrome");
		Thread.sleep(4000);

		driver.findElement(By.xpath("//android.widget.TextView[@text=\"DARK\"]")).click();
		Thread.sleep(2000);

		for (int i = 1; i <= 16; i++) {
			Thread.sleep(1000);
			Robot robot1 = new Robot();

			robot1.keyPress(KeyEvent.VK_DOWN);
			robot1.keyRelease(KeyEvent.VK_DOWN);

		}
	}

	@When("User Navigate to Tools Page Again")
	public void user_navigate_to_tools_page_again() {

		driver.activateApp("app.rocket.com");

	}

	@When("User Click Univ")
	public void user_click_univ() {

		driver.findElement(By.xpath("//android.widget.TextView[@text=\"Univ\"]")).click();
	}

	@When("User Click Investment Basics and Check")
	public void user_click_investment_basics_and_check() throws InterruptedException, AWTException {

		driver.findElement(By.xpath("//android.widget.TextView[@text=\"INVESTMENT BASICS\"]")).click();
		Thread.sleep(5000);

		for (int i = 1; i <= 18; i++) {
			Thread.sleep(1000);
			Robot robot1 = new Robot();

			robot1.keyPress(KeyEvent.VK_DOWN);
			robot1.keyRelease(KeyEvent.VK_DOWN);

		}
		driver.findElement(By.xpath("//android.widget.TextView[@text=\"Reload\"]")).click();
	}

	@When("User Click Asset Classes")
	public void user_click_asset_classes() throws InterruptedException, AWTException {
		Thread.sleep(5000);

		driver.findElement(By.xpath("//android.widget.TextView[@text=\"ASSET CLASSES\"]")).click();
		Thread.sleep(5000);

		for (int i = 1; i <= 18; i++) {
			Thread.sleep(1000);
			Robot robot1 = new Robot();

			robot1.keyPress(KeyEvent.VK_DOWN);
			robot1.keyRelease(KeyEvent.VK_DOWN);

		}
		Thread.sleep(1000);

		driver.findElement(By.xpath("//android.widget.TextView[@text=\"Reload\"]")).click();
		Thread.sleep(5000);

	}

	@When("User Click Investment Vehicles and Check")
	public void user_click_investment_vehicles_and_check() throws InterruptedException, AWTException {
		driver.findElement(By.xpath("//android.widget.TextView[@text=\"INVESTMENT VEHICLES\"]")).click();

		Thread.sleep(5000);
		for (int i = 1; i <= 18; i++) {
			Thread.sleep(1000);
			Robot robot1 = new Robot();

			robot1.keyPress(KeyEvent.VK_DOWN);
			robot1.keyRelease(KeyEvent.VK_DOWN);

		}

		driver.findElement(By.xpath("//android.widget.TextView[@text=\"Reload\"]")).click();
		Thread.sleep(5000);

	}

	@When("User Click Fundamental Analysis and Check")
	public void user_click_fundamental_analysis_and_check() throws InterruptedException, AWTException {
		driver.findElement(By.xpath("//android.widget.TextView[@text=\"FUNDAMENTAL ANALYSIS\"]")).click();

		Thread.sleep(5000);

		for (int i = 1; i <= 10; i++) {
			Thread.sleep(1000);
			Robot robot1 = new Robot();

			robot1.keyPress(KeyEvent.VK_DOWN);
			robot1.keyRelease(KeyEvent.VK_DOWN);

		}
		driver.findElement(By.xpath("//android.widget.TextView[@text=\"Reload\"]")).click();
		Thread.sleep(5000);

	}

	@When("User Click Technical Analysis and Check")
	public void user_click_technical_analysis_and_check() throws InterruptedException, AWTException {
		driver.findElement(By.xpath("//android.widget.TextView[@text=\"TECHNICAL ANALYSIS\"]")).click();

		Thread.sleep(5000);
		for (int i = 1; i <= 10; i++) {
			Thread.sleep(1000);
			Robot robot1 = new Robot();

			robot1.keyPress(KeyEvent.VK_DOWN);
			robot1.keyRelease(KeyEvent.VK_DOWN);

		}

		driver.findElement(By.xpath("//android.widget.TextView[@text=\"Reload\"]")).click();

		Thread.sleep(5000);

	}

	@When("User Click All about option and Check")
	public void user_click_all_about_option_and_check() throws AWTException, InterruptedException {
		driver.findElement(By.xpath("//android.widget.TextView[@text=\"ALL ABOUT OPTION\"]")).click();

		Thread.sleep(5000);
		for (int i = 1; i <= 10; i++) {
			Thread.sleep(1000);
			Robot robot1 = new Robot();

			robot1.keyPress(KeyEvent.VK_DOWN);
			robot1.keyRelease(KeyEvent.VK_DOWN);

		}

		driver.findElement(By.xpath("//android.widget.TextView[@text=\"Reload\"]")).click();

		Thread.sleep(5000);

	}

	@When("User Click Portfolio and Strategies and Check")
	public void user_click_portfolio_and_strategies_and_check() throws AWTException, InterruptedException {
		driver.findElement(By.xpath("//android.widget.TextView[@text=\"PORTFOLIO & STRATEGIES\"]")).click();

		Thread.sleep(5000);
		for (int i = 1; i <= 10; i++) {
			Thread.sleep(1000);
			Robot robot1 = new Robot();

			robot1.keyPress(KeyEvent.VK_DOWN);
			robot1.keyRelease(KeyEvent.VK_DOWN);

		}

		driver.findElement(By.xpath("//android.widget.TextView[@text=\"Reload\"]")).click();

		driver.findElement(By.xpath("//android.widget.Image[@text=\"back\"]")).click();
		Thread.sleep(3000);

	}

	@When("User Click API and Check")
	public void user_click_api_and_check() throws InterruptedException, AWTException {

		driver.findElement(By.xpath("//android.widget.TextView[@text=\"API\"]")).click();

		driver.activateApp("com.android.chrome");
		Thread.sleep(4000);

		driver.findElement(By.xpath("//android.widget.TextView[@text=\"DARK\"]")).click();
		Thread.sleep(2000);
		for (int i = 1; i <= 10; i++) {
			Thread.sleep(1000);
			Robot robot1 = new Robot();

			robot1.keyPress(KeyEvent.VK_DOWN);
			robot1.keyRelease(KeyEvent.VK_DOWN);

		}
	}

	@When("User Click Buyback and Check")
	public void user_click_buyback_and_check() throws InterruptedException, AWTException {
		Thread.sleep(5000);

		WebElement element = driver.findElement(
				By.xpath("//android.webkit.WebView[@text=\"Tools\"]/android.view.View[1]/android.view.View[17]"));

		element.click();
		Thread.sleep(6000);
		driver.activateApp("com.android.chrome");

		Thread.sleep(5000);
		TouchAction touchAction = new TouchAction(driver);

		touchAction.tap(PointOption.point(764, 702)).perform();

	}

	@When("User Click Mutual Funds")
	public void user_click_mutual_funds() throws InterruptedException {

		driver.findElement(By.xpath("//android.widget.TextView[@text=\"Mutual Funds\"]")).click();

		Thread.sleep(2000);

	}

	@When("User Click Explore and search {string} and add")
	public void user_click_explore_and_search_and_add(String string) throws InterruptedException {

		driver.findElement(By.xpath("//android.view.View[@text=\"  Explore\"]")).click();

		WebElement element = driver.findElement(By.xpath(
				"(//android.view.View[@text=\"  Explore\"])[2]/android.view.View/android.view.View[2]/android.widget.EditText"));
		element.click();
		Thread.sleep(2000);
		element.sendKeys(string);
	}

	@When("User Click Watchlist and click the plan {string}")
	public void user_click_watchlist_and_click_the_plan(String string) throws InterruptedException {
		Thread.sleep(2000);
		TouchAction touchAction = new TouchAction(driver);

		touchAction.tap(PointOption.point(1001, 2177)).perform();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//android.widget.TextView[@text=\"" + string + "\"]")).click();

	}

	@When("User Click One Time and enter amount and pay now")
	public void user_click_one_time_and_enter_amount_and_pay_now() throws InterruptedException {
		Thread.sleep(2000);

		driver.findElement(By.xpath("//android.widget.TextView[@text=\"One-Time\"]")).click();
		Thread.sleep(5000);

		driver.findElement(By.xpath("//android.widget.EditText[@text=\"0\"]")).click();

		TouchAction touchAction = new TouchAction(driver);

		touchAction.tap(PointOption.point(157, 1712)).perform();
		touchAction.tap(PointOption.point(413, 2172)).perform();
		touchAction.tap(PointOption.point(413, 2172)).perform();
		touchAction.tap(PointOption.point(413, 2172)).perform();

		Thread.sleep(2000);

		driver.findElement(By.xpath("//android.widget.Button[@text=\"Pay Now\"]")).click();
		Thread.sleep(2000);

	}

	@When("User Click UPI  and Enter UPI ID and click pay via api")
	public void user_click_upi_and_enter_upi_id_and_click_pay_via_api() throws InterruptedException {

		driver.findElement(By.xpath("//android.widget.TextView[@text=\"     UPI\"]")).click();

		WebElement element = driver.findElement(By.xpath(
				"(//android.view.View[@text=\"Mutual Funds\"])[2]/android.view.View/android.view.View/android.view.View[8]/android.widget.ListView/android.view.View[1]/android.view.View[3]/android.widget.EditText"));
		element.sendKeys("venketsmart4848@okhdfcbank");
		Thread.sleep(2000);

		driver.findElement(By.xpath("//android.widget.Button[@text=\"PAY VIA UPI\"]")).click();

	}

	@When("User Click Cancel payment and go back to watchlist and delete plan")
	public void user_click_cancel_payment_and_go_back_to_watchlist_and_delete_plan() throws InterruptedException {
		Thread.sleep(2000);

		driver.findElement(By.xpath("//android.widget.TextView[@text=\"CANCEL PAYMENT\"]")).click();

	}

	@When("User Click IPO")
	public void user_click_ipo() throws InterruptedException {
		Thread.sleep(2000);

		driver.findElement(By.xpath("//android.widget.TextView[@text=\"IPO\"]")).click();
	}

	@When("User Choose Any one of the Current IOPs {string} and click Apply")
	public void user_choose_any_one_of_the_current_io_ps_and_click_apply(String string) throws InterruptedException {
		Thread.sleep(2000);

		driver.findElement(By.xpath("(//android.widget.Button[@text=\"Apply\"])[1]")).click();

	}

	@When("User enter UPI ID {string} and click cut off")
	public void user_enter_upi_id_and_click_cut_off(String string) throws InterruptedException {
		Thread.sleep(4000);

//		WebElement element = driver.findElement(By.xpath("//android.widget.TextView[contains(@text,'Min Qty(Lot Size)')]"));
//		String text = element.getText();
//		
//		System.out.println(text);
//		
//		Thread.sleep(500);
//

		// Thread.sleep(5500);

		TouchAction touchAction = new TouchAction(driver);

		touchAction.tap(PointOption.point(645, 1447)).perform();

		Thread.sleep(500);
		touchAction.tap(PointOption.point(142, 1722)).perform();// 1
		// touchAction.tap(PointOption.point(674, 1869)).perform();// 6

		touchAction.tap(PointOption.point(408, 1726)).perform(); // 2
		touchAction.tap(PointOption.point(403, 2177)).perform();// 0
		touchAction.tap(PointOption.point(403, 2177)).perform(); // 0
		// touchAction.tap(PointOption.point(403, 2177)).perform();//0
		Thread.sleep(500);

		driver.findElement(By.xpath(
				"//android.view.View[@text=\"IPO\"]/android.view.View/android.view.View[1]/android.view.View/android.view.View[2]/android.widget.EditText"))
				.click();
		driver.findElement(By.xpath(
				"//android.view.View[@text=\"IPO\"]/android.view.View/android.view.View[1]/android.view.View/android.view.View[2]/android.widget.EditText"))
				.sendKeys(string);

		driver.findElement(By.xpath("//android.widget.CheckBox")).click();
		Thread.sleep(1500);

		touchAction.tap(PointOption.point(911, 1594)).perform();
		Thread.sleep(1500);

		// touchAction.tap(PointOption.point(911, 1072)).perform();

		// driver.findElement(By.xpath("//android.view.View[@text=\"IPO\"]/android.view.View/android.view.View[1]/android.view.View/android.view.View[2]/android.view.View[3]/android.view.View[1]/android.widget.EditText")).click();

	}

	@When("User click agree and submit")
	public void user_click_agree_and_submit() throws InterruptedException, AWTException {
		Thread.sleep(4000);
		org.openqa.selenium.Dimension dimension = driver.manage().window().getSize();

		int startX = dimension.width / 2;
		int startY = (int) (dimension.height * 0.8);
		int endX = dimension.width / 2;
		int endY = (int) (dimension.height * 0.2);

		TouchAction action = new TouchAction(driver);
		action.press(PointOption.point(startX, startY)).waitAction(WaitOptions.waitOptions(Duration.ofSeconds(1)))
				.moveTo(PointOption.point(endX, endY)).release().perform();

		Thread.sleep(2000);

		driver.findElement(By.xpath("//android.widget.CheckBox[@text=\"I agree to the\"]")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//android.widget.Button[@text=\"SUBMIT\"]")).click();

		action.tap(PointOption.point(300, 1916)).perform();

	}

	@When("User click Position and Holding {string}")
	public void user_click_position_and_holding(String string) throws InterruptedException {

		Thread.sleep(5000);
		TouchAction touchAction = new TouchAction(driver);

		touchAction.tap(PointOption.point(432, 2189)).perform();

		Thread.sleep(2000);

		WebElement element2 = driver.findElement(By.xpath("//android.view.View[contains(@content-desc,'Position')]"));
		element2.click();

		Thread.sleep(2000);

		WebElement element = driver
				.findElement(By.xpath("(//android.view.View[contains(@content-desc,'" + string + "')])[1]"));

		String text = element.getText();
		System.out.println(text);
		Thread.sleep(2000);

		String attribute = element.getAttribute("content-desc");
		System.out.println(attribute);

		Thread.sleep(2000);

		String[] lines = attribute.split("\n");

		// Extracting the values directly in the main method
		double quantity = 0;
		double mtm = 0;
		double pnl = 0;
		double buy = 0;
		double sell = 0;
		double bpl = 0;
		double costPrice = 0;
		double ltp = 0;

		for (int i = 0; i < lines.length; i++) {
			if (lines[i].equals("Qty")) {
				quantity = Double.parseDouble(lines[i - 1].trim().replace(" ", ""));
				quantity = Math.abs(quantity); // Convert to absolute value
			} else if (lines[i].contains("MTM")) {
				mtm = Double.parseDouble(lines[i + 1].trim().replace("₹", "").replace(" ", ""));
			} else if (lines[i].contains("P&L")) {
				pnl = Double.parseDouble(lines[i].substring(lines[i].indexOf("₹") + 1).trim().replace(" ", ""));
			} else if (lines[i].contains("B/S Avg")) {
				String[] bsValues = lines[i + 1].trim().split("/");
				buy = Double.parseDouble(bsValues[0].trim().replace(" ", ""));
				sell = Double.parseDouble(bsValues[1].trim().replace(" ", ""));
			} else if (lines[i].contains("BPL")) {
				bpl = Double.parseDouble(lines[i + 1].trim().replace("₹", "").replace(" ", ""));
			} else if (lines[i].contains("Cost price")) {
				costPrice = Double.parseDouble(lines[i + 1].trim().replace(" ", ""));
			} else if (lines[i].contains("LTP")) {
				ltp = Double.parseDouble(lines[i + 1].split(" ")[0].trim().replace(" ", ""));
			}
		}

		DecimalFormat df = new DecimalFormat("#0.00");

		System.out.println("Quantity = " + df.format(quantity));
		System.out.println("MTM = " + df.format(mtm));
		System.out.println("P&L = " + df.format(pnl));
		System.out.println("Buy = " + df.format(buy));
		System.out.println("Sell = " + df.format(sell));
		System.out.println("BPL = " + df.format(bpl));
		System.out.println("Cost price = " + df.format(costPrice));
		System.out.println("LTP = " + df.format(ltp));

		// Determine which value to use for calculation
		double factor = (buy != 0) ? buy : (sell != 0) ? sell : 0;
		double result = factor - ltp;
		double result2 = result * quantity;

		System.out.println("Factor = " + df.format(factor));
		System.out.println("Result = " + df.format(result));
		System.err.println(
				">>>>>>>>>>>>>>>>>Verify MTM value is equal to = ltp -(buy or sell) x quantity <<<<<<<<<<<<<<<<<<<<<<");

		// Verify MTM before decimal value is equal to result
		int mtmBeforeDecimal = (int) Math.abs(mtm);
		int resultBeforeDecimal = (int) Math.abs(result2);
		boolean isEqual = mtmBeforeDecimal == resultBeforeDecimal;

		System.out.println("MTM before decimal = " + mtmBeforeDecimal);
		System.out.println("Result before decimal = " + resultBeforeDecimal);
		System.out.println("MTM verification result: " + isEqual);

		System.err.println(
				">>>>>>>>>>>>>>>>>Verify P&L value is equal to = ltp -(buy or sell) x quantity <<<<<<<<<<<<<<<<<<<<<<");
		int pnlBeforeDecimal = (int) Math.abs(pnl);
		boolean isEqual2 = pnlBeforeDecimal == resultBeforeDecimal;

		System.out.println("MTM before decimal = " + pnlBeforeDecimal);
		System.out.println("Result before decimal = " + resultBeforeDecimal);
		System.out.println("MTM verification result: " + isEqual2);

	}

	@When("User click Position and check closed Position for {string} and check")
	public void user_click_position_and_check_closed_position_for_and_check(String string) throws InterruptedException {

		Thread.sleep(5000);
		TouchAction touchAction = new TouchAction(driver);

		touchAction.tap(PointOption.point(432, 2189)).perform();

		Thread.sleep(2000);

		WebElement element2 = driver.findElement(By.xpath("//android.view.View[contains(@content-desc,'Position')]"));
		element2.click();

		Thread.sleep(5000);

		WebElement element = driver
				.findElement(By.xpath("(//android.view.View[contains(@content-desc,'" + string + "')])[1]"));
		element.click();

		Thread.sleep(4000);
		org.openqa.selenium.Dimension dimension = driver.manage().window().getSize();

		int startX = dimension.width / 2;
		int startY = (int) (dimension.height * 0.8);
		int endX = dimension.width / 2;
		int endY = (int) (dimension.height * 0.2);

		TouchAction action = new TouchAction(driver);
		action.press(PointOption.point(startX, startY)).waitAction(WaitOptions.waitOptions(Duration.ofSeconds(1)))
				.moveTo(PointOption.point(endX, endY)).release().perform();

		Thread.sleep(2000);

//		 List<WebElement> elements = driver.findElements(By.xpath("//android.widget.ScrollView//android.view.View"));
//
//	        for (WebElement element1 : elements) {
//	            String contentDesc = element1.getAttribute("content-desc");
//	            if (contentDesc != null && !contentDesc.isEmpty()) {
//	                System.out.println("Content-desc: " + contentDesc);
//	            }
//	            
//	    		Thread.sleep(2000);
//	    		
//	        }
//	        
//	        
//	        }
		List<WebElement> elements = driver.findElements(By.xpath("//android.widget.ScrollView//android.view.View"));

		// List to store content-desc values
		List<String> contentDescValues = new ArrayList<>();

		for (WebElement element1 : elements) {
			String contentDesc = element1.getAttribute("content-desc");
			if (contentDesc != null && !contentDesc.isEmpty()) {
				System.out.println("Content-desc: " + contentDesc);
				contentDescValues.add(contentDesc);
			}

			Thread.sleep(2000); // Adding sleep inside the loop
		}

		// Print the collected content-desc values after the loop
		System.out.println("Collected content-desc values:");
		for (String value : contentDescValues) {
			System.out.println(value);
		}
		System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
		System.out.println("Collected content-desc values:");
		System.out.println(contentDescValues.toString());

		// Variables to store specific values
		String avgBuyPrice = null;
		String avgSellPrice = null;
		String totalBuyQty = null;
		String totalSellQty = null;
		String avgPL = null;

		// Extract the required values
		for (int i = 0; i < contentDescValues.size(); i++) {
			if (contentDescValues.get(i).contains("Avg. Buy price")) {
				avgBuyPrice = contentDescValues.get(i + 1);
			} else if (contentDescValues.get(i).contains("Avg. Sell price")) {
				avgSellPrice = contentDescValues.get(i + 1);
			} else if (contentDescValues.get(i).contains("Total Buy qty")) {
				totalBuyQty = contentDescValues.get(i + 1);
			} else if (contentDescValues.get(i).contains("Total Sell qty")) {
				totalSellQty = contentDescValues.get(i + 1);
			} else if (contentDescValues.get(i).contains("Avg. P&L")) {
				avgPL = contentDescValues.get(i + 1);
			}
		}

		// Print the extracted values
		if (avgBuyPrice != null) {
			System.out.println("Avg. Buy price: " + avgBuyPrice);
		}
		if (avgSellPrice != null) {
			System.out.println("Avg. Sell price: " + avgSellPrice);
		}
		if (totalBuyQty != null) {
			System.out.println("Total Buy qty: " + totalBuyQty);
		}
		if (totalSellQty != null) {
			System.out.println("Total Sell qty: " + totalSellQty);
		}
		if (avgPL != null) {
			System.out.println("Avg. P&L: " + avgPL);
		}
		if (avgBuyPrice != null && avgSellPrice != null && totalBuyQty != null && avgPL != null) {
			try {
				double avgBuyPrice1 = Double.parseDouble(avgBuyPrice);
				double avgSellPrice1 = Double.parseDouble(avgSellPrice);
				int totalBuyQty1 = Integer.parseInt(totalBuyQty);
				double avgPL1 = Double.parseDouble(avgPL);

				double calculatedResult = (avgSellPrice1 - avgBuyPrice1) * totalBuyQty1;
				System.out.println("Calculated result: " + calculatedResult);

				int calculatedResultIntPart = (int) calculatedResult;
				int avgPLIntPart = (int) avgPL1;

				System.out.println(calculatedResultIntPart);
				System.out.println("Integer part of Calculated result: " + calculatedResultIntPart);
				System.out.println("Integer part of Avg. P&L: " + avgPLIntPart);

				if (calculatedResultIntPart == avgPLIntPart) {
					System.out.println("The Avg. P&L : " + avgPL1 + " " + "is equals to "
							+ "Sellprice - Buy Price * Qty value : " + calculatedResult);
				} else {
					System.out.println("The Avg. P&L : " + avgPL1 + " " + "is equals to "
							+ "Sellprice - Buy Price * Qty value : " + calculatedResult);
				}

				touchAction.tap(PointOption.point(43, 171)).perform();

				System.out.println("..................................");

				WebElement element11 = driver
						.findElement(By.xpath("(//android.view.View[contains(@content-desc,'" + string + "')])[1]"));

				String text = element11.getText();
				// System.out.println(text);
				Thread.sleep(2000);

				String attribute = element11.getAttribute("content-desc");
				// System.out.println(attribute);

				Thread.sleep(2000);

				String[] lines = attribute.split("\n");

				// Extracting the values directly in the main method
				double quantity = 0;
				double mtm = 0;
				double pnl = 0;
				double buy = 0;
				double sell = 0;
				double bpl = 0;
				double costPrice = 0;
				double ltp = 0;

				for (int i = 0; i < lines.length; i++) {
					if (lines[i].equals("Qty")) {
						quantity = Double.parseDouble(lines[i - 1].trim().replace(" ", ""));
						quantity = Math.abs(quantity); // Convert to absolute value
					} else if (lines[i].contains("MTM")) {
						mtm = Double.parseDouble(lines[i + 1].trim().replace("₹", "").replace(" ", ""));
					} else if (lines[i].contains("P&L")) {
						pnl = Double.parseDouble(lines[i].substring(lines[i].indexOf("₹") + 1).trim().replace(" ", ""));
					} else if (lines[i].contains("B/S Avg")) {
						String[] bsValues = lines[i + 1].trim().split("/");
						buy = Double.parseDouble(bsValues[0].trim().replace(" ", ""));
						sell = Double.parseDouble(bsValues[1].trim().replace(" ", ""));
					} else if (lines[i].contains("BPL")) {
						bpl = Double.parseDouble(lines[i + 1].trim().replace("₹", "").replace(" ", ""));
					} else if (lines[i].contains("Cost price")) {
						costPrice = Double.parseDouble(lines[i + 1].trim().replace(" ", ""));
					} else if (lines[i].contains("LTP")) {
						ltp = Double.parseDouble(lines[i + 1].split(" ")[0].trim().replace(" ", ""));
					}
				}

				DecimalFormat df = new DecimalFormat("#0.00");

//	        System.out.println("Quantity = " + df.format(quantity));
//	        System.out.println("MTM = " + df.format(mtm));
//	        System.out.println("P&L = " + df.format(pnl));
//	        System.out.println("Buy = " + df.format(buy));
//	        System.out.println("Sell = " + df.format(sell));
//	        System.out.println("BPL = " + df.format(bpl));
//	        System.out.println("Cost price = " + df.format(costPrice));
//	        System.out.println("LTP = " + df.format(ltp));
//	        
				if (bpl == calculatedResultIntPart) {

					System.out.println("Verify The BPL Value : " + bpl + " Is Equals to "
							+ "Sellprice - Buy Price * Qty value : " + calculatedResult);
				}

				else {
					System.out.println("Verify The BPL Value : " + bpl + " Is Not Equals to "
							+ "Sellprice - Buy Price * Qty value : " + calculatedResult);

				}

			} catch (NumberFormatException e) {
				System.out.println("Error parsing numbers: " + e.getMessage());
			}
		}

	}

	@Then("User Verify BPL Equals to Calculated Value")
	public void user_verify_bpl_equals_to_calculated_value() {

		System.out.println("v");
	}

	@When("User click holding and Calcuate Current Today ,PL,Investment,Yesterday PL and Today PL for {string}")
	public void user_click_holding_and_calcuate_current_today_pl_investment_yesterday_pl_and_today_pl_for(String string)
			throws InterruptedException {
		Thread.sleep(5000);
		TouchAction touchAction = new TouchAction(driver);

		touchAction.tap(PointOption.point(432, 2189)).perform();

		Thread.sleep(2000);

		WebElement element2 = driver.findElement(By.xpath("//android.view.View[contains(@content-desc,'Holding')]"));
		element2.click();

		Thread.sleep(5000);

		WebElement element = driver
				.findElement(By.xpath("(//android.widget.ImageView[contains(@content-desc,'" + string + "')])[1]"));
		element.click();
		Thread.sleep(2000);

		List<WebElement> elements = driver.findElements(By.xpath("//android.widget.ScrollView//android.view.View"));

		// List to store content-desc values
		List<String> contentDescValues = new ArrayList<>();

		for (WebElement element1 : elements) {
			String contentDesc = element1.getAttribute("content-desc");
			if (contentDesc != null && !contentDesc.isEmpty()) {
				// System.out.println("Content-desc: " + contentDesc);
				contentDescValues.add(contentDesc);
			}
		}
		// Print the collected content-desc values after the loop
		System.out.println("Collected content-desc values:");
		for (String value : contentDescValues) {
			System.out.println(value);
		}
		System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
		System.out.println("Collected content-desc values:");
		System.out.println(contentDescValues.toString());
		String yesterdayCloseValue = "";
		for (int i = 0; i < contentDescValues.size(); i++) {
			if ("Yesterday Close".equals(contentDescValues.get(i))) {
				yesterdayCloseValue = contentDescValues.get(i + 1);
				break;
			}
		}

		// Print "Yesterday Close" value
		System.out.println("Yesterday Close value: " + yesterdayCloseValue);
		Thread.sleep(1000);

		touchAction.tap(PointOption.point(43, 171)).perform();

		WebElement element11 = driver
				.findElement(By.xpath("(//android.widget.ImageView[contains(@content-desc,'" + string + "')])[1]"));

		String text = element11.getText();
		// System.out.println(text);
		Thread.sleep(2000);

		String attribute = element11.getAttribute("content-desc");
		// System.out.println(attribute);

		Thread.sleep(2000);

		// Define patterns to extract the required values
		Pattern patternLTP = Pattern.compile("LTP\\s*\\n\\s*(\\d+\\.\\d+)");
		Pattern patternPL = Pattern.compile("PL\\s*\\n₹\\s*(\\d+\\.\\d+)");
		Pattern patternQty = Pattern.compile("Qty\\s*\\n(\\d+)");
		Pattern patternAvg = Pattern.compile("Avg\\.\\s*\\n(\\d+\\.\\d+)");
		Pattern patternTodayPL = Pattern.compile("Today PL\\s*\\n₹\\s*(\\d+\\.\\d+)");
		Pattern patternInvVal = Pattern.compile("Inv\\. val\\s*\\n(\\d+\\.\\d+)");
		Pattern patternToday = Pattern.compile("Today\\s*\\n₹\\s*(\\d+\\.\\d+)");

		double ltpValue = 0;
		double plValue = 0;
		int qtyValue = 0;
		double avgValue = 0;
		double todayPlValue = 0;
		double invValValue = 0;
		double todayValue = 0;

		// Extract and print LTP value
		Matcher matcherLTP = patternLTP.matcher(attribute);
		if (matcherLTP.find()) {
			ltpValue = Double.parseDouble(matcherLTP.group(1));
			System.out.println("LTP value : " + ltpValue);
		}

		// Extract and print PL value
		Matcher matcherPL = patternPL.matcher(attribute);
		if (matcherPL.find()) {
			plValue = Double.parseDouble(matcherPL.group(1));
			System.out.println("PL value : " + plValue);
		}

		// Extract and print Qty
		Matcher matcherQty = patternQty.matcher(attribute);
		if (matcherQty.find()) {
			qtyValue = Integer.parseInt(matcherQty.group(1));
			System.out.println("Qty : " + qtyValue);
		}

		// Extract and print Avg
		Matcher matcherAvg = patternAvg.matcher(attribute);
		if (matcherAvg.find()) {
			avgValue = Double.parseDouble(matcherAvg.group(1));
			System.out.println("Avg : " + avgValue);
		}

		// Extract and print Today PL value
		Matcher matcherTodayPL = patternTodayPL.matcher(attribute);
		if (matcherTodayPL.find()) {
			todayPlValue = Double.parseDouble(matcherTodayPL.group(1));
			System.out.println("Today PL value : " + todayPlValue);
		}

		// Extract and print Inv. val
		Matcher matcherInvVal = patternInvVal.matcher(attribute);
		if (matcherInvVal.find()) {
			invValValue = Double.parseDouble(matcherInvVal.group(1));
			System.out.println("Inv. val : " + invValValue);
		}

		// Extract and print Today value
		Matcher matcherToday = patternToday.matcher(attribute);
		if (matcherToday.find()) {
			todayValue = Double.parseDouble(matcherToday.group(1));
			System.out.println("Today value : " + todayValue);
		}

		double calculatedTodayValue = ltpValue * qtyValue;
		System.out.println("Calculated Today value (LTP value * Qty) : " + calculatedTodayValue);

		if ((int) calculatedTodayValue == (int) todayValue) {
			System.err.println("The LTP value * Qty : " + (int) calculatedTodayValue + " is equals to Today Value : "
					+ (int) todayValue);
		} else {
			System.err.println("The LTP value * Qty : " + (int) calculatedTodayValue
					+ " is not equals to Today Value : " + (int) todayValue);
		}

		double calculatedInvestmentValue = qtyValue * avgValue;
		System.out.println("Calculated Investment value (Qty * Avg Value) : " + calculatedInvestmentValue);

		if ((int) calculatedInvestmentValue == (int) invValValue) {
			System.err.println("The Qty * Avg : " + (int) calculatedInvestmentValue
					+ " is equals to Investment Value : " + (int) invValValue);
		} else {
			System.err.println("The Qty * Avg : " + (int) calculatedInvestmentValue
					+ " is not equals to Investment Value : " + (int) invValValue);
		}

		double calculatedPLValue = calculatedTodayValue - calculatedInvestmentValue;
		System.out.println("Calculated (LTP * Qty) - (Inv Value) : " + calculatedPLValue);

		if ((int) calculatedPLValue == (int) plValue) {
			System.err.println("The (LTP * Qty) - (Inv Value) : " + (int) calculatedPLValue
					+ " is equals to PL Value : " + (int) plValue);
		} else {
			System.err.println("The (LTP * Qty) - (Inv Value) : " + (int) calculatedPLValue
					+ " is not equals to PL Value : " + (int) plValue);
		}

		double yesterdayCloseDouble = Double.parseDouble(yesterdayCloseValue);
		double yesterdayPL = (yesterdayCloseDouble * qtyValue) - invValValue;
		System.out.println("Calculated (Yesterday Close * Qty) - Inv. val : " + yesterdayPL);

		double calculatedtodayPL = yesterdayPL - plValue;
		System.out.println(calculatedtodayPL);

		if ((int) calculatedtodayPL == (int) todayPlValue) {
			System.err.println("Yesterday PL - PL : " + (int) calculatedtodayPL + " is equals to Today PL Value : "
					+ (int) todayPlValue);
		} else {
			System.err.println("Yesterday PL - PL : " + (int) calculatedtodayPL + " is equals to Today PL Value : "
					+ (int) todayPlValue);
		}

	}

	@When("User Click try app now")
	public void user_click_try_app_now() throws InterruptedException {

		Thread.sleep(3000);
		System.out.println("hi");

		TouchAction touchAction = new TouchAction(driver);

		touchAction.tap(PointOption.point(512, 1698)).perform();
		Thread.sleep(5000);

		touchAction.tap(PointOption.point(266, 1997)).perform();

		touchAction.tap(PointOption.point(868, 1940)).perform();

	}

	@When("User Click proceed")
	public void user_click_proceed() throws InterruptedException {
		Thread.sleep(2000);

		System.out.println("hello");

		driver.findElement(By.xpath("//android.widget.TextView[@resource-id=\"com.truecaller:id/tv_confirm\"]"))
				.click();
		Thread.sleep(2000);

		WebElement element2 = driver.findElement(By.xpath("//android.view.View[contains(@content-desc,'ACC')]"));
		String attribute = element2.getAttribute("content-desc");
		System.out.println(attribute);
		String text = element2.getText();
		System.out.println(text);

		Thread.sleep(5000);

		String attribute1 = element2.getAttribute("content-desc");
		System.out.println(attribute1);

		if (attribute.contains(attribute1)) {
			System.out.println("Not fluctuation in the MarketWatch");
		} else {
			System.out.println("Fluctuation in the MarketWatch");

		}

		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		org.openqa.selenium.Dimension size = driver.manage().window().getSize();

		int startX = size.width / 2;
		int startY = (int) (size.height * 0.9); // Starting point near the bottom of the screen
		int endY = (int) (size.height * 0.2); // Ending point near the top of the screen

		// Breaking down the swipe into smaller segments to ensure the gesture is
		// registered
		Sequence swipe = new Sequence(finger, 1);
		swipe.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), startX, startY));
		swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

		// First part of the swipe
		swipe.addAction(finger.createPointerMove(Duration.ofSeconds(1), PointerInput.Origin.viewport(), startX,
				(int) (startY * 0.7)));
		swipe.addAction(finger.createPointerMove(Duration.ofSeconds(1), PointerInput.Origin.viewport(), startX, endY));
		swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		driver.perform(Arrays.asList(swipe));

		// Debugging output to confirm the action
		System.out.println("Performed long swipe for refresh");
		Thread.sleep(4000);

	}

	@When("User click Position then check opened and closed Position for {string} and check")
	public void user_click_position_then_check_opened_and_closed_position_for_and_check(String string)
			throws InterruptedException {

		Thread.sleep(5000);
		TouchAction touchAction = new TouchAction(driver);

		touchAction.tap(PointOption.point(432, 2189)).perform();

		Thread.sleep(2000);

		WebElement element2 = driver.findElement(By.xpath("//android.view.View[contains(@content-desc,'Position')]"));
		element2.click();

		Thread.sleep(5000);

		WebElement element = driver
				.findElement(By.xpath("(//android.view.View[contains(@content-desc,'" + string + "')])[1]"));
		element.click();

		Thread.sleep(4000);
		org.openqa.selenium.Dimension dimension = driver.manage().window().getSize();

		int startX = dimension.width / 2;
		int startY = (int) (dimension.height * 0.8);
		int endX = dimension.width / 2;
		int endY = (int) (dimension.height * 0.2);

		TouchAction action = new TouchAction(driver);
		action.press(PointOption.point(startX, startY)).waitAction(WaitOptions.waitOptions(Duration.ofSeconds(1)))
				.moveTo(PointOption.point(endX, endY)).release().perform();

		Thread.sleep(2000);

//		 List<WebElement> elements = driver.findElements(By.xpath("//android.widget.ScrollView//android.view.View"));
//
//	        for (WebElement element1 : elements) {
//	            String contentDesc = element1.getAttribute("content-desc");
//	            if (contentDesc != null && !contentDesc.isEmpty()) {
//	                System.out.println("Content-desc: " + contentDesc);
//	            }
//	            
//	    		Thread.sleep(2000);
//	    		
//	        }
//	        
//	        
//	        }
		List<WebElement> elements = driver.findElements(By.xpath("//android.widget.ScrollView//android.view.View"));

		// List to store content-desc values
		List<String> contentDescValues = new ArrayList<>();

		for (WebElement element1 : elements) {
			String contentDesc = element1.getAttribute("content-desc");
			if (contentDesc != null && !contentDesc.isEmpty()) {
				// System.out.println("Content-desc: " + contentDesc);
				contentDescValues.add(contentDesc);
			}

			Thread.sleep(2000); // Adding sleep inside the loop
		}

		// Print the collected content-desc values after the loop
		System.out.println("Collected content-desc values:");
		for (String value : contentDescValues) {
			// System.out.println(value);
		}
		System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
		System.out.println("Collected content-desc values:");
		System.out.println(contentDescValues.toString());

		// Extract the value of "Total Sell qty"
		String key = "Total Sell qty";
		String value = null;
		for (int i = 0; i < contentDescValues.size(); i++) {
			if (contentDescValues.get(i).equals(key)) {
				if (i + 1 < contentDescValues.size()) {
					value = contentDescValues.get(i + 1);
					break;
				}
			}
		}

		if (value != null) {
			System.out.println("The value of '" + key + "' is: " + value);
		} else {
			System.out.println("Key '" + key + "' not found in the content-desc values.");
		}

		System.out.println("The Sell qty is : " + value);

		touchAction.tap(PointOption.point(43, 171)).perform();

		System.out.println("..................................");

		WebElement element11 = driver
				.findElement(By.xpath("(//android.view.View[contains(@content-desc,'" + string + "')])[1]"));

		String text = element11.getText();
		// System.out.println(text);
		Thread.sleep(2000);

		String attribute = element11.getAttribute("content-desc");
		// System.out.println(attribute);

		Thread.sleep(2000);

		String[] lines = attribute.split("\n");

		// Extracting the values directly in the main method
		double quantity = 0;
		double mtm = 0;
		double pnl = 0;
		double buy = 0;
		double sell = 0;
		double bpl = 0;
		double costPrice = 0;
		double ltp = 0;

		for (int i = 0; i < lines.length; i++) {
			if (lines[i].equals("Qty")) {
				quantity = Double.parseDouble(lines[i - 1].trim().replace(" ", ""));
				quantity = Math.abs(quantity); // Convert to absolute value
			} else if (lines[i].contains("MTM")) {
				mtm = Double.parseDouble(lines[i + 1].trim().replace("₹", "").replace(" ", ""));
			} else if (lines[i].contains("P&L")) {
				pnl = Double.parseDouble(lines[i].substring(lines[i].indexOf("₹") + 1).trim().replace(" ", ""));
			} else if (lines[i].contains("B/S Avg")) {
				String[] bsValues = lines[i + 1].trim().split("/");
				buy = Double.parseDouble(bsValues[0].trim().replace(" ", ""));
				sell = Double.parseDouble(bsValues[1].trim().replace(" ", ""));
			} else if (lines[i].contains("BPL")) {
				bpl = Double.parseDouble(lines[i + 1].trim().replace("₹", "").replace(" ", ""));
			} else if (lines[i].contains("Cost price")) {
				costPrice = Double.parseDouble(lines[i + 1].trim().replace(" ", ""));
			} else if (lines[i].contains("LTP")) {
				ltp = Double.parseDouble(lines[i + 1].split(" ")[0].trim().replace(" ", ""));
			}
		}

		DecimalFormat df = new DecimalFormat("#0.00");

		System.out.println("Quantity = " + df.format(quantity));
		System.out.println("MTM = " + df.format(mtm));
		System.out.println("P&L = " + df.format(pnl));
		System.out.println("Buy = " + df.format(buy));
		System.out.println("Sell = " + df.format(sell));
		System.out.println("BPL = " + df.format(bpl));
		System.out.println("Cost price = " + df.format(costPrice));
		System.out.println("LTP = " + df.format(ltp));

		double totalBuyValue = quantity * buy;
		System.err.println("Buy Qty * Buy Price : " + totalBuyValue);

		double totalSellValue = Double.parseDouble(value) * sell;
		System.err.println("Sell Qty * Sell Price : " + totalSellValue);

		// Calculate the difference
		double valueDifference = totalSellValue - totalBuyValue;

		System.out.println("Total Buy Value = " + df.format(totalBuyValue));
		System.out.println("Total Sell Value = " + df.format(totalSellValue));
		System.err.println("(Sell Qty * Sell Price) : " + totalSellValue + " - " + "(Buy Qty * Buy Price) : "
				+ totalBuyValue + " Value is : " + df.format(valueDifference));

		// Verify if valueDifference equals bpl before the decimal point
		int valueDifferenceIntPart = (int) valueDifference;
		int bplIntPart = (int) bpl;

		if (valueDifferenceIntPart == bplIntPart) {
			System.err.println("(Sell Qty * Sell Price) - (Buy Qty * Buy Price) is : " + valueDifference
					+ " Equals to BPL : " + bplIntPart);
		} else {
			System.err.println("(Sell Qty * Sell Price) - (Buy Qty * Buy Price) is : " + valueDifference
					+ " Not Equals to BPL : " + bplIntPart);
		}

		double totalLTPValue = quantity * ltp;
		System.out.println("Total LTP Value = " + df.format(totalLTPValue));

		double valueDifference2 = totalLTPValue - totalBuyValue;

		System.out.println(" (Qty * LTP) : " + totalLTPValue + " - " + " (Qty * Buy Price) : " + totalBuyValue + " Is :"
				+ valueDifference2);

		int valueDifference2IntPart = (int) valueDifference2;
		int mtmIntPart = (int) mtm;

		if (valueDifference2IntPart == mtmIntPart) {
			System.err.println(
					"(Qty * LTP) - (Qty * Buy Price) is : " + valueDifference2 + " Equals to MTM : " + mtmIntPart);
		} else {
			System.err.println(
					"(Qty * LTP) - (Qty * Buy Price) is : " + valueDifference2 + " Not Equals to MTM : " + mtmIntPart);
		}

		double mtmBplDifference = mtm - bpl;
		int mtmBplDifferenceIntPart = (int) mtmBplDifference;
		int pnlIntPart = (int) pnl;

		if (mtmBplDifferenceIntPart == pnlIntPart) {
			System.err.println("MTM - BPL is: " + mtmBplDifference + " Equals to P&L: " + pnlIntPart);
		} else {
			System.err.println("MTM - BPL is: " + mtmBplDifference + " Not Equals to P&L: " + pnlIntPart);
		}

	}

	@When("User Click Account and Check Opening Balance")
	public void user_click_account_and_check_opening_balance() throws InterruptedException {

		Thread.sleep(5000);

		TouchAction touchAction = new TouchAction(driver);
//
		// touchAction.tap(PointOption.point(968, 2253)).perform();

		// Thread.sleep(3000);
		driver.findElement(By.xpath("//android.widget.ImageView[contains(@bounds,'[864,2187][1080,2245]')]")).click();

		// driver.findElement(By.xpath("//android.view.View[contains(@content-desc,'Account
		// Funds Margin available Add/Withdraw')]")).click();
		touchAction.tap(PointOption.point(266, 911)).perform();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//android.widget.ImageView[@resource-id=\"app.rocket.com:id/ivClose\"]")).click();

		driver.findElement(By.xpath("//android.view.View[contains(@bounds,'[830,1390][1005,1447]')]")).click();
		Thread.sleep(35000);

		driver.findElement(By.xpath("(//android.view.View[ends-with(@text,'M')])[1]")).click();
		Thread.sleep(10000);

		WebElement element = driver.findElement(By.xpath("//android.widget.GridView"));

		if (element.isDisplayed()) {
			System.out.println("Bill Data Displayed");
		} else {
			System.out.println("Bill Data Not Displayed");
		}

	}

	@When("User Click Account")
	public void user_click_account() throws InterruptedException {

		Thread.sleep(5000);

		TouchAction touchAction = new TouchAction(driver);
//
		// touchAction.tap(PointOption.point(968, 2253)).perform();

		// Thread.sleep(3000);
		driver.findElement(By.xpath("//android.widget.ImageView[contains(@bounds,'[864,2187][1080,2245]')]")).click();

	}

	@When("User Click MF")
	public void user_click_mf() {

		WebElement element = driver.findElement(By.xpath("//android.view.View[contains(@content-desc,'Mutual Fund')]"));
		element.click();
		
		
		
	}

	@When("User Click Watchlist , NFO , Explore , Holding , Order and Mandate List")
	public void user_click_watchlist_nfo_explore_holding_order_and_mandate_list() throws InterruptedException {

		Thread.sleep(1000);

		driver.findElement(By.xpath("//android.widget.Button[@resource-id=\"tab-content-tab_watchlist\"]")).click();
		
		driver.findElement(By.xpath("//android.widget.Button[@resource-id=\"tab-content-tab_nfo\"]")).click();
		
		driver.findElement(By.xpath("//android.widget.TextView[@text=\"\"]")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//android.widget.Button[@resource-id=\"tab-content-tab_explore\"]")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//android.widget.Button[@resource-id=\"tab-content-tab_holding\"]")).click();
		Thread.sleep(1000);

		//driver.findElement(By.xpath("//android.widget.Button[@resource-id=\"tab-content-tab_order\"]")).click();
		


		
	}

	@When("User Search {string} and Click")
	public void user_search_and_click(String string) throws InterruptedException {
		Thread.sleep(3000);
		driver.findElement(By.xpath("//android.widget.EditText[@bounds='[39,299][993,434]']")).sendKeys(string);
		
		
	}

	@When("User Scroll Down and Choose Months and Click Invest")
	public void user_scroll_down_and_choose_months_and_click_invest() {

	}

	@When("User Click One Time , Enter Amount {string} and Click Pay Now")
	public void user_click_one_time_enter_amount_and_click_pay_now(String string) {

	}

	@When("User Enter UPI ID {string} and Click Pay Via UPI")
	public void user_enter_upi_id_and_click_pay_via_upi(String string) {

	}

	@When("User Click Cancel payment")
	public void user_click_cancel_payment() {

	}

}
