Feature: Login to Navia Application


Scenario: Navia Mobile App Login
Given User Start the Appium Server
Given User Click The Start the Appium Server
When User Click The "Allow" Notifications
And User Enter The UCC "63748379" and PassWord "Navia@123"
And User Click and Handle The OTP page
And User Open The App and Set The "5" PIN in Six Number


Scenario: User Check The Mutual Fund
And User Click The Account Page
And User Click The "Mutual Fund" Pages
And User Click The Explore Option
And User Search Any "Kotak All Weather Debt Fof-Direct Plan-Growth" Stock and OneTime To Invest
And User Click The "100" Amount
And Users Select The "6374837965@ptsbi" UPI ID
And User Click The Payment button
