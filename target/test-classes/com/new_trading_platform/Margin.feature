
Feature: Login to Navia Application

Scenario: Navia Mobile App Login
Given User Start the Appium Server
Given User Click The Start the Appium Server
When User Click The "Allow" Notifications
And User Enter The UCC "63748379" and PassWord "Navia@123"
And User Click and Handle The OTP page
And User Open The App and Set The "5" PIN in Six Number

Scenario: User Verify The NIFTY Any - Equity - Calculation

When User Search Any "Test" default market watchlist
And User Search The "NIFTY" Current Feature "NSE" Option for Buy
And User Search The "NIFTY" Current Feature "NSE" Option for Sell

And User Search The "SENSEX" Current Feature "BSE" Option for Buy
And User Search The "SENSEX" Current Feature "BSE" Option for Sell

And User Search The "MCX" Current Feature "NSE" Option for Buy
And User Search The "MCX" Current Feature "NSE" Option for Sell

When User Search Any "NIFTY" default market watchlist
And User Open The "ADANIPORTS-EQ" to NSE Info Option for Buy
And User Open The "ADANIENT-EQ" to NSE Info Option for Sell

When User Search Any "SENSEX" default market watchlist
And User Open The "ADANIPORTS-A" to BSE Info Option for Buy
And User Open The "BEL-A" to BSE Info Option for Sell











