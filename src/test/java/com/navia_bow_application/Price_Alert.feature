Feature: Login to Navia Application

Scenario: Navia Mobile App Login
Given User Start the Appium Server
Given User Click The Start the Appium Server
When User Click The "Allow" Notifications
And User Enter The UCC "99405185" and PassWord "Navia@333" to Bow
And User Click and Handle The OTP page in Bow
And User Open The App and Set The "5" PIN in Six Number


Scenario: User Check the Price Alert For - BSE - 
When Navigate to home page
When User Select The "TATASTEEL" stock for "BSE" to The Market WatchList
And User Seleck The "1" Value to "Greater than" in Alert Page



Scenario: User Check the Price Alert For - NSE - 
When Navigate to home page
When User Select The "BAJAJ AUTO" stock for "NSE" to The Market WatchList
And User Seleck The "1" Value to "Less than" in Alert Page



