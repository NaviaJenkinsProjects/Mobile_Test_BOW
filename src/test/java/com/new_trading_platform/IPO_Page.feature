Feature: Login to Navia Application


Scenario: Navia Mobile App Login
Given User Start the Appium Server
Given User Click The Start the Appium Server
When User Click The "Allow" Notifications
And User Enter The UCC "63748379" and PassWord "Navia@123"
And User Click and Handle The OTP page
And User Open The App and Set The "5" PIN in Six Number


Scenario: User Check The IPO Page
When User Click The Tools Page
And User Click The "IPO" Tools Options
And User Click The First IPO
And User Enter The "6374837965@ptsbi" UPI ID
And User Click The Submit button
And User Click The "Yes" button in IPO page
And User Verify The Popup to IPO Page




