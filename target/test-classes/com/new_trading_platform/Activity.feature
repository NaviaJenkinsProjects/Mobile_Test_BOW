Feature: Login to Navia Application

Scenario: Navia Mobile App Login
Given User Start the Appium Server
Given User Click The Start the Appium Server
When User Click The "Allow" Notifications
And User Enter The UCC "63748379" and PassWord "Navia@123"
And User Click and Handle The OTP page
And User Open The App and Set The "5" PIN in Six Number


Scenario: User buy any Stock
When User Select The "SUNDARAM" stock for "NSE" to Click The INFO Optins
And User Click The "Buy" Options in Order Placing
And User Click The Delivery Options 
And User Click The "BUY" Options in Activity Page
And User Select The Position Page and Take The ScreenShort


