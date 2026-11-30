Feature: Login to Navia Application

Scenario: Navia Mobile App Login
Given User Start the Appium Server
Given User Click The Start the Appium Server
When User Click The "Allow" Notifications
And User Enter The UCC "99405185" and PassWord "Navia@333" to Bow
And User Click and Handle The OTP page in Bow
And User Open The App and Set The "5" PIN in Six Number


Scenario: User Add , Modify and Cancel The Any Stock
When Navigate to home page
And User Click The "WIPRO" Any Stock
And User Seleck The "Buy" button
And User Click The Buy Options
And User Click The Confirm button

And User Click The "MODIFY" option button
And User Modify The "265" Value
And User Select The Confirm button

And User Click The "CANCEL" option button
And User Click The Yes button

Scenario: User Add Scrip and Delete Script
When Navigate to home page
And User click search button and user search terms "SWIGGY"
And User Add The Stock
And User Remove The Stock

Scenario: User Check The Funds Page
And User Click The Account Page
And User Click The Funds button
And User Click The "Withdraw" Funds Pages
And User Select The "1" Amount
And User Click The Withdraw button

And User Click The "Add Fund" Funds Pages
And User Enter The "70" Amount and Click The Add buttons
And Users Select The "6374837965" UPI 
And Users Click The Contiune button

Scenario: User Check The Mutual Fund
And User Click The Account Page
And User Click The "Mutual Fund" Pages
And User Click The Explore Option
And User Search Any "Kotak All Weather Debt Fof-Direct Plan-Growth" Stock and OneTime To Invest
And User Click The "100" Amount
And Users Select The "6374837965@ptsbi" UPI ID
And User Click The Payment button



Scenario: User Check Nifty50 and Open Chart

And User Click The Top button
And User Select The "Nifty 50" Options in Chart
And User Select The "Candles" Chart Mode
And User Select The Chart "1 Minute" Timing
And User Select The Chart "5 Minutes" Timing
And User Select The Chart "1 Hour" Timing
#And User Select The Chart "1 Day" Timing
And User Close The Chart










