package com.runner;

import java.net.MalformedURLException;

import org.junit.BeforeClass;
import org.junit.runner.RunWith;

import com.baseclass.BaseClass;

import io.appium.java_client.AppiumDriver;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = 

           "E:\\Venkatesh\\eclipse-workspace\\Demo2\\src\\test\\java\\com\\features\\PreMarket.feature"
           //"E:\\Venkatesh\\eclipse-workspace\\Demo2\\src\\test\\java\\com\\features\\IPO.feature"
           //"E:\\Venkatesh\\eclipse-workspace\\Demo2\\src\\test\\java\\com\\features\\AMO_Order.feature"

         //"E:\\Venkatesh\\eclipse-workspace\\Demo2\\src\\test\\java\\com\\new_trading_platform\\Pre_Market.feature"



        ,  glue = {"com.stepdefinition"},
		//tags="@MF",
		dryRun = false, plugin = { "pretty", "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
				"html:target/HtmlReports1/report.html", "json:target/JSONReports/report.json",
				"junit:target/JUnitReports/report.xml" })
public class Runner {
  
	public static AppiumDriver driver;

	@BeforeClass
	public static void starts() throws MalformedURLException, InterruptedException {

		//driver = BaseClass.setUp();
		driver = BaseClass.company();
		
		
		
	}

}
