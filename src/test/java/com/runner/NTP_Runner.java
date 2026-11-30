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

         //"D:\\Project\\Mobile_Test\\src\\test\\java\\com\\new_trading_platform\\Pre_Market.feature"
         //"D:\\Project\\Mobile_Test\\src\\test\\java\\com\\new_trading_platform\\AMO_Order.feature"
         //"D:\\Project\\Mobile_Test\\src\\test\\java\\com\\new_trading_platform\\Mutual_Fund.feature"
         //"D:\\Project\\Mobile_Test\\src\\test\\java\\com\\new_trading_platform\\Tools_Page.feature"
         //"D:\\Project\\Mobile_Testing_Bow\\src\\test\\java\\com\\new_trading_platform\\Analysis.feature"
         //"D:\\Project\\Mobile_Test\\src\\test\\java\\com\\new_trading_platform\\Price_Alert.feature"
         //"D:\\Project\\Mobile_Test\\src\\test\\java\\com\\new_trading_platform\\Managing_Stocks.feature"
         //"D:\\Project\\Mobile_Test\\src\\test\\java\\com\\new_trading_platform\\Basket.feature"
         //"D:\\Project\\Mobile_Test\\src\\test\\java\\com\\new_trading_platform\\Re_Ekyc.feature"

         //"D:\\Project\\Mobile_Testing_Bow\\src\\test\\java\\com\\navia_bow_application\\PostMarket_One.feature"
         "D:\\Project\\Mobile_Testing_Bow\\src\\test\\java\\com\\navia_bow_application\\PostMarket_Two.feature"
         //"D:\\Project\\Mobile_Testing_Bow\\src\\test\\java\\com\\new_trading_platform\\Activity.feature"
         //"D:\\Project\\Mobile_Testing_Bow\\src\\test\\java\\com\\new_trading_platform\\Holding.feature"
         //"D:\\Project\\Mobile_Testing_Bow\\src\\test\\java\\com\\new_trading_platform\\Margin.feature"
         //"D:\\Project\\Mobile_Testing_Bow\\src\\test\\java\\com\\new_trading_platform\\Market_WatchList.feature"



        ,  glue = {"com.stepdefinition"},
		//tags="@MF",
		dryRun = false, plugin = { "pretty", "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
				"html:target/HtmlReports1/report.html", "json:target/JSONReports/report.json",
				"junit:target/JUnitReports/report.xml" })



public class NTP_Runner {
	
	public static AppiumDriver driver;

	@BeforeClass
	public static void starts() throws MalformedURLException, InterruptedException {

		//driver = BaseClass.MyPhone();
		driver = BaseClass.officePhone();
		
		
		
	}
	

}
