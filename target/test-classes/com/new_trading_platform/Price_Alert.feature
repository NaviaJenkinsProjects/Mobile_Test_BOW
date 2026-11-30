
Feature: Login to Navia Application

Scenario: Navia Mobile App Login
Given User Start the Appium Server
Given User Click The Start the Appium Server
When User Click The "Allow" Notifications
And User Enter The UCC "63748379" and PassWord "Navia@123"
And User Click and Handle The OTP page
And User Open The App and Set The "5" PIN in Six Number


Scenario: User Check the Price Alert For - BSE - 
When User Select The "TATASTEEL" stock for "BSE" to The Market WatchList
And User Seleck The "1" Value to "Greater than" in Alert Page



Scenario: User Check the Price Alert For - NSE - 
When User Select The "BAJAJ AUTO" stock for "NSE" to The Market WatchList
And User Seleck The "1" Value to "Less than" in Alert Page



