
Feature: Login to Navia Application

Scenario: Navia Mobile App Login
Given User Start the Appium Server
Given User Click The Start the Appium Server
When User Click The "Allow" Notifications
And User Enter The UCC "63748379" and PassWord "Navia@123"
And User Click and Handle The OTP page
And User Open The App and Set The "5" PIN in Six Number

Scenario: User Check the Stocks Add and Remove 

When User Create a "Automation" Market WatchList
When User Search Any "MARUTI" Stocks
And User Add and Remove "MARUTI" The Stock for "NSE"
When User Search Any "TCS" Stocks
And User Add and Remove "TCS" The Stock for "BSE"
When User Search Any "SILVER" Stocks
And User Add and Remove "SILVER" The Stock for "NSE"

Scenario: User Check the Current Feature Add and Remove 

When User Search Any "NIFTY" Stocks
And User Add and Remove "NIFTY" The Current Feature for "NSE"
When User Search Any "SENSEX" Stocks
And User Add and Remove "SENSEX" The Current Feature for "BSE"
When User Search Any "MCX" Stocks
And User Add and Remove "MCX" The Current Feature for "NSE"

Scenario: User Check the Current Options Add and Remove 

When User Search Any "NIFTY" Stocks
And User Add and Remove "NIFTY" The Current Options for "NSE"
When User Search Any "SENSEX" Stocks
And User Add and Remove "SENSEX" The Current Options for "BSE"
When User Search Any "MCX" Stocks
And User Add and Remove "MCX" The Current Options for "NSE"

And User Long Press "Automation" Market WatchList to ReName "Navia"
And User Long Press "Navia" Market WatchList to Delete

