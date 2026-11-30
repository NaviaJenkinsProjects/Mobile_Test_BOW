Feature: Navia Mobile Tools Functionality


@worldMarketBanListAndCrossCurrency
Scenario: Navia Mobile App Login
Given User Start the Appium Server
When User Click Login
And User enter UCC "81228619" and Password "Kutti@281997"
#And User enter UCC "63832650" and Password "Navia@24"
And User Click Login button
And User Click Tools
And User Click World Market
And User Click Commodities , Forex and crypto
And User Navigate to Tools Home Page
And User Click Ban List and Check
And User Navigate to Tools Home Page
And User Click Cross Currency and Check
And User Navigate to Tools Home Page

@ForexHeatGlobalBuyBack
Scenario: Navia Mobile App Login
Given User Start the Appium Server
When User Click Login
And User enter UCC "81228619" and Password "Kutti@281997"
#And User enter UCC "63832650" and Password "Navia@24"
And User Click Login button
And User Click Tools
And User Click Forex Heat and Check
And User Navigate to Tools Home Page
And User Click global and Check
And User Navigate to Tools Home Page
And User Click Buyback and Check
And User Navigate to Tools Page Again
And User Click Result Calendar
And User Click ForthComing , Historical and Today


@DemoVideosSupportAndmarginCalculator
Scenario: Navia Mobile App Login
Given User Start the Appium Server
When User Click Login
And User enter UCC "81228619" and Password "Kutti@281997"
#And User enter UCC "63832650" and Password "Navia@24"
And User Click Login button
And User Click Tools
And User Click Demo Videos and Check
And User Navigate to Tools Page Again
And User Click Support and Check
And User Navigate to Tools Page Again
And User Click marginCalculator and Check



@basket
Scenario: Navia Mobile App Login
Given User Start the Appium Server
When User Click Login
And User enter UCC "81228619" and Password "Kutti@281997"
#And User enter UCC "63832650" and Password "Navia@24"
And User Click Login button
And User Click Tools
And User Click Basket and Check

@trustedPartnersAPIAndUniv
Scenario: Navia Mobile App Login
Given User Start the Appium Server
When User Click Login
And User enter UCC "81228619" and Password "Kutti@281997"
#And User enter UCC "63832650" and Password "Navia@24"
And User Click Login button
And User Click Tools
And User Click TrustedPartners and check
And User Navigate to Tools Page Again
And User Click Univ
And User Click Investment Basics and Check
And User Click Asset Classes
And User Click Investment Vehicles and Check
And User Click Fundamental Analysis and Check
And User Click Technical Analysis and Check
And User Click All about option and Check
And User Click Portfolio and Strategies and Check
And User Click API and Check

@MF
Scenario: Navia Mobile App Login
Given User Start the Appium Server
When User Click Login
And User enter UCC "81228619" and Password "Kutti@281997"
#And User enter UCC "63832650" and Password "Navia@24"
And User Click Login button
And User Click Tools
And User Click Mutual Funds
And User Click Explore and search "NAVI NIFTY 50 INDEX FUND DIRECT PLAN GROWTH" and add
And User Click Watchlist and click the plan "NAVI NIFTY 50 INDEX FUND DIRECT PLAN GROWTH"
And User Click One Time and enter amount and pay now
And User Click UPI  and Enter UPI ID and click pay via api
And User Click Cancel payment and go back to watchlist and delete plan


@IPO
Scenario: Navia Mobile App Login
Given User Start the Appium Server
When User Click Login
And User enter UCC "81228619" and Password "Kutti@281997"
#And User enter UCC "63832650" and Password "Navia@24"
And User Click Login button
And User Click Tools
And User Click IPO
And User Choose Any one of the Current IOPs "AMBEY" and click Apply
And User enter UPI ID "venketsmart4848@okhdfcbank" and click cut off
And User click agree and submit


