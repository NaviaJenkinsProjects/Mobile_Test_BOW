package com.stepdefinition;

import java.text.DecimalFormat;

public class Calculation2 {

	public static void main(String[] args) throws InterruptedException {
		String s = "Content-desc: Last trade quantity\r\n" + "Content-desc: 3\r\n" + "Content-desc: Last trade at\r\n"
				+ "Content-desc: 01:01:28 PM\r\n" + "Content-desc: Position details\r\n" + "Content-desc: Net. qty.\r\n"
				+ "Content-desc: 0\r\n" + "Content-desc: B/F Avg. Price\r\n" + "Content-desc: 0.00\r\n"
				+ "Content-desc: Avg. Buy price\r\n" + "Content-desc: 78.88\r\n" + "Content-desc: Avg. Sell price\r\n"
				+ "Content-desc: 78.87\r\n" + "Content-desc: M2M\r\n" + "Content-desc: ₹ 0.0000\r\n"
				+ "Content-desc: B/F Qty\r\n" + "Content-desc: 0\r\n" + "Content-desc: Total Buy qty\r\n"
				+ "Content-desc: 3\r\n" + "Content-desc: Total Sell qty\r\n" + "Content-desc: 3\r\n"
				+ "Content-desc: B/F Value\r\n" + "Content-desc: 0.0000\r\n" + "Content-desc: Avg. Buy value\r\n"
				+ "Content-desc: 236.6300\r\n" + "Content-desc: Avg. Sell value\r\n" + "Content-desc: 236.6000\r\n"
				+ "Content-desc: Carry forward qty\r\n" + "Content-desc: 0\r\n" + "Content-desc: Realised M2M\r\n"
				+ "Content-desc: ₹ 0.0300\r\n" + "Content-desc: Unrealised M2M\r\n" + "Content-desc: ₹ 0.0000\r\n"
				+ "Content-desc: Cost Price\r\n" + "Content-desc: 0.00\r\n" + "Content-desc: Avg. P&L\r\n"
				+ "Content-desc: 0.03";

		String[] lines = s.split("\r\n");
		Thread.sleep(2000);
		// Variables to store the extracted values
		double avgBuyPrice = 0;
		double avgSellPrice = 0;
		double totalBuyQty = 0;
		double totalSellQty = 0;
		double avgPL = 0;

		// Loop through the lines and extract the required values
		for (int i = 0; i < lines.length; i++) {
			if (lines[i].contains("Avg. Buy price")) {
				avgBuyPrice = Double.parseDouble(lines[i + 1].replace("Content-desc: ", "").trim());
			} else if (lines[i].contains("Avg. Sell price")) {
				avgSellPrice = Double.parseDouble(lines[i + 1].replace("Content-desc: ", "").trim());
			} else if (lines[i].contains("Total Buy qty")) {
				totalBuyQty = Double.parseDouble(lines[i + 1].replace("Content-desc: ", "").trim());
			} else if (lines[i].contains("Total Sell qty")) {
				totalSellQty = Double.parseDouble(lines[i + 1].replace("Content-desc: ", "").trim());
			} else if (lines[i].contains("Avg. P&L")) {
				avgPL = Double.parseDouble(lines[i + 1].replace("Content-desc: ", "").trim());
			}
		}
		Thread.sleep(2000);

		// Print the extracted values
		System.out.println("Avg. Buy price = " + avgBuyPrice);
		System.out.println("Avg. Sell price = " + avgSellPrice);
		System.out.println("Total Buy qty = " + totalBuyQty);
		System.out.println("Total Sell qty = " + totalSellQty);
		System.out.println("Avg. P&L = " + avgPL);
		// Calculate result
		Thread.sleep(2000);
 
		double quantity = totalBuyQty != 0 ? totalBuyQty : totalSellQty;
		double result = (avgBuyPrice - avgSellPrice) * quantity;
		System.out.println("Result = " + result);
		

		

	}
}