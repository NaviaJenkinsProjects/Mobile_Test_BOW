package com.stepdefinition;

import java.awt.AWTException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.baseclass.BaseClass;

import io.cucumber.java.en.When;

public class Holding_Page extends BaseClass{
	
	
	

	@When("User Click The POSITION Page")
	public void user_click_the_position_page() throws InterruptedException {
	    
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		WebElement position = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'POSITION')]");
		position.click();
		
		Thread.sleep(1000);
		
	}

	@SuppressWarnings("unchecked")
	@When("User Click The Holding Option")
	public void user_click_the_holding_option() throws InterruptedException {
	    
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		WebElement holding = driver.findElementByXPath("//android.view.View[contains(@content-desc,'Holding')]");
		holding.click();
		
		Thread.sleep(1000);
//		
//		scrollToEnd(driver, 2);
//		Thread.sleep(1000);
//		scrollUp(driver);
//		Thread.sleep(1000);
		
	}

	@When("User All Stock to P\\/L Value Check")
	public void user_all_stock_to_p_l_value_check() throws InterruptedException {
	    
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
	   List elementsByXPath = driver.findElementsByXPath("//android.view.View[contains(@content-desc,'Invested value')]/android.view.View[2]//child::android.view.View[contains(@content-desc,'PL')]");
		
	   for (Object object : elementsByXPath) {
		
		   String s = ((WebElement) object).getAttribute("contentDescription");
			//System.out.println(attribute);
			
			 String[] lines = s.split("\n");

		        String stockName = lines[0].trim();
		        String ltp = lines[2].trim().split(" ")[0].trim();  
		        String pAndL = lines[4].split("₹")[1].split(" ")[1];
		        String qty = lines[6].trim();
		        String avg = lines[8].trim();
		        String todayPL = lines[10].split("₹")[1].trim();
		        String invVal = lines[12].trim();
		        String todayValue = lines[14].split("₹")[1].trim();

		      
		        System.out.println("Stock Name     : " + stockName);
		        System.out.println("P&L Value      : " + pAndL);
		        System.out.println("Qty Value      : " + qty);
		        System.out.println("Avg Value      : " + avg);
		        System.out.println("LTP Value      : " + ltp);
		        System.out.println("Invested Value : " + invVal);
		        System.out.println("Today's Value  : " + todayValue);
		        System.out.println("Today's P&L    : " + todayPL);
		   
		       
			
		   
	}
	   
	   
	
		
		Thread.sleep(1000);
		
	}

	@When("Verify Adding All Stock Investment Value is Equal to Investment Value")
	public void verify_adding_all_stock_investment_value_is_equal_to_investment_value() throws InterruptedException, AWTException {
	    
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		 List elementsByXPath = driver.findElementsByXPath("//android.view.View[contains(@content-desc,'Invested value')]/android.view.View[2]//child::android.view.View[contains(@content-desc,'PL')]");
		 List<String> investmentValues = new ArrayList<>();

		   for (Object object : elementsByXPath) {
			   Thread.sleep(1000);
			   String s = ((WebElement) object).getAttribute("contentDescription");
				
				 String[] lines = s.split("\n");
			        String text = lines[12].trim();
			        String stockName = lines[0].trim();
	
			        
			        investmentValues.add(text);
					System.out.println(stockName+" Stock Investment Value is : " + text);
					
					
			   
		}

		   System.out.println("All Investment Values: " + investmentValues);

			double sum = 0.0;
			for (String value : investmentValues) {
				sum += Double.parseDouble(value);
			}
 
			String roundedStr = String.format("%.2f", sum);
			String y = "\u001B[33m";
			System.out.println(y+"Total Investment Value: " + roundedStr);
			
			WebElement totalInvestmentValue = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'Invested value')]//child::android.view.View)[2]");
			WebElement totalInvestmentValue1 = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'Invested value')]//child::android.view.View)[3]");
			String attribute = totalInvestmentValue.getAttribute("contentDescription");
			String attribute1 = totalInvestmentValue1.getAttribute("contentDescription");
			
			String text1=""+attribute+""+attribute1+"";
			
			String text = text1.replaceAll("[^0-9.-]", "");
			
			System.out.println(y+"Today Investment Value: "+text);
			String d = "\u001B[35m";
			if (text.equals(roundedStr)) {
				System.out.println(d+"Its Working Fine");
			} else {
				System.err.println("Inv Value is Not Equals to Total Investment Amount");
			}

			
			scrollToBeginning(driver, 5);
		Thread.sleep(1000);
		
	}

	@When("Verify Adding All Stock Current Value is Equal to Current Value")
	public void verify_adding_all_stock_current_value_is_equal_to_current_value() throws InterruptedException {
	   
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		List t = driver.findElementsByXPath("//android.view.View[contains(@content-desc,'Invested value')]/android.view.View[2]//child::android.view.View[contains(@content-desc,'PL')]");
		 List<String> Currvalue = new ArrayList<>();

		 for (Object object : t) {
				
			   String s = ((WebElement) object).getAttribute("contentDescription");
				
				 String[] lines = s.split("\n");
			       
			        String stockName = lines[0].trim();
			        String invVal = lines[14].split("₹")[1].trim();
			        
			        Currvalue.add(invVal);
					System.out.println(stockName+" Stock Current Value is : " + invVal);	
			   
		}

			// Print all text values stored in the list
			System.out.println("All Current Values: " + Currvalue);

			double sum1 = 0;
			for (String value1 : Currvalue) {
				sum1 += Double.parseDouble(value1);
			}
			String roundedStr = String.format("%.2f", sum1);
			String y = "\u001B[33m";
			System.out.println(y+"Total Current Value: " + roundedStr);
			
			String str = String.valueOf(roundedStr);

			WebElement element = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'Invested value')])[1]");
			String s = element.getAttribute("contentDescription");
			
			String[] lines = s.split("\n");

			// Extract values based on known line positions
			String text2 = lines[2].replace("₹", "").trim();

			String text = text2.replaceAll("[^0-9.-]", "");

		System.out.println(y+"Today Current Value is : "+text);
			Thread.sleep(1000);
			String p = "\u001B[35m";
			if (text.equals(str)) {
				System.out.println(p+"Its Working Fine");
			} else {
				System.err.println("Curr Value is Not Equals to Total Current Values");
			}
		
		Thread.sleep(1000);
		
	}

	@When("Verify Adding All Stock P\\/L Value is Equal to P\\/L")
	public void verify_adding_all_stock_p_l_value_is_equal_to_p_l() throws InterruptedException {
	    
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		List t = driver.findElementsByXPath("//android.view.View[contains(@content-desc,'Invested value')]/android.view.View[2]//child::android.view.View[contains(@content-desc,'PL')]");
		 

			// regex: capture optional sign and integer/decimal number
			Pattern pattern = Pattern.compile("(-?\\d+(?:\\.\\d+)?)");

			// use BigDecimal to accumulate precisely
			BigDecimal total = BigDecimal.ZERO;

			// formatter to always print two decimals
			DecimalFormat df = new DecimalFormat("0.00");

			//int idx = 0;
			for (Object object : t) {
				
				   String s = ((WebElement) object).getAttribute("contentDescription");
				   
				   String[] lines = s.split("\n");
				   String stockName = lines[0].trim();
				   String pAndL = lines[4].split("₹")[1].split(" ")[1];
			    Matcher matcher = pattern.matcher(pAndL);

			    if (matcher.find()) {
			        // raw matched number (e.g. "-9.94" or "9" or "123.456")
			        String numberStr = matcher.group(1).replaceAll(",", ""); // remove commas if any
			        // remove leading plus if present
			        if (numberStr.startsWith("+")) numberStr = numberStr.substring(1);

			        // parse to BigDecimal and round to 2 decimal places
			        BigDecimal value = new BigDecimal(numberStr).setScale(2, RoundingMode.HALF_UP);

			        // print the individual value
			        System.out.println(stockName+" Stock P/L Value is: " + df.format(value));

			        // add to total
			         total = total.add(value);
			    } 
			}
			String y = "\u001B[33m";
			// final total print
			System.out.println(y+"Final Total Stock P/L Value is: " + df.format(total));
		
			String valueStr = total.toPlainString();
			Thread.sleep(1000);
			

			WebElement element = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'Invested value')])[1]");
			String s = element.getAttribute("contentDescription");
			
			String[] lines = s.split("\n");

			// Extract values based on known line positions
			String text = lines[5].split(" ")[1].trim();
			
			String replaceAll = text.replaceAll("[^0-9.-]", "");
			
			System.out.println(y+"Today Over All Profit Value :"+replaceAll);
			
			Thread.sleep(1000);
			
			String p = "\u001B[35m";
			if (replaceAll.equals(valueStr)) {
				
				System.out.println(p+"Its Working Fine");
				
			}
			
			else {
				
				System.err.println("Today Profit / Loss Value MisMatch");
			}
		
	
		Thread.sleep(1000);
		
	}

	@When("Verify Adding All Stock Today P\\/L Value is Equal to Today P\\/L Value")
	public void verify_adding_all_stock_today_p_l_value_is_equal_to_today_p_l_value() throws InterruptedException {
	   
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		List t = driver.findElementsByXPath("//android.view.View[contains(@content-desc,'Invested value')]/android.view.View[2]//child::android.view.View[contains(@content-desc,'PL')]");
		 List<String> pAndL = new ArrayList<>();

		 for (Object object : t) {
				
			   String s = ((WebElement) object).getAttribute("contentDescription");
				
				 String[] lines = s.split("\n");
			       
			        String stockName = lines[0].trim();
			        String todayPL = lines[10].split("₹")[1].trim();
			        pAndL.add(todayPL);
			        
			        
			System.out.println(stockName+" Stock Today is P/L Value : " + todayPL);
		}
		Thread.sleep(1000);

		System.out.println("All Today's P/L Values : " + pAndL);

		double sum3 = 0;
		for (String value3 : pAndL) {
			sum3 += Double.parseDouble(value3);
		}
		
		String roundedStr = String.format("%.2f", sum3);
		//System.out.println("Rounded String: " + roundedStr);
		String y = "\u001B[33m";
		System.out.println(y+"Total Today P/L Value: " + roundedStr);

		WebElement element = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'Invested value')])[1]");
		String s = element.getAttribute("contentDescription");
		
		String[] lines = s.split("\n");

		// Extract values based on known line positions
		String attribute = lines[6].split(" ")[1].trim();

	  String replaceAll = attribute.replaceAll("[^0-9.-]", "");

		System.out.println(y+"Total Value is : "+replaceAll);
	

		if (replaceAll.equals(roundedStr)) {
			String purple = "\u001B[35m";
			System.out.println(purple+"Its Working Fine");
		} else {
			System.err.println("Today P/L Value is Not Equals to Today Total P/L Values");
		}
	
		Thread.sleep(1000);
		
	}

	@When("Verify The All Stock Average Price Value Check")
	public void verify_the_all_stock_average_price_value_check() throws InterruptedException {
	   
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		List t = driver.findElementsByXPath("//android.view.View[contains(@content-desc,'Invested value')]/android.view.View[2]//child::android.view.View[contains(@content-desc,'PL')]");

		 for (Object object : t) {
				
			   String s = ((WebElement) object).getAttribute("contentDescription");
				
				 String[] lines = s.split("\n");
			       
			        String text = lines[0].trim();
			        String text2 = lines[12].trim();
			        String text3 = lines[6].trim();
			        String text4 = lines[8].trim();
			
			String a = "\u001B[33m";
			
			double value = Double.parseDouble(text2); 
			String inv = String.format("%.2f", value);
			System.out.println(a+"Stock Name : Investment value of "+text+" : "+inv);
			Thread.sleep(1000);
			double d1 = Double.parseDouble(inv);
			
			
			
			double value1 = Double.parseDouble(text3); 
			String qut = String.format("%.2f", value1);
			System.out.println(a+"Stock Name : Quantity of "+text+" : "+qut);
			Thread.sleep(1000);
			double d2 = Double.parseDouble(qut);
			
		
			double value3 = Double.parseDouble(text4); 
			String aver = String.format("%.2f", value3);
			Thread.sleep(1000);
			
			double num=d1/d2;
			String s1 = String.valueOf(num);
			double value5 = Double.parseDouble(s1);
			String total = String.format("%.2f", value5);
			
			if (aver.equals(total)) {
				
				String purple = "\u001B[35m";
				System.out.println(purple+"The calculated Average value matches the value shown in the frontend : "+total);
				
			}
			
			else {
				
				 String blue = "\u001B[34m";
				System.out.println(blue+"Navia Average Value is : "+aver);
				 String red = "\u001B[31m"; 
				System.err.println(red+"The Calculated Average value doesn't matches the value shown in the frontend : "+total);
				
			}
			
		}
		
		
	}

	@When("Verify The All Stock Current Value Check")
	public void verify_the_all_stock_current_value_check() throws InterruptedException {


		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		List t = driver.findElementsByXPath("//android.view.View[contains(@content-desc,'Invested value')]/android.view.View[2]//child::android.view.View[contains(@content-desc,'PL')]");

		 for (Object object : t) {
				
			   String s = ((WebElement) object).getAttribute("contentDescription");
				
				 String[] lines = s.split("\n");
			       
			        String text = lines[0].trim();
			        String text2 = lines[2].trim().split(" ")[0].trim();
			        String text3 = lines[6].trim();
			        String text4 = lines[14].split("₹")[1].trim();

			
			String a = "\u001B[33m";
		
			double value = Double.parseDouble(text2); 
			String ltp = String.format("%.2f", value);
			System.out.println(a+"Stock Name : LTP value of "+text+" : "+ltp);
			Thread.sleep(1000);
			double d1 = Double.parseDouble(ltp);
			
			
			
			double value1 = Double.parseDouble(text3); 
			String qut = String.format("%.2f", value1);
			System.out.println(a+"Stock Name : Quantity of "+text+" : "+qut);
			Thread.sleep(1000);
			double d2 = Double.parseDouble(qut);
			
			
			double value3 = Double.parseDouble(text4); 
			String aver = String.format("%.2f", value3);
			Thread.sleep(1000);
			
			double num=d1*d2;
			String s1 = String.valueOf(num);
			double value5 = Double.parseDouble(s1);
			String total = String.format("%.2f", value5);
			
			if (aver.equals(total)) {
				
				String purple = "\u001B[35m";
				System.out.println(purple+"The Calculated Current value matches the value shown in the frontend : "+total);
				
			}
			
			else {
				
				 String blue = "\u001B[34m";
				System.out.println(blue+"Navia Average Value is : "+aver);
				 String red = "\u001B[31m"; 
				System.err.println(red+"The Calculated Current value doesn't matches the value shown in the frontend : "+total);
				
			}
			
		}
		
	}

	@When("Verify The All Stock P\\/L Value Check")
	public void verify_the_all_stock_p_l_value_check() throws InterruptedException {


		Thread.sleep(1000);
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		List t = driver.findElementsByXPath("//android.view.View[contains(@content-desc,'Invested value')]/android.view.View[2]//child::android.view.View[contains(@content-desc,'PL')]");

		 for (Object object : t) {
				
			   String s = ((WebElement) object).getAttribute("contentDescription");
				
				 String[] lines = s.split("\n");
			       
			        String text = lines[0].trim();
			        String text2 = lines[2].trim().split(" ")[0].trim();
			        String text3 = lines[8].trim();
			        String text5 = lines[6].trim();
			        String text4 = lines[4].split("₹")[1].split(" ")[1];

			        
			
			String a = "\u001B[33m";
			
			double value = Double.parseDouble(text2); 
			String ltp = String.format("%.2f", value);
			System.out.println(a+"Stock Name : LTP value of "+text+" : "+ltp);
			Thread.sleep(1000);
			double d1 = Double.parseDouble(ltp);
			
			
			
			double value1 = Double.parseDouble(text3); 
			String avg = String.format("%.2f", value1);
			System.out.println(a+"Stock Name : Average value of "+text+" : "+avg);
			Thread.sleep(1000);
			double d2 = Double.parseDouble(avg);
			
			
			double value11 = Double.parseDouble(text5); 
			String qty = String.format("%.2f", value11);
			System.out.println(a+"Stock Name : QTY value of "+text+" : "+qty);
			Thread.sleep(1000);
			double d3 = Double.parseDouble(qty);
			
			
			double value3 = Double.parseDouble(text4); 
			String aver = String.format("%.2f", value3);
			Thread.sleep(1000);
			
			double ts=d1-d2;
			double num=ts*d3;
			String s1 = String.valueOf(num);
			double value5 = Double.parseDouble(s1);
			String total = String.format("%.2f", value5);
			
			if (aver.equals(total)) {
				
				String purple = "\u001B[35m";
				System.out.println(purple+"The Calculated P/L value matches the value shown in the frontend : "+total);
				
			}
			
			else {
				
				
				try {
				
				
				WebElement buy = driver.findElementByXPath("//android.view.View[contains(@content-desc,'Invested value')]/android.view.View[2]//child::android.view.View[contains(@content-desc,'"+text+"')]");
				String eq = buy.getAttribute("contentDescription");
				
				//System.out.println(eq);
				String tradeQty = "";

				for (String line : eq.split("\n")) {
				    if (line.contains("Qty Bought Today")) {
				        tradeQty = line.split(" ")[0];
				        break;
				    }
				}

				System.out.println("Today Trade QTY : " + tradeQty);

				Thread.sleep(1000);
				double value111 = Double.parseDouble(tradeQty); 
				String qut1 = String.format("%.2f", value111);
				//System.out.println(a+"Stock Name : QTY value of "+text+" : "+qut1);
				Thread.sleep(1000);
				double tq = Double.parseDouble(qut1);
				
				double sum1 =d3+tq;
				double sun2=ts*sum1;
				
				String s11 = String.valueOf(sun2);
				double value51 = Double.parseDouble(s11);
				String total1 = String.format("%.2f", value51);

				
				if (aver.equals(total1)) {
					
					String purple = "\u001B[35m";
					System.out.println(purple+"The Calculated P/L value matches the value shown in the frontend : "+total1);
					
				}
				
				else {
					
					String blue = "\u001B[34m";
					System.out.println(blue+"Navia Average Value is : "+aver);
					 String red = "\u001B[31m"; 
					System.err.println(red+"The Calculated P/L value doesn't matches the value shown in the frontend : "+total1);
					
				}
				
			} catch (Exception e) {
				
				
				
				
			}
				
				
				
			}
			
		}
		
	}
	
	@When("Verify The All Stock Todays P\\/L Value Check")
	public void verify_the_all_stock_todays_p_l_value_check() throws InterruptedException {
	    
		Thread.sleep(1000);
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		List t = driver.findElementsByXPath("//android.view.View[contains(@content-desc,'Invested value')]/android.view.View[2]//child::android.view.View[contains(@content-desc,'PL')]");

		 for (Object object : t) {
				
			   String s = ((WebElement) object).getAttribute("contentDescription");
				
				 String[] lines = s.split("\n");
			       
			        String text = lines[0].trim();
			        String text2 = lines[2].trim().split(" ")[0].trim();
			        String text31 = lines[6].trim();
			        String text4 = lines[10].split("₹")[1].trim();
			       

			        
			
			String a = "\u001B[33m";
			
			
			
			double value = Double.parseDouble(text2); 
			String ltp = String.format("%.2f", value);
			System.out.println(a+"Stock Name : Current LTP value of "+text+" : "+ltp);
			Thread.sleep(1000);
			double d1 = Double.parseDouble(ltp);
			
			
			WebElement info = driver.findElementByXPath("//android.view.View[contains(@content-desc,'"+text+"')]");
			info.click();
			Thread.sleep(1000);
			
			WebElement totalInvestmentValue = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'Previous Close')]//following-sibling::android.view.View)[1]");
			String text3 = totalInvestmentValue.getAttribute("contentDescription");
			
			double value1 = Double.parseDouble(text3); 
			String ydc = String.format("%.2f", value1);
			System.out.println(a+"Stock Name : Yesterday close value of "+text+" : "+ydc);
			Thread.sleep(1000);
			double d2 = Double.parseDouble(ydc);
			
			WebElement close = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'Share')]/preceding-sibling::android.widget.ImageView");
			close.click();
			
			
			Thread.sleep(1000);
			double value11 = Double.parseDouble(text31); 
			String qut = String.format("%.2f", value11);
			System.out.println(a+"Stock Name : QTY value of "+text+" : "+qut);
			Thread.sleep(1000);
			double q = Double.parseDouble(qut);
			
			
		
			double value3 = Double.parseDouble(text4); 
			String aver = String.format("%.2f", value3);
			Thread.sleep(1000);
			
			double y=d1-d2;
			double num=y*q;
			
			String s1 = String.valueOf(num);
			double value5 = Double.parseDouble(s1);
			String total = String.format("%.2f", value5);
			
			
			if (aver.equals(total)) {
				
				String purple = "\u001B[35m";
				System.out.println(purple+"The Calculated Todays P/L value matches the value shown in the frontend : "+total);
				
			}
			
			else {
				
			
					
					 String blue = "\u001B[34m";
						System.out.println(blue+"Navia Todays P/L Value is : "+aver);
						 String red = "\u001B[31m"; 
						System.err.println(red+"The Calculated Todays P/L value doesn't matches the value shown in the frontend : "+total);
				
				
				
				
				
			}
			
		}
		
		
		
		
	}

	@When("Verify The All Stock Info Percentage Value Check")
	public void verify_the_all_stock_info_percentage_value_check() throws InterruptedException {
	  
		Thread.sleep(1000);
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		List t = driver.findElementsByXPath("//android.view.View[contains(@content-desc,'Invested value')]/android.view.View[2]//child::android.view.View[contains(@content-desc,'PL')]");

		 for (Object object : t) {
				
			   String s = ((WebElement) object).getAttribute("contentDescription");
				
				 String[] lines = s.split("\n");
			       
			        String text = lines[0].trim();
			        String text2 = lines[2].trim().split(" ")[0].trim();
			        String zz = lines[2].split("\\(")[1].split("\\)")[0];
			        
			        
			
			String a = "\u001B[33m";
			
			double value = Double.parseDouble(text2); 
			String ltp = String.format("%.2f", value);
			System.out.println(a+"Stock Name : Current LTP value of "+text+" : "+ltp);
			Thread.sleep(1000);
			double d1 = Double.parseDouble(ltp);
			
			
			WebElement info = driver.findElementByXPath("//android.view.View[contains(@content-desc,'"+text+"')]");
			info.click();
			Thread.sleep(1000);
			
			WebElement totalInvestmentValue = driver.findElementByXPath("(//android.view.View[contains(@content-desc,'Previous Close')]//following-sibling::android.view.View)[1]");
			String text3 = totalInvestmentValue.getAttribute("contentDescription");
			
			double value1 = Double.parseDouble(text3); 
			String ydc = String.format("%.2f", value1);
			System.out.println(a+"Stock Name : Yesterday close value of "+text+" : "+ydc);
			Thread.sleep(1000);
			double d2 = Double.parseDouble(ydc);
			
//			WebElement buy = driver.findElementByXPath("");
//			buy.click();
//			
//			Thread.sleep(1000);
//			WebElement element2e = driver.findElement(By.xpath("//span[text()='"+text+" ']//ancestor::ul//descendant::span[@class='dh_source symtdet']"));
//			String text31 = element2e.getText();
//			String l = "\u001B[35m";
//			System.out.println(l+"Stock Name : "+text+" To Segments : "+text31);
			
			WebElement close = driver.findElementByXPath("//android.widget.ImageView[contains(@content-desc,'Share')]/preceding-sibling::android.widget.ImageView");
			close.click();
			Thread.sleep(1000);
			
			
			
			 String text4 = zz.replaceAll("[^0-9.-]", "");
			double value3 = Double.parseDouble(text4); 
			String per = String.format("%.2f", value3);
			Thread.sleep(1000);
			
			double y=d1-d2;
			double r=y/d2;
			double num=r*100;
			
			String s1 = String.valueOf(num);
			double value5 = Double.parseDouble(s1);
			String total = String.format("%.2f", value5);
			
			
			if (per.equals(total)) {
				
				String purple = "\u001B[35m";
				System.out.println(purple+"The Calculated Info Percentage value matches the value shown in the frontend : "+total);
				
				
			}
			
			else {
				
				 String blue = "\u001B[34m";
				System.out.println(blue+"Navia Todays P/L Value is : "+per);
				 String red = "\u001B[31m"; 
				System.err.println(red+"The Calculated Info Percentage doesn't matches the value shown in the frontend : "+total);
				

			}
			
		}
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	

}
