
Feature: Login to Navia Application


Scenario: Navia Mobile App Login
Given User Start the Appium Server
Given User Click The Start the Appium Server
When User Click The "Allow" Notifications
And User Enter The UCC "63748379" and PassWord "Navia@123"
And User Click and Handle The OTP page
And User Open The App and Set The "5" PIN in Six Number

Scenario: User Check The AMO Order Page in Stocks
And User Click The "Test" Market Watch List Page
And User Select The "RELIANCE" in "Stock" For "NSE" Option
And User Select The "Buy" To "Stock" Order

Scenario: User Check The AMO Order Page in Stocks
And User Select The "ASIANPAINT" in "Stock" For "BSE" Option
And User Select The "Buy" To "Stock" Order

Scenario: User Check The AMO Order Page in Feature
And User Select The "NIFTY" in "Feature" For "NSE" Option
And User Select The "Buy" To "Feature" Order

Scenario: User Check The AMO Order Page in Feature
And User Select The "SENSEX" in "Feature" For "BSE" Option
And User Select The "Buy" To "Feature" Order

Scenario: User Check The AMO Order Page in Feature
And User Select The "ADANIENT" in "Feature" For "BSE" Option
And User Select The "Buy" To "Feature" Order

Scenario: User Check The AMO Order Page in Feature
And User Select The "HDFCBANK" in "Feature" For "BSE" Option
And User Select The "Buy" To "Feature" Order



