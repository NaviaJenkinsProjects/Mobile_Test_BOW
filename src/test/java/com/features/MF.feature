Feature: MF Order Placing

Scenario: Verify Mutual Funds Order Placing

Given User Start the Appium Server
When User Click Login
And User enter UCC "81228619" and Password "Kutti@281997"
#And User enter UCC "63832650" and Password "Navia@24"
And User Click Login button
And User Click Account
And User Click MF
And User Click Watchlist , NFO , Explore , Holding , Order and Mandate List
And User Search "Navi Flexi cap fund Direct Plan growth" and Click
And User Scroll Down and Choose Months and Click Invest
And User Click One Time , Enter Amount "" and Click Pay Now
And User Enter UPI ID "venkateshwaran01096@okhdfcbank" and Click Pay Via UPI
And User Click Cancel payment

