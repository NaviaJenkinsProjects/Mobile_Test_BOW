
Feature: Login to Navia Application


Scenario: Navia Mobile App Login
Given User Start the Appium Server
Given User Click The Start the Appium Server
When User Click The "Allow" Notifications
And User Enter The UCC "63748379" and PassWord "Navia@123"
And User Click and Handle The OTP page
And User Open The App and Set The "5" PIN in Six Number



Scenario: User Add Scrip and Delete Script
And User Select The "BuyBack" to Tools Options
#And User Market WatchList "TCS" Add The Any Stock
When User Click The Tools Pages
And User Click The Basket Options
And User Create The "NIFTY" Basket
And User Select The "TCS-A" Stock and Add The Basket "BASKET"
When User Click The Tools Pages
And User Click The Basket Options
And User Click The "BASKET" Basket and Order Placing




