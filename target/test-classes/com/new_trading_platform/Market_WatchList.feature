
Feature: Login to Navia Application

Scenario: Navia Mobile App Login
Given User Start the Appium Server
Given User Click The Start the Appium Server
When User Click The "Allow" Notifications
And User Enter The UCC "63748379" and PassWord "Navia@123"
And User Click and Handle The OTP page
And User Open The App and Set The "5" PIN in Six Number


Scenario: Navia Mobile App Login to Default MarketWatch
And User Check The "NIFTY" Default MarketWatch "NSE" List
And User Check The "SENSEX" Default MarketWatch "BSE" List
And User Check The "BANKNIFTY" Default MarketWatch "NSE" List
And User Check The "FINNIFTY" Default MarketWatch "NSE" List





